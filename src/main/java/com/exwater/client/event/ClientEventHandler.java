package com.exwater.client.event;

import com.exwater.ExWaterClient;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.MinecraftClient;

public final class ClientEventHandler {
    public void onClientTick(MinecraftClient client) {
        if (client.world == null || client.player == null) return;
        ExWaterClient.getTargetHUD().updateTarget(client.player);
        ExWaterClient.getTrajectoryRenderer().update(client.world, client.player);
    }

    public void onWorldRenderEnd(WorldRenderContext context) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world == null || client.player == null) return;
        ExWaterClient.getHitParticleRenderer().render(context);
        ExWaterClient.getDamageNumberRenderer().render(context);
        ExWaterClient.getTrajectoryRenderer().render(context);
    }
}
