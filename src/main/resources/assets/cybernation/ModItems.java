package com.cyanhacker.cybernation;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Unit;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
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
            .humanoidArmor(CyborgArmorMaterial.INSTANCE, ArmorType.HELMET)
            .component(DataComponents.UNBREAKABLE, Unit.INSTANCE)
    );

    public static final Item CYBORG_CHESTPLATE = register("cyborg_chestplate",
        Item::new,
        new Item.Properties()
            .humanoidArmor(CyborgArmorMaterial.INSTANCE, ArmorType.CHESTPLATE)
            .component(DataComponents.UNBREAKABLE, Unit.INSTANCE)
    );

    public static final Item CYBORG_LEGGINGS = register("cyborg_leggings",
        Item::new,
        new Item.Properties()
            .humanoidArmor(CyborgArmorMaterial.INSTANCE, ArmorType.LEGGINGS)
            .component(DataComponents.UNBREAKABLE, Unit.INSTANCE)
    );

    public static final Item CYBORG_BOOTS = register("cyborg_boots",
        Item::new,
        new Item.Properties()
            .humanoidArmor(CyborgArmorMaterial.INSTANCE, ArmorType.BOOTS)
            .component(DataComponents.UNBREAKABLE, Unit.INSTANCE)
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
