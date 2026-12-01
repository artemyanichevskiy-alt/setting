package com.physicsmod;

import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;

public final class SandPhysics {
    public static void tick(MinecraftClient mc) {
        PhysicsConfig cfg = PhysicsConfig.I;
        if (!cfg.sand || mc.world == null || mc.player == null || mc.isPaused()) return;
        ClientWorld world = mc.world;
        Random rnd = world.random;

        for (PlayerEntity p : world.getPlayers()) {
            if (p.distanceTo(mc.player) > 24 || p.isSpectator() || !p.isOnGround() || p.isTouchingWater()) continue;
            double dx = p.getX() - p.prevX, dz = p.getZ() - p.prevZ;
            double speed = Math.sqrt(dx * dx + dz * dz);
            if (speed < 0.04) continue;

            BlockPos below = BlockPos.ofFloored(p.getX(), p.getY() - 0.2, p.getZ());
            BlockState state = world.getBlockState(below);
            if (!state.isIn(BlockTags.SAND)) continue;

            int n = p.isSprinting() ? cfg.sandAmount : Math.max(1, cfg.sandAmount / 2);
            for (int i = 0; i < n; i++) {
                double x = p.getX() + (rnd.nextDouble() - 0.5) * 0.5;
                double y = below.getY() + 1.02;
                double z = p.getZ() + (rnd.nextDouble() - 0.5) * 0.5;
                double vx = -dx * 0.6 + (rnd.nextDouble() - 0.5) * 0.10;
                double vy = 0.04 + rnd.nextDouble() * 0.12;
                double vz = -dz * 0.6 + (rnd.nextDouble() - 0.5) * 0.10;
                mc.particleManager.addParticle(new SandGrain(world, x, y, z, vx, vy, vz, state));
            }
        }
    }
}
