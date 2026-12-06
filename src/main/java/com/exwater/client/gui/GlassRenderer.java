package com.exwater.client.gui;

import com.exwater.config.ModConfig;
import net.minecraft.client.gui.DrawContext;

public final class GlassRenderer {
    private GlassRenderer() {}

    public static void panel(DrawContext context, int x, int y, int width, int height) {
        context.fill(x, y, x + width, y + height, ModConfig.GLASS_BASE);
        context.fill(x + 1, y + 1, x + width - 1, y + 2, ModConfig.GLASS_HIGHLIGHT);
        context.fill(x, y, x + 1, y + height, ModConfig.GLASS_HIGHLIGHT);
        context.fill(x + width - 1, y, x + width, y + height, ModConfig.WATER_BLUE);
        context.fill(x + 1, y + height - 1, x + width - 1, y + height, ModConfig.AXO_PINK);
    }
}
