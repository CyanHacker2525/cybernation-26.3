package com.cyanhacker.cybernation;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class RaygunItem extends Item {
    public RaygunItem(Properties properties) {
        super(properties);
    }

    public static String getMode(ItemStack stack) {
        return stack.getOrDefault(ModDataComponents.RAYGUN_MODE, "blue");
    }

    public static int getUpgradeLevel(ItemStack stack) {
        return stack.getOrDefault(ModDataComponents.UPGRADE_LEVEL, 0);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (player.isShiftKeyDown()) {
            if (!level.isClientSide()) {
                String nextMode = getMode(stack).equals("blue") ? "lime" : "blue";
                stack.set(ModDataComponents.RAYGUN_MODE, nextMode);
                player.displayClientMessage(
                    Component.literal("Raygun Mode: " + nextMode.toUpperCase()), true
                );
                level.playSound(null, player.blockPosition(), SoundEvents.UI_BUTTON_CLICK.value(), SoundSource.PLAYERS, 0.7F, 1.4F);
            }
            return InteractionResult.SUCCESS;
        }

        player.startUsingItem(hand);
        return InteractionResult.CONSUME;
    }

    @Override
    public void onUseTick(Level level, LivingEntity user, ItemStack stack, int remainingUseTicks) {
        if (!(user instanceof Player player)) return;

        String mode = getMode(stack);
        int upgrade = getUpgradeLevel(stack);
        double range = 24.0 + (upgrade * 6.0);

        Vec3 start = player.getEyePosition();
        Vec3 look = player.getLookAngle();
        Vec3 end = start.add(look.scale(range));

        if (level instanceof ServerLevel serverLevel) {
            int color = mode.equals("blue") ? 0x00AAFF : 0x55FF33;
            DustParticleOptions beamParticle = new DustParticleOptions(color, 1.0F);
            for (double d = 1.0; d < range; d += 1.5) {
                Vec3 point = start.add(look.scale(d));
                serverLevel.sendParticles(beamParticle, point.x, point.y, point.z, 1, 0, 0, 0, 0);
            }
        }

        if (level.isClientSide()) return;

        if (mode.equals("blue")) {
            if (remainingUseTicks % 20 == 0) {
                AABB searchBox = player.getBoundingBox().expandTowards(look.scale(range)).inflate(1.0);
                EntityHitResult hit = ProjectileUtil.getEntityHitResult(
                    player, start, end, searchBox,
                    e -> !e.isSpectator() && e.isPickable(), range * range
                );
                if (hit != null) {
                    Entity target = hit.getEntity();
                    target.hurtServer((ServerLevel) level, level.damageSources().playerAttack(player), 1.0F);
                }
            }
        } else if (mode.equals("lime")) {
            int breakInterval = Math.max(2, 5 - upgrade);
            if (remainingUseTicks % breakInterval == 0) {
                BlockHitResult hit = level.clip(new ClipContext(
                    start, end, ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, player
                ));
                if (hit.getType() == HitResult.Type.BLOCK) {
                    BlockPos pos = hit.getBlockPos();
                    if (level.getBlockState(pos).getDestroySpeed(level, pos) >= 0) {
                        level.destroyBlock(pos, true, player);
                    }
                }
            }
        }
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 72000;
    }

    @Override
    public ItemUseAnimation getUseAnimation(ItemStack stack) {
        return ItemUseAnimation.BOW;
    }
}
