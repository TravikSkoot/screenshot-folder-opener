package de.travikskoot.screenshotfolderopener;

import de.travikskoot.screenshotfolderopener.platform.Platform;

import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

//? fabric {
import de.travikskoot.screenshotfolderopener.platform.fabric.FabricPlatform;
//?} neoforge {
/*import de.travikskoot.screenshotfolderopener.platform.neoforge.NeoforgePlatform;
 *///?} forge {
/*import de.travikskoot.screenshotfolderopener.platform.forge.ForgePlatform;
 *///?}

@SuppressWarnings("LoggingSimilarMessage")
public class ScreenshotFolderOpener {

	public static final String MOD_ID = /*$ mod_id*/"screenshotfolderopener";
	public static final String MOD_VERSION = /*$ mod_version*/"1.0.0";
	public static final String MOD_FRIENDLY_NAME = /*$ mod_name*/"Screenshot Folder Opener";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_FRIENDLY_NAME);

	private static final Platform PLATFORM = createPlatformInstance();

	public static void onInitializeClient() {
		LOGGER.info("Initializing {} v{} on {}", MOD_FRIENDLY_NAME, MOD_VERSION, ScreenshotFolderOpener.xplat().loader());
		LOGGER.debug("{}: { version: {}; friendly_name: {} }", MOD_ID, MOD_VERSION, MOD_FRIENDLY_NAME);
	}

	public static Platform xplat() {
		return PLATFORM;
	}

	private static Platform createPlatformInstance() {
		//? fabric {
		return new FabricPlatform();
		//?} neoforge {
		/*return new NeoforgePlatform();
		 *///?}
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

	public static Identifier id(String namespace, String path) {
		return Identifier.fromNamespaceAndPath(namespace, path);
	}
}
