package com.exwater.client.visual;

import com.exwater.config.ModConfig;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.util.math.Vec3d;

import java.util.ArrayList;
import java.util.List;

public final class DamageNumberRenderer {
    private final List<DamageNumber> numbers = new ArrayList<>();

    public void addDamageNumber(Vec3d position, float damage, boolean critical) {
        if (!ModConfig.ENABLE_DAMAGE_NUMBERS) return;
        numbers.add(new DamageNumber(position, damage, critical ? DamageNumber.DamageType.CRITICAL : DamageNumber.DamageType.NORMAL));
    }
    public void addHealNumber(Vec3d position, float amount) {
        if (ModConfig.ENABLE_DAMAGE_NUMBERS) numbers.add(new DamageNumber(position, amount, DamageNumber.DamageType.HEAL));
    }
    public void render(WorldRenderContext context) {
        numbers.removeIf(number -> !number.isAlive());
        numbers.forEach(DamageNumber::update);
    }
    public void clear() { numbers.clear(); }
}
