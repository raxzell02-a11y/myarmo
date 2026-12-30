package com.javrock.minimalarmoroutline.mixin;

import com.javrock.minimalarmoroutline.config.OutlineConfig;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.feature.ArmorFeatureRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ArmorFeatureRenderer.class)
public abstract class ArmorFeatureRendererMixin {

    @ModifyVariable(
            method = "renderArmor",
            at = @At("HEAD"),
            argsOnly = true
    )
    private int minimalarmoroutline$applyFullbrightTrim(
            int light,
            MatrixStack matrices,
            VertexConsumerProvider vertexConsumers,
            ItemStack stack
    ) {
        if (!OutlineConfig.enabled) {
            return light;
        }
        boolean hasTrim = stack.contains(DataComponentTypes.TRIM);
        boolean hasEnchant = stack.hasEnchantments();

        if (OutlineConfig.fullbrightTrim && (hasTrim || hasEnchant)) {
            return LightmapTextureManager.MAX_LIGHT_COORDINATE;
        }
        return light;
    }
}
