package com.physicsmod.mixin;

import net.minecraft.client.render.block.FluidRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

/** Помечаем вершины воды почти-единичной альфой, чтобы шейдер знал, что их надо двигать. */
@Mixin(FluidRenderer.class)
public abstract class FluidRendererMixin {
    @ModifyArg(method = "vertex",
            at = @At(value = "INVOKE",
                    target = "Lnet/minecraft/client/render/VertexConsumer;color(FFFF)Lnet/minecraft/client/render/VertexConsumer;"),
            index = 3)
    private float physics$markWater(float alpha) {
        return 0.9985f;
    }
}
