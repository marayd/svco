package org.mryd.svco.neoforge;

import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLPaths;
import org.mryd.svco.Svco;
import org.mryd.svco.client.platform.Platform;

import java.nio.file.Path;

final class NeoForgePlatform implements Platform {

    @Override
    public String loader() {
        return "neoforge";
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
        return ModList.get().getModContainerById(modId)
                .map(container -> container.getModInfo().getVersion().toString())
                .orElse("unknown");
    }
}
