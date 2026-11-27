package com.jab125.earlyloadingscreen.config;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;

public class ELSClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        // MidnightLib is optional. It does not load without Fabric API.
        if (!FabricLoader.getInstance().isModLoaded("midnightlib")) {
            return;
        }
        try {
            ELSConfig.init(ELSConfig.MOD_ID, ELSConfig.class);
        } catch (NoClassDefFoundError ignored) {
            // MidnightLib classes are missing, so the config screen is not available
        }
    }
}
