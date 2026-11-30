package com.wardenvisuals.modules;

import com.wardenvisuals.config.VisualConfig;
import net.minecraft.entity.Entity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.world.World;

import java.util.Random;

public class HitParticlesModule {
    private static final Random RANDOM = new Random();

    public static void spawnHitParticles(World world, Entity target) {
        for (int i = 0; i < VisualConfig.particleCount; i++) {
            double ox = (RANDOM.nextDouble() - 0.5) * target.getWidth() * 1.4;
            double oy = RANDOM.nextDouble() * target.getHeight();
            double oz = (RANDOM.nextDouble() - 0.5) * target.getWidth() * 1.4;

            double vx = (RANDOM.nextDouble() - 0.5) * 0.25;
            double vy = RANDOM.nextDouble() * 0.2 + 0.05;
            double vz = (RANDOM.nextDouble() - 0.5) * 0.25;

            world.addParticle(
                    i % 2 == 0 ? ParticleTypes.GLOW : ParticleTypes.SCULK_SOUL,
                    target.getX() + ox,
                    target.getY() + oy,
                    target.getZ() + oz,
                    vx, vy, vz
            );
        }
    }
}
