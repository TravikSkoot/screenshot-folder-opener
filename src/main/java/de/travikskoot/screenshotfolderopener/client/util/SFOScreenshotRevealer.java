package de.travikskoot.screenshotfolderopener.client.util;

import com.mojang.blaze3d.Blaze3D;
import de.travikskoot.screenshotfolderopener.ScreenshotFolderOpener;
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
        try {
            if (Files.exists(file)) {
                if (WINDOWS) {
                    new ProcessBuilder("explorer.exe", "/select,", file.toString()).start();
                    return;
                }
                if (MAC) {
                    new ProcessBuilder("open", "-R", file.toString()).start();
                    return;
                }
            }
        } catch (IOException e) {
            ScreenshotFolderOpener.LOGGER.warn("Could not reveal screenshot", e);
        }
        //? if <=26.2 {
        /*Util.getPlatform().openPath(folder);
        *///?} else {
        Blaze3D.openPath(folder);
        //?}
    }
}
