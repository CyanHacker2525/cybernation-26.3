package com.cyanhacker.cybernation;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;

public class CyborgArmorHandler {
    public static void initialize() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                boolean hasHelmet = player.getItemBySlot(EquipmentSlot.HEAD).is(ModItems.CYBORG_HELMET);
                boolean hasChest = player.getItemBySlot(EquipmentSlot.CHEST).is(ModItems.CYBORG_CHESTPLATE);
                boolean hasLegs = player.getItemBySlot(EquipmentSlot.LEGS).is(ModItems.CYBORG_LEGGINGS);
                boolean hasBoots = player.getItemBySlot(EquipmentSlot.FEET).is(ModItems.CYBORG_BOOTS);

                if (!player.isCreative() && !player.isSpectator()) {
                    if (hasChest && !player.getAbilities().mayfly) {
                        player.getAbilities().mayfly = true;
                        player.onUpdateAbilities();
                    } else if (!hasChest && player.getAbilities().mayfly) {
                        player.getAbilities().mayfly = false;
                        player.getAbilities().flying = false;
                        player.onUpdateAbilities();
                    }
                }

                if (hasHelmet) {
                    player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 240, 0, false, false, false));
                }
                if (hasLegs) {
                    player.addEffect(new MobEffectInstance(MobEffects.SPEED, 40, 0, false, false, false));
                }
                if (hasBoots) {
                    player.fallDistance = 0.0F;
                }
            }
        });
    }
}
