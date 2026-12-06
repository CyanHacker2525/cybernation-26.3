package com.cyanhacker.cybernation;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntities {
    public static final ResourceKey<EntityType<?>> EVIL_ROBOT_KEY = ResourceKey.create(
        Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath("cybernation", "evil_robot")
    );

    public static final ResourceKey<EntityType<?>> LASER_KEY = ResourceKey.create(
        Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath("cybernation", "laser_projectile")
    );

    public static final EntityType<EvilRobotEntity> EVIL_ROBOT = Registry.register(
        BuiltInRegistries.ENTITY_TYPE,
        EVIL_ROBOT_KEY,
        EntityType.Builder.of(EvilRobotEntity::new, MobCategory.MONSTER)
            .sized(0.6F, 1.95F)
            .build(EVIL_ROBOT_KEY)
    );

    public static final EntityType<LaserProjectileEntity> LASER_PROJECTILE = Registry.register(
        BuiltInRegistries.ENTITY_TYPE,
        LASER_KEY,
        EntityType.Builder.<LaserProjectileEntity>of(LaserProjectileEntity::new, MobCategory.MISC)
            .sized(0.25F, 0.25F)
            .clientTrackingRange(4)
            .updateInterval(10)
            .build(LASER_KEY)
    );

    public static void initialize() {
        FabricDefaultAttributeRegistry.register(EVIL_ROBOT, EvilRobotEntity.createAttributes());
    }
}
