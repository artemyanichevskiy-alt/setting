package com.physicsmod;

import net.minecraft.block.BlockState;
import net.minecraft.client.particle.BlockDustParticle;
import net.minecraft.client.world.ClientWorld;

/** Маленькая песчинка. */
public class SandGrain extends BlockDustParticle {
    public SandGrain(ClientWorld world, double x, double y, double z, double vx, double vy, double vz, BlockState state) {
        super(world, x, y, z, vx, vy, vz, state);
        this.velocityX = vx;
        this.velocityY = vy;
        this.velocityZ = vz;
        this.scale(0.35f);
        this.maxAge = 12 + world.random.nextInt(14);
        this.gravityStrength = 0.9f;
    }
}
