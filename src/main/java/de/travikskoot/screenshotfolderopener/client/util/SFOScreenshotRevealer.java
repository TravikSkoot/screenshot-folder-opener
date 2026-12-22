package de.travikskoot.screenshotfolderopener.client.util;

import com.mojang.blaze3d.Blaze3D;
import de.travikskoot.screenshotfolderopener.ScreenshotFolderOpener;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;

public final class SFOScreenshotRevealer {
    private static final String OS = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
    private static final boolean WINDOWS = OS.contains("win");
    private static final boolean MAC = OS.contains("mac");

    private SFOScreenshotRevealer() {
    }

    public static void reveal(Path file, Path folder) {
		if (!Files.exists(file)) {
			ScreenshotFolderOpener.LOGGER.warn("Screenshot no longer exists: {}", file);
			// TODO: Translations
			notifyMissing(file);
			return;
		}
		try {
			if (WINDOWS) {
				if (SFOWindowsReveal.reveal(file)) {
					return;
				}
				new ProcessBuilder("explorer.exe", "/select,", file.toString()).start();
				return;
			}
			if (MAC) {
				new ProcessBuilder("open", "-R", file.toString()).start();
				return;
			}
		} catch (IOException | LinkageError e) {
			ScreenshotFolderOpener.LOGGER.warn("Could not reveal screenshot", e);
		}
		//? if <=26.2 {
		/*Util.getPlatform().openPath(folder);
		*///?} else {
		Blaze3D.openPath(folder);
		//?}
	}

	private static void notifyMissing(Path file) {
		Component message = Component.translatable(
				"screenshotfolderopener.message.missing",
				file.getFileName().toString()
		).withStyle(ChatFormatting.RED);
		Minecraft minecraft = Minecraft.getInstance();
		if (minecraft.player != null) {
			minecraft.player.sendOverlayMessage(message);
		}
	}
}
