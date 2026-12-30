package com.javrock.minimalarmoroutline.mixin;

import com.javrock.minimalarmoroutline.config.OutlineConfig;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.feature.ArmorFeatureRenderer;
import net.minecraft.client.render.entity.state.ArmedEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ArmorFeatureRenderer.class)
public abstract class ArmorFeatureRendererMixin {

    @Inject(
            method = "render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;ILnet/minecraft/client/render/entity/state/ArmedEntityRenderState;FF)V",
            at = @At("RETURN"),
            require = 0
    )
    private void minimalarmoroutline$afterArmorRender(
            MatrixStack matrices,
            OrderedRenderCommandQueue queue,
            int light,
            ArmedEntityRenderState state,
            float limbAngle,
            float limbDistance,
            CallbackInfo ci
    ) {
        if (!OutlineConfig.enabled || !OutlineConfig.outlineEnabled) {
            return;
        }
        int argb = OutlineConfig.getArgbColor(220);
        if (argb == 0) {
            return;
        }
    }
}
