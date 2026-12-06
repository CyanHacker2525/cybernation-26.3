package com.cyanhacker.cybernation;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public class MechanicTableBlock extends Block {
    public MechanicTableBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected InteractionResult useItemOn(
        ItemStack stack, BlockState state, Level level, BlockPos pos,
        Player player, InteractionHand hand, BlockHitResult hitResult
    ) {
        if (!stack.is(ModItems.RAYGUN)) {
            return InteractionResult.TRY_WITH_EMPTY_HAND;
        }

        int currentLevel = RaygunItem.getUpgradeLevel(stack);
        if (currentLevel >= 3) {
            if (!level.isClientSide()) {
                player.displayClientMessage(Component.literal("Raygun laser is already at max level (3)!"), true);
            }
            return InteractionResult.SUCCESS;
        }

        Inventory inv = player.getInventory();
        boolean hasMaterials =
            countItem(inv, ModItems.RAYGUN_UPGRADE) >= 1 &&
            countItem(inv, ModItems.RAW_CYBERIUM) >= 4 &&
            countItem(inv, Items.REDSTONE) >= 4;

        if (!hasMaterials) {
            if (!level.isClientSide()) {
                player.displayClientMessage(
                    Component.literal("Need: 1 Raygun Upgrade, 4 Raw Cyberium, and 4 Redstone"), true
                );
            }
            return InteractionResult.SUCCESS;
        }

        if (!level.isClientSide()) {
            if (!player.isCreative()) {
                consumeItem(inv, ModItems.RAYGUN_UPGRADE, 1);
                consumeItem(inv, ModItems.RAW_CYBERIUM, 4);
                consumeItem(inv, Items.REDSTONE, 4);
            }
            stack.set(ModDataComponents.UPGRADE_LEVEL, currentLevel + 1);
            level.playSound(null, pos, SoundEvents.ANVIL_USE, SoundSource.BLOCKS, 1.0F, 1.2F);
            player.displayClientMessage(
                Component.literal("Laser upgraded to Level " + (currentLevel + 1) + "!"), true
            );
        }

        return InteractionResult.SUCCESS;
    }

    private static int countItem(Inventory inv, Item target) {
        int total = 0;
        for (int i = 0; i < inv.getContainerSize(); i++) {
            ItemStack s = inv.getItem(i);
            if (s.is(target)) total += s.getCount();
        }
        return total;
    }

    private static void consumeItem(Inventory inv, Item target, int amount) {
        int remaining = amount;
        for (int i = 0; i < inv.getContainerSize() && remaining > 0; i++) {
            ItemStack s = inv.getItem(i);
            if (s.is(target)) {
                int take = Math.min(remaining, s.getCount());
                s.shrink(take);
                remaining -= take;
            }
        }
    }
}
