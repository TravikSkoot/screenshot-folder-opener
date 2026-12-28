import dev.kikugie.stonecutter.controller.StonecutterControllerExtension
import me.modmuss50.mpp.ModPublishExtension
import org.gradle.api.GradleException
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.assign
import org.gradle.kotlin.dsl.getByType

class ModRootPlugin : Plugin<Project> {
	override fun apply(project: Project) {
		with(project) {
			val stonecutter = extensions.getByType<StonecutterControllerExtension>()
			val properties = stonecutter.properties
			val modVersion = properties.getAs<String>("mod.version")
			val channelTag = properties.getAs<String>("mod.channel_tag")
			val changelogText = file("CHANGELOG.md").takeIf { it.exists() }?.readText() ?: ""
			val githubToken = providers.environmentVariable("GITHUB_TOKEN")

			extensions.configure<ModPublishExtension>("publishMods") {
				dryRun = envTrue("PUB_DRY_RUN") || !envTrue("PUB_GITHUB_ENABLE")
				version = modVersion
				changelog.set(changelogText)
				type = releaseTypeFromChannelTag(channelTag)
				if (envTrue("PUB_GITHUB_ENABLE")) {
					github {
						accessToken = githubToken
						repository = providers.environmentVariable("GITHUB_REPOSITORY")
						commitish = providers.environmentVariable("GITHUB_SHA").orElse("main")
						tagName = providers.environmentVariable("GITHUB_REF_NAME")
						allowEmptyFiles = true
					}
				}
			}

			stonecutter.tasks {
				order("publishModrinth")
				order("publishCurseforge")
			}

			tasks.register("runActiveClient") {
				group = "stonecutter"
				description = "Run client of the active Stonecutter version"
				dependsOn(stonecutter.active!!.project + ":runClient")
			}
			tasks.register("runActiveServer") {
				group = "stonecutter"
				description = "Run server of the active Stonecutter version"
				dependsOn(stonecutter.active!!.project + ":runServer")
			}
			tasks.register("checkVersionLabels") {
				group = "verification"
				description = "Checks the Minecraft version label rules"
				doLast {
					val expected = mapOf(
						"27.4.3" to "27.4.x",
						"27.2" to "27.2",
						"27.1.2" to "27.1.x",
						"26.1.2" to "26.1.x",
						"26.4.1" to "26.4.x",
						"26.2" to "26.2",
						"1.21.11" to "1.21.11",
						"1.19" to "1.19",
						"1.19.4" to "1.19.4",
						"26w14a" to "26w14a",
						"26.4-pre-release-10" to "26.4-pre-release-10",
						"26.1.2-rc-1" to "26.1.2-rc-1",
						"1.18.3-snapshot-10" to "1.18.3-snapshot-10",
						"1.18.3-rc-1" to "1.18.3-rc-1",
						"1.7.10" to "1.7.10",
						"1.7.10-rc-1" to "1.7.10-rc-1"
					)
					val failures = expected.filter { (input, want) -> minecraftVersionLabel(input) != want }
					expected.forEach { (input, want) ->
						println("%-22s -> %-22s %s".format(input, minecraftVersionLabel(input), if (input in failures) "FAIL (want $want)" else "ok"))
					}
					if (failures.isNotEmpty()) throw GradleException("${failures.size} version label test(s) failed")
				}
			}

			for (version in stonecutter.versions.map { it.version }.distinct()) tasks.register("publish$version") {
				group = "publishing"
				dependsOn(stonecutter.tasks.names("publishMods") { metadata.version == version })
			}
		}
	}
}
