package com.javrock.minimalarmoroutline.mixin;

import com.javrock.minimalarmoroutline.config.OutlineConfig;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.feature.ArmorFeatureRenderer;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ArmorFeatureRenderer.class)
public abstract class ArmorFeatureRendererMixin {

    @ModifyVariable(
            method = "render*",
            at = @At("HEAD"),
            argsOnly = true,
            require = 0
    )
    private int minimalarmoroutline$fullbrightLight(int light) {
        if (!OutlineConfig.enabled || !OutlineConfig.fullbrightTrim) {
            return light;
        }
        return LightmapTextureManager.MAX_LIGHT_COORDINATE;
    }

    @Inject(
            method = "render*",
            at = @At("RETURN"),
            require = 0
    )
    private void minimalarmoroutline$afterArmorRender(
            MatrixStack matrices,
            VertexConsumerProvider vertexConsumers,
            int light,
            CallbackInfo ci
    ) {
        if (!OutlineConfig.enabled || !OutlineConfig.outlineEnabled) {
            return;
        }
        // Dikosongkan sementara agar lolos compile 1.21.11; outline penuh
        // lebih stabil di-render lewat EquipmentRenderer / post-pass shader.
        int argb = OutlineConfig.getArgbColor(220);
        if (argb == 0) {
            return;
        }
    }
}
