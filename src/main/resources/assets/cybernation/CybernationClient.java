package com.cyanhacker.cybernation;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.renderer.entity.NoopRenderer;

public class CybernationClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(ModEntities.EVIL_ROBOT, EvilRobotRenderer::new);
        EntityRendererRegistry.register(ModEntities.LASER_PROJECTILE, NoopRenderer::new);
    }
}
