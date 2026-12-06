package com.cyanhacker.cybernation;

import net.fabricmc.api.ModInitializer;

public class Cybernation implements ModInitializer {
    @Override
    public void onInitialize() {
        ModDataComponents.initialize();
        ModItems.initialize();
        ModBlocks.initialize();
        ModEntities.initialize();
        CyborgArmorHandler.initialize();
        WarRedHandler.initialize();
    }
}
