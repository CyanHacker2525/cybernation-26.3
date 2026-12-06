package com.cyanhacker.cybernation;

import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

import java.util.Map;

public class CyborgArmorMaterial {
    public static final int BASE_DURABILITY = 35;

    public static final ResourceKey<EquipmentAsset> CYBORG_ASSET_KEY = ResourceKey.create(
        EquipmentAssets.ROOT_ID,
        Identifier.fromNamespaceAndPath("cybernation", "cyborg")
    );

    public static final ArmorMaterial INSTANCE = new ArmorMaterial(
        BASE_DURABILITY,
        Map.of(
            ArmorType.HELMET, 4,
            ArmorType.CHESTPLATE, 9,
            ArmorType.LEGGINGS, 7,
            ArmorType.BOOTS, 4
        ),
        15,
        SoundEvents.ARMOR_EQUIP_NETHERITE,
        3.0F,
        0.1F,
        ItemTags.REPAIRS_NETHERITE_ARMOR,
        CYBORG_ASSET_KEY
    );
}
