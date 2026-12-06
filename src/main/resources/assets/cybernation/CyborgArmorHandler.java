package com.cyanhacker.cybernation;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class CyborgArmorHandler {
    private static final Map<UUID, Integer> LAST_ARMOR_COUNT = new HashMap<>();
    private static final Map<UUID, Integer> EQUIP_ANIM_TICKS = new HashMap<>();

    public static void initialize() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                boolean hasHelmet = player.getItemBySlot(EquipmentSlot.HEAD).is(ModItems.CYBORG_HELMET);
                boolean hasChest = player.getItemBySlot(EquipmentSlot.CHEST).is(ModItems.CYBORG_CHESTPLATE);
                boolean hasLegs = player.getItemBySlot(EquipmentSlot.LEGS).is(ModItems.CYBORG_LEGGINGS);
                boolean hasBoots = player.getItemBySlot(EquipmentSlot.FEET).is(ModItems.CYBORG_BOOTS);

                int count = (hasHelmet ? 1 : 0) + (hasChest ? 1 : 0) + (hasLegs ? 1 : 0) + (hasBoots ? 1 : 0);
                UUID id = player.getUUID();
                int prevCount = LAST_ARMOR_COUNT.getOrDefault(id, 0);
                LAST_ARMOR_COUNT.put(id, count);

                if (count > prevCount) {
                    EQUIP_ANIM_TICKS.put(id, 20);
                    player.level().playSound(
                        null, player.blockPosition(),
                        SoundEvents.SCULK_BLOCK_SPREAD, SoundSource.PLAYERS, 1.0F, 0.7F
                    );
                }

                int animTicks = EQUIP_ANIM_TICKS.getOrDefault(id, 0);
                if (animTicks > 0) {
                    spawnVoidCreepParticles(player, 20 - animTicks);
                    EQUIP_ANIM_TICKS.put(id, animTicks - 1);
                }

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

    private static void spawnVoidCreepParticles(ServerPlayer player, int step) {
        ServerLevel level = player.level();
        double yOffset = (step / 20.0) * 1.9;
        DustParticleOptions voidDark = new DustParticleOptions(0x140024, 1.4F);
        DustParticleOptions nanoCyan = new DustParticleOptions(0x00FFFF, 0.9F);

        for (int i = 0; i < 6; i++) {
            double angle = (step * 0.6) + (i * Math.PI / 3.0);
            double px = player.getX() + Math.cos(angle) * 0.55;
            double py = player.getY() + yOffset;
            double pz = player.getZ() + Math.sin(angle) * 0.55;

            level.sendParticles(voidDark, px, py, pz, 1, 0.03, 0.03, 0.03, 0.0);
            level.sendParticles(nanoCyan, px, py, pz, 1, 0.02, 0.02, 0.02, 0.0);
            if (i % 2 == 0) {
                level.sendParticles(ParticleTypes.REVERSE_PORTAL, px, py, pz, 1, 0.05, 0.05, 0.05, 0.01);
            }
        }
    }
}
