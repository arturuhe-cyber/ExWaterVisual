package com.exwater;

import com.exwater.client.event.ClientEventHandler;
import com.exwater.client.gui.ExWaterScreen;
import com.exwater.client.visual.DamageNumberRenderer;
import com.exwater.client.visual.HitParticleRenderer;
import com.exwater.client.visual.TargetHUD;
import com.exwater.client.visual.TrajectoryRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.option.KeyBinding.Category;
import net.minecraft.util.Identifier;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ExWaterClient implements ClientModInitializer {
    public static final String MOD_ID = "exwater";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static HitParticleRenderer hitParticleRenderer;
    private static TargetHUD targetHUD;
    private static DamageNumberRenderer damageNumberRenderer;
    private static TrajectoryRenderer trajectoryRenderer;
    private static KeyBinding clickGuiKey;

    @Override
    public void onInitializeClient() {
        LOGGER.info("Initializing ExWater — Glass theme");

        hitParticleRenderer = new HitParticleRenderer();
        targetHUD = new TargetHUD();
        damageNumberRenderer = new DamageNumberRenderer();
        trajectoryRenderer = new TrajectoryRenderer();
        ClientEventHandler handler = new ClientEventHandler();

        clickGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.exwater.click_gui", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT,
            Category.create(Identifier.of(MOD_ID, "exwater"))
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            handler.onClientTick(client);
            while (clickGuiKey.wasPressed()) {
                client.setScreen(new ExWaterScreen());
            }
        });
        WorldRenderEvents.END_MAIN.register(handler::onWorldRenderEnd);
        HudRenderCallback.EVENT.register((drawContext, tickDelta) ->
            ExWaterScreen.renderHud(drawContext, tickDelta)
        );
    }

    public static HitParticleRenderer getHitParticleRenderer() { return hitParticleRenderer; }
    public static TargetHUD getTargetHUD() { return targetHUD; }
    public static DamageNumberRenderer getDamageNumberRenderer() { return damageNumberRenderer; }
    public static TrajectoryRenderer getTrajectoryRenderer() { return trajectoryRenderer; }
}
