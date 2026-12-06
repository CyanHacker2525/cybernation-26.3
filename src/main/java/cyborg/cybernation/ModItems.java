package com.cyanhacker.cybernation;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.equipment.ArmorMaterials;
import net.minecraft.world.item.equipment.ArmorType;

import java.util.function.Function;

public class ModItems {
    public static final Item RAYGUN = register("raygun",
        RaygunItem::new,
        new Item.Properties().stacksTo(1)
    );

    public static final Item ENERGY_CELL = register("energy_cell",
        Item::new,
        new Item.Properties()
    );

    public static final Item RAW_CYBERIUM = register("raw_cyberium",
        Item::new,
        new Item.Properties()
    );

    public static final Item RAYGUN_UPGRADE = register("raygun_upgrade",
        Item::new,
        new Item.Properties().stacksTo(16)
    );

    public static final Item CYBORG_HELMET = register("cyborg_helmet",
        Item::new,
        new Item.Properties()
            .humanoidArmor(ArmorMaterials.NETHERITE, ArmorType.HELMET)
            .durability(ArmorType.HELMET.getDurability(35))
    );

    public static final Item CYBORG_CHESTPLATE = register("cyborg_chestplate",
        Item::new,
        new Item.Properties()
            .humanoidArmor(ArmorMaterials.NETHERITE, ArmorType.CHESTPLATE)
            .durability(ArmorType.CHESTPLATE.getDurability(35))
    );

    public static final Item CYBORG_LEGGINGS = register("cyborg_leggings",
        Item::new,
        new Item.Properties()
            .humanoidArmor(ArmorMaterials.NETHERITE, ArmorType.LEGGINGS)
            .durability(ArmorType.LEGGINGS.getDurability(35))
    );

    public static final Item CYBORG_BOOTS = register("cyborg_boots",
        Item::new,
        new Item.Properties()
            .humanoidArmor(ArmorMaterials.NETHERITE, ArmorType.BOOTS)
            .durability(ArmorType.BOOTS.getDurability(35))
    );

    public static final Item EVIL_ROBOT_SPAWN_EGG = register("evil_robot_spawn_egg",
        SpawnEggItem::new,
        new Item.Properties().spawnEgg(ModEntities.EVIL_ROBOT)
    );

    private static Item register(String name, Function<Item.Properties, Item> factory, Item.Properties properties) {
        ResourceKey<Item> key = ResourceKey.create(
            Registries.ITEM, Identifier.fromNamespaceAndPath("cybernation", name)
        );
        return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(properties.setId(key)));
    }

    public static void initialize() {
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COMBAT).register(entries -> {
            entries.accept(RAYGUN);
            entries.accept(CYBORG_HELMET);
            entries.accept(CYBORG_CHESTPLATE);
            entries.accept(CYBORG_LEGGINGS);
            entries.accept(CYBORG_BOOTS);
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS).register(entries -> {
            entries.accept(ENERGY_CELL);
            entries.accept(RAW_CYBERIUM);
            entries.accept(RAYGUN_UPGRADE);
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.SPAWN_EGGS).register(entries -> {
            entries.accept(EVIL_ROBOT_SPAWN_EGG);
        });
    }
}
