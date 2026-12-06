package com.exwater.client.visual;

import com.exwater.config.ModConfig;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.List;

public final class TrajectoryRenderer {
    private final List<Vec3d> trajectoryPoints = new ArrayList<>();

    public void update(World world, PlayerEntity player) {
        trajectoryPoints.clear();
        ProjectileEntity closest = null;
        double closestDistance = Double.MAX_VALUE;
        for (ProjectileEntity projectile : world.getEntitiesByClass(ProjectileEntity.class, player.getBoundingBox().expand(32), entity -> true)) {
            double distance = player.distanceTo(projectile);
            if (distance < closestDistance) { closestDistance = distance; closest = projectile; }
        }
        if (closest == null) return;
        Vec3d pos = new Vec3d(closest.getX(), closest.getY(), closest.getZ());
        Vec3d velocity = closest.getVelocity();
        for (int i = 0; i < ModConfig.TRAJECTORY_PREDICTION_STEPS; i++) {
            trajectoryPoints.add(pos);
            velocity = velocity.add(0, -0.03, 0).multiply(0.99);
            pos = pos.add(velocity);
        }
    }

    public void render(WorldRenderContext context) { }
    public List<Vec3d> getTrajectoryPoints() { return new ArrayList<>(trajectoryPoints); }
    public boolean hasTrajectory() { return !trajectoryPoints.isEmpty(); }
}
