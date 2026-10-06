package org.mryd.svco.forge;

import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.loading.FMLPaths;
import org.mryd.svco.Svco;
import org.mryd.svco.client.platform.Platform;

import java.nio.file.Path;

final class ForgePlatform implements Platform {

    @Override
    public String loader() {
        return "forge";
    }

    @Override
    public Path configDir() {
        return FMLPaths.CONFIGDIR.get();
    }

    @Override
    public String modVersion() {
        return version(Svco.MOD_ID);
    }

    @Override
    public String minecraftVersion() {
        return version("minecraft");
    }

    private static String version(String modId) {
        //? if >=26.1 {
        return ModList.getModContainerById(modId)
        //?} else
        /*return ModList.get().getModContainerById(modId)*/
                .map(container -> container.getModInfo().getVersion().toString())
                .orElse("unknown");
    }
}
