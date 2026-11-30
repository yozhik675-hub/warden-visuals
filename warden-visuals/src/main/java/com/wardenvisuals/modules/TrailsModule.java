package com.wardenvisuals.modules;

import com.wardenvisuals.config.VisualConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.particle.ParticleTypes;

public class TrailsModule {
    public static void onTick(MinecraftClient mc) {
        if (!VisualConfig.playerTrails || mc.player == null || mc.world == null) return;

        if (mc.player.isSprinting() || !mc.player.isOnGround()) {
            mc.world.addParticle(
                    ParticleTypes.GLOW,
                    mc.player.getX(),
                    mc.player.getY() + 0.1,
                    mc.player.getZ(),
                    0.0, 0.01, 0.0
            );
        }
    }
}
