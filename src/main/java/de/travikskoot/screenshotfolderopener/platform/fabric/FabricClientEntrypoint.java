package de.travikskoot.screenshotfolderopener.platform.fabric;

//? fabric {

import de.travikskoot.screenshotfolderopener.ScreenshotFolderOpener;
import dev.kikugie.fletching_table.annotation.fabric.Entrypoint;
import net.fabricmc.api.ClientModInitializer;

@Entrypoint("client")
public class FabricClientEntrypoint implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		ScreenshotFolderOpener.onInitializeClient();
	}

}
//?}
