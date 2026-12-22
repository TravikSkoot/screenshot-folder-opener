package de.travikskoot.screenshotfolderopener.platform.neoforge;

//? neoforge {

/*import de.travikskoot.screenshotfolderopener.platform.Platform;
import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLLoader;

public class NeoforgePlatform implements Platform {

    @Override
    public boolean isModLoaded(String modId) {
       return ModList.get().isLoaded(modId);
    }

    @Override
    public ModLoader loader() {
       return ModLoader.NEOFORGE;
    }

    @Override
    public String mcVersion() {
       return FMLLoader.getCurrent().getVersionInfo().mcVersion();
    }

    @Override
    public boolean isDevelopmentEnvironment() {
       return !FMLLoader.getCurrent().isProduction();
    }
}
*///?}
