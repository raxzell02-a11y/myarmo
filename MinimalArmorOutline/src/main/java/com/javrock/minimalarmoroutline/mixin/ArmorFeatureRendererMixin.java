package com.javrock.minimalarmoroutline.mixin;

import com.javrock.minimalarmoroutline.config.OutlineConfig;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.feature.ArmorFeatureRenderer;
import net.minecraft.client.render.entity.model.BipedEntityModel;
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
        // Catatan: di 1.21.11, rendering outline armor yang kompatibel dengan Iris/Sodium
        // paling aman memakai equipment layer / shader post-pass jika renderArmor signature
        // sudah digantikan oleh EquipmentRenderer.
        VertexConsumer buffer = vertexConsumers.getBuffer(RenderLayer.getLines());
        int argb = OutlineConfig.getArgbColor(220);
        float r = ((argb >> 16) & 0xFF) / 255.0F;
        float g = ((argb >> 8) & 0xFF) / 255.0F;
        float b = (argb & 0xFF) / 255.0F;
        float a = ((argb >> 24) & 0xFF) / 255.0F;
        var entry = matrices.peek();
        buffer.vertex(entry, 0f, 0f, 0f).color(r, g, b, a).normal(entry, 0f, 1f, 0f);
    }
}
