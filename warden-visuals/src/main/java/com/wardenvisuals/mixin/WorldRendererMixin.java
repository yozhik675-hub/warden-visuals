package com.wardenvisuals.mixin;

import com.wardenvisuals.config.VisualConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.WorldRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldRenderer.class)
public class WorldRendererMixin {
    @Inject(method = "tick", at = @At("HEAD"))
    private void onWorldTick(CallbackInfo ci) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (VisualConfig.fullbright && mc.options != null) {
            if (mc.options.getGamma().getValue() < 16.0) {
                mc.options.getGamma().setValue(16.0);
            }
        }
    }
}
