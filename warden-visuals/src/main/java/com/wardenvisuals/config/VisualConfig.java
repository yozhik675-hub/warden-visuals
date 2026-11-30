package com.wardenvisuals.config;

import java.awt.Color;

public class VisualConfig {
    public static final int ACCENT_PRIMARY = 0xFF00E5B0;   // Яркий морской (Sea Teal)
    public static final int ACCENT_SECONDARY = 0xFF008B8B; // Глубокий бирюзовый (Deep Cyan)
    public static final int BG_DARK = 0xBD081116;          // Тёмный полупрозрачный фон
    public static final int TEXT_WHITE = 0xFFF0F8FF;       // Ледяной белый

    public static boolean watermark = true;
    public static boolean targetHud = true;
    public static boolean keystrokes = true;
    public static boolean armorHud = true;
    public static boolean potionHud = true;
    public static boolean customCrosshair = true;
    public static boolean coordinatesHud = true;

    public static boolean hitParticles = true;
    public static boolean playerTrails = true;
    public static boolean swingAnimation = true;
    public static boolean fullbright = true;
    public static boolean noHurtCam = true;

    public static float itemScale = 0.85f;
    public static int particleCount = 18;

    public static int getSeaPulseColor(int offset) {
        double wave = Math.sin((System.currentTimeMillis() + offset) / 380.0) * 0.5 + 0.5;
        int r = 0;
        int g = (int) (139 + (229 - 139) * wave);
        int b = (int) (139 + (176 - 139) * wave);
        return new Color(r, g, b, 255).getRGB();
    }
}
