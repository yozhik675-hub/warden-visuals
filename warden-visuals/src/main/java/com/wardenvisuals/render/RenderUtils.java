package com.wardenvisuals.render;

import net.minecraft.client.gui.DrawContext;

public class RenderUtils {

    public static void drawPulseBox(DrawContext context, int x, int y, int width, int height, int bgColor, int accentColor) {
        context.fill(x + 1, y + 1, x + width - 1, y + height - 1, bgColor);

        context.fill(x + 1, y, x + width - 1, y + 1, accentColor);
        context.fill(x + 1, y + height - 1, x + width - 1, y + height, accentColor);
        context.fill(x, y + 1, x + 1, y + height - 1, accentColor);
        context.fill(x + width - 1, y + 1, x + width, y + height - 1, accentColor);

        int glowTop = (accentColor & 0x00FFFFFF) | 0x55000000;
        int glowBot = (accentColor & 0x00FFFFFF) | 0x00000000;
        context.fillGradient(x + 1, y + 1, x + width - 1, y + 6, glowTop, glowBot);
    }

    public static void drawSeaBar(DrawContext context, int x, int y, int width, int height, float progress) {
        float clamped = Math.max(0.0f, Math.min(1.0f, progress));
        int fillW = (int) (width * clamped);
        context.fill(x, y, x + width, y + height, 0x7002080B);
        if (fillW > 0) {
            context.fillGradient(x, y, x + fillW, y + height, 0xFF007A7A, 0xFF00E5B0);
        }
    }
}
