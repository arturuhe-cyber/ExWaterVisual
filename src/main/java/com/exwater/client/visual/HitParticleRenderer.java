package com.exwater.client.visual;

import com.exwater.config.ModConfig;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.util.math.Vec3d;

import java.util.ArrayList;
import java.util.List;

public final class HitParticleRenderer {
    private final List<HitParticle> particles = new ArrayList<>();

    public void addHitParticle(Vec3d position, boolean critical) {
        if (!ModConfig.ENABLE_HIT_PARTICLES) return;
        Vec3d velocity = new Vec3d((Math.random() - .5) * .4, Math.random() * .3 + .1, (Math.random() - .5) * .4);
        int color = critical ? ModConfig.AXO_PINK : ModConfig.WATER_BLUE;
        int lifetime = critical ? ModConfig.HIT_PARTICLE_CRITICAL_LIFETIME : ModConfig.HIT_PARTICLE_LIFETIME;
        particles.add(new HitParticle(position, velocity, lifetime, color, critical ? 1.5f : 1f, critical));
    }

    public void render(WorldRenderContext context) {
        particles.removeIf(particle -> !particle.isAlive());
        particles.forEach(HitParticle::update);
    }

    public void clear() { particles.clear(); }
}
