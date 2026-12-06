package com.cyanhacker.cybernation;

import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;

public class LaserProjectileEntity extends ThrowableProjectile {
    public LaserProjectileEntity(EntityType<? extends LaserProjectileEntity> type, Level level) {
        super(type, level);
    }

    public LaserProjectileEntity(Level level, LivingEntity shooter) {
        super(ModEntities.LASER_PROJECTILE, shooter.getX(), shooter.getEyeY() - 0.1, shooter.getZ(), level);
        this.setOwner(shooter);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {}

    @Override
    protected double getDefaultGravity() {
        return 0.0;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level() instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(
                new DustParticleOptions(0xFF2222, 1.0F),
                this.getX(), this.getY(), this.getZ(),
                1, 0, 0, 0, 0
            );
        }
        if (this.tickCount > 60) {
            this.discard();
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        if (this.level() instanceof ServerLevel serverLevel) {
            result.getEntity().hurtServer(
                serverLevel,
                this.damageSources().mobProjectile(this, this.getOwner() instanceof LivingEntity living ? living : null),
                4.0F
            );
            this.discard();
        }
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        super.onHitBlock(result);
        if (!this.level().isClientSide()) {
            this.discard();
        }
    }
}
