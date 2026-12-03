
package com.arcaneawakening;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;

public final class FireFragmentDrops {

    private FireFragmentDrops() {}

    public static void initialize() {
        ServerLivingEntityEvents.AFTER_DEATH.register((entity, damageSource) -> {

            if (!(entity instanceof MobEntity)) return;
            if (!(entity.getWorld() instanceof ServerWorld world)) return;

            PlayerEntity player = getResponsiblePlayer(damageSource);

            if (player == null || player.isCreative() || player.isSpectator()) return;
            if (isExcludedDamage(damageSource)) return;

            if (world.random.nextFloat() < 0.10f) {
                ItemEntity drop = new ItemEntity(
                    world,
                    entity.getX(),
                    entity.getY() + 0.5,
                    entity.getZ(),
                    new ItemStack(FireItems.FIRE_FRAGMENT)
                );

                world.spawnEntity(drop);
            }
        });
    }

    private static PlayerEntity getResponsiblePlayer(DamageSource source) {
        if (source.getAttacker() instanceof PlayerEntity player) return player;

        if (source.getSource() instanceof ProjectileEntity projectile
            && projectile.getOwner() instanceof PlayerEntity player) {
            return player;
        }

        return null;
    }

    private static boolean isExcludedDamage(DamageSource source) {
        return source.isOf(DamageTypes.IN_FIRE)
            || source.isOf(DamageTypes.ON_FIRE)
            || source.isOf(DamageTypes.LAVA)
            || source.isOf(DamageTypes.HOT_FLOOR)
            || source.isOf(DamageTypes.FIREBALL)
            || source.isOf(DamageTypes.MAGIC)
            || source.isOf(DamageTypes.INDIRECT_MAGIC);
    }
}
