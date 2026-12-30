package com.javrock.minimalarmoroutline.mixin;

import com.javrock.minimalarmoroutline.config.OutlineConfig;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.entity.feature.ArmorFeatureRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(ArmorFeatureRenderer.class)
public abstract class ArmorFeatureRendererMixin {

    @ModifyArgs(
            method = "render*",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/render/entity/feature/ArmorFeatureRenderer;renderArmorParts(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;ILnet/minecraft/item/ArmorItem;Lnet/minecraft/client/render/entity/model/BipedEntityModel;ZFFFLjava/lang/String;)V"
            ),
            require = 0
    )
    private void minimalarmoroutline$brightenArmorArgs(Args args) {
        if (!OutlineConfig.enabled || !OutlineConfig.fullbrightTrim) {
            return;
        }
        for (int i = 0; i < args.size(); i++) {
            Object arg = args.get(i);
            if (arg instanceof Integer lightVal && lightVal > 0 && lightVal <= 0xF000F0) {
                args.set(i, LightmapTextureManager.MAX_LIGHT_COORDINATE);
                break;
            }
        }
    }
}
