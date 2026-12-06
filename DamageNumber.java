package com.exwater.client.visual;

import net.minecraft.util.math.Vec3d;

public final class DamageNumber {
    public enum DamageType {
        NORMAL(0xFF8EE8FF), CRITICAL(0xFFFF7FCB), HEAL(0xFFB4FFD9);
        public final int color;
        DamageType(int color) { this.color = color; }
    }

    private final Vec3d position;
    private final float damage;
    private int lifetime;
    private final int maxLifetime;
    private final DamageType type;

    public DamageNumber(Vec3d position, float damage, DamageType type) {
        this.position = position.add(0, 1.5, 0);
        this.damage = damage;
        this.type = type;
        this.maxLifetime = 40;
        this.lifetime = maxLifetime;
    }

    public void update() { if (lifetime > 0) lifetime--; }
    public Vec3d getPosition() { return position.add(0, (1 - (float) lifetime / maxLifetime) * 1.5, 0); }
    public float getAlpha() { return (float) lifetime / maxLifetime; }
    public int getColor() { return type.color; }
    public float getScale() { return 1.0f + 0.5f * (1 - getAlpha()); }
    public String getDamageText() { return String.format("%.1f", damage); }
    public boolean isAlive() { return lifetime > 0; }
}
