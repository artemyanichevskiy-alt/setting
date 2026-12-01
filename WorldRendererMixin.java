package com.physicsmod.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import com.physicsmod.PhysicsConfig;
import com.physicsmod.WavePhysics;
import net.minecraft.client.gl.GlUniform;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Передаём шейдеру воды высоту, фазу и положение камеры. */
@Mixin(WorldRenderer.class)
public abstract class WorldRendererMixin {
    @Inject(method = "renderLayer",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gl/ShaderProgram;bind()V"))
    private void physics$waveUniforms(RenderLayer layer, MatrixStack matrices, double cx, double cy, double cz,
                                      Matrix4f positionMatrix, CallbackInfo ci) {
        if (layer != RenderLayer.getTranslucent()) return;
        ShaderProgram program = RenderSystem.getShader();
        if (program == null) return;
        GlUniform params = program.getUniform("WaveParams");
        GlUniform cam = program.getUniform("WaveCam");
        if (params == null || cam == null) return;

        PhysicsConfig cfg = PhysicsConfig.I;
        WavePhysics.update();
        params.set(cfg.waveHeight, (float) WavePhysics.phase, cfg.waves ? 1.0f : 0.0f, 0.0f);
        cam.set((float) WavePhysics.mod1024(cx), (float) WavePhysics.mod1024(cy), (float) WavePhysics.mod1024(cz));
    }
}
