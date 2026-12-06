package com.exwater.client.visual;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;

public final class TargetHUD {
    private LivingEntity target;
    private int updateTicks;

    public void updateTarget(PlayerEntity player) {
        if (++updateTicks < 2) return;
        updateTicks = 0;
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.crosshairTarget instanceof EntityHitResult hit && hit.getEntity() instanceof LivingEntity living && hit.getEntity() != player) {
            target = living;
        } else {
            target = null;
        }
    }

    public LivingEntity getTarget() { return target; }
    public boolean hasTarget() { return target != null && target.isAlive(); }
    public String getTargetName() { return hasTarget() ? target.getDisplayName().getString() : ""; }
    public float getTargetHealth() { return hasTarget() ? target.getHealth() : 0; }
    public float getTargetMaxHealth() { return hasTarget() ? target.getMaxHealth() : 0; }
    public int getTargetArmor() { return hasTarget() ? target.getArmor() : 0; }
    public double getTargetDistance() {
        MinecraftClient client = MinecraftClient.getInstance();
        return hasTarget() && client.player != null ? client.player.distanceTo(target) : 0;
    }
}
