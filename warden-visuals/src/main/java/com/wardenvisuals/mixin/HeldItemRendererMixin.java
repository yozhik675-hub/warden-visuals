package com.wardenvisuals.mixin;

import com.wardenvisuals.config.VisualConfig;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.math.RotationAxis;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public class HeldItemRendererMixin {

    @Inject(method = "renderFirstPersonItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/item/HeldItemRenderer;renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ModelTransformationMode;ZLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V"))
    private void onRenderItem(AbstractClientPlayerEntity player, float tickDelta, float pitch, Hand hand, float swingProgress, ItemStack item, float equipProgress, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, CallbackInfo ci) {
        if (!VisualConfig.swingAnimation) return;

        float scale = VisualConfig.itemScale;
        matrices.scale(scale, scale, scale);

        if (hand == Hand.MAIN_HAND && swingProgress > 0.0f) {
            float sin = (float) Math.sin(swingProgress * Math.PI);
            matrices.translate(0.05f * sin, -0.05f * sin, -0.1f * sin);
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(-25.0f * sin));
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-35.0f * sin));
        }
    }
}
