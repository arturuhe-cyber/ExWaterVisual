package com.exwater.client.gui;

import com.exwater.ExWaterClient;
import com.exwater.config.ModConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.render.RenderPipelines;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public final class ExWaterScreen extends Screen {
    private static final Identifier LOGO = Identifier.of(ExWaterClient.MOD_ID, "icon.png");
    private static final int PANEL_W = 300;
    private static final int PANEL_H = 230;

    public ExWaterScreen() { super(Text.literal("ExWater — Glass")); }

    @Override
    protected void init() {
        int x = (width - PANEL_W) / 2;
        int y = (height - PANEL_H) / 2;
        addDrawableChild(ButtonWidget.builder(Text.literal("Glass theme: ON"), button -> {
            ModConfig.THEME = ModConfig.THEME.equals("Glass") ? "Glass · Soft" : "Glass";
            button.setMessage(Text.literal(ModConfig.THEME + ": ON"));
        }).dimensions(x + 24, y + 136, PANEL_W - 48, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Close"), button -> close())
            .dimensions(x + 24, y + 184, PANEL_W - 48, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        int x = (width - PANEL_W) / 2;
        int y = (height - PANEL_H) / 2;
        GlassRenderer.panel(context, x, y, PANEL_W, PANEL_H);
        context.drawTexture(RenderPipelines.GUI_TEXTURED, LOGO, x + 24, y + 22, 0, 0, 48, 48, 48, 48);
        context.drawText(textRenderer, "ExWater", x + 84, y + 27, ModConfig.GLASS_HIGHLIGHT, false);
        context.drawText(textRenderer, "Glass visual client", x + 84, y + 44, ModConfig.WATER_BLUE, false);
        context.drawText(textRenderer, "A soft waterline over your game.", x + 24, y + 88, 0xFFEAFBFF, false);
        context.drawText(textRenderer, "Right Shift · open menu", x + 24, y + 112, 0xFFA9C5D8, false);
        super.render(context, mouseX, mouseY, delta);
    }

    public static void renderHud(DrawContext context, RenderTickCounter tickCounter) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || !ModConfig.ENABLE_WATERMARK) return;
        int x = 10;
        int y = 10;
        GlassRenderer.panel(context, x, y, 118, 28);
        context.drawTexture(RenderPipelines.GUI_TEXTURED, LOGO, x + 6, y + 4, 0, 0, 20, 20, 20, 20);
        context.drawText(client.textRenderer, "ExWater", x + 32, y + 6, ModConfig.GLASS_HIGHLIGHT, false);
        context.drawText(client.textRenderer, "GLASS", x + 32, y + 16, ModConfig.WATER_BLUE, false);
    }

    @Override public boolean shouldPause() { return false; }
}
