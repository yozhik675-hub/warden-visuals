package com.wardenvisuals.hud;

import com.wardenvisuals.config.VisualConfig;
import com.wardenvisuals.render.RenderUtils;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.ItemStack;
import net.minecraft.util.hit.EntityHitResult;

import java.util.Collection;

public class HudManager {
    private static float animatedTargetHp = 0f;
    private static final EquipmentSlot[] ARMOR_SLOTS = {
            EquipmentSlot.HEAD,
            EquipmentSlot.CHEST,
            EquipmentSlot.LEGS,
            EquipmentSlot.FEET
    };

    public static void renderAll(DrawContext context) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options.hudHidden) return;

        if (VisualConfig.watermark) renderWatermark(context, mc);
        if (VisualConfig.keystrokes) renderKeystrokes(context, mc);
        if (VisualConfig.coordinatesHud) renderCoordinates(context, mc);
        if (VisualConfig.targetHud) renderTargetHud(context, mc);
        if (VisualConfig.armorHud) renderArmorHud(context, mc);
        if (VisualConfig.potionHud) renderPotionHud(context, mc);
        if (VisualConfig.customCrosshair) renderCustomCrosshair(context, mc);
    }

    private static void renderWatermark(DrawContext context, MinecraftClient mc) {
        TextRenderer tr = mc.textRenderer;
        int fps = mc.getCurrentFps();
        String p1 = "WARDEN";
        String p2 = " VISUALS";
        String p3 = " | " + fps + " FPS";

        int width = tr.getWidth(p1 + p2 + p3) + 14;
        int x = 8, y = 8, h = 18;
        int pulse = VisualConfig.getSeaPulseColor(0);

        RenderUtils.drawPulseBox(context, x, y, width, h, VisualConfig.BG_DARK, pulse);

        int tx = x + 7;
        int ty = y + 5;
        context.drawTextWithShadow(tr, p1, tx, ty, VisualConfig.ACCENT_PRIMARY);
        tx += tr.getWidth(p1);
        context.drawTextWithShadow(tr, p2, tx, ty, VisualConfig.TEXT_WHITE);
        tx += tr.getWidth(p2);
        context.drawTextWithShadow(tr, p3, tx, ty, 0xFF88B5B5);
    }

    private static void renderCoordinates(DrawContext context, MinecraftClient mc) {
        TextRenderer tr = mc.textRenderer;
        int screenH = mc.getWindow().getScaledHeight();
        String coords = String.format("XYZ: %.0f / %.0f / %.0f", mc.player.getX(), mc.player.getY(), mc.player.getZ());
        int w = tr.getWidth(coords) + 12;
        int x = 8, y = screenH - 24;

        RenderUtils.drawPulseBox(context, x, y, w, 16, VisualConfig.BG_DARK, VisualConfig.ACCENT_SECONDARY);
        context.drawTextWithShadow(tr, coords, x + 6, y + 4, VisualConfig.TEXT_WHITE);
    }

    private static void renderKeystrokes(DrawContext context, MinecraftClient mc) {
        int baseX = 8, baseY = 32, size = 20, gap = 2;
        drawKey(context, mc, mc.options.forwardKey, "W", baseX + size + gap, baseY, size, size);
        drawKey(context, mc, mc.options.leftKey, "A", baseX, baseY + size + gap, size, size);
        drawKey(context, mc, mc.options.backKey, "S", baseX + size + gap, baseY + size + gap, size, size);
        drawKey(context, mc, mc.options.rightKey, "D", baseX + (size + gap) * 2, baseY + size + gap, size, size);

        int mouseW = (size * 3 + gap) / 2;
        drawKey(context, mc, mc.options.attackKey, "LMB", baseX, baseY + (size + gap) * 2, mouseW, 17);
        drawKey(context, mc, mc.options.useKey, "RMB", baseX + mouseW + gap, baseY + (size + gap) * 2, mouseW, 17);
    }

    private static void drawKey(DrawContext context, MinecraftClient mc, KeyBinding key, String label, int x, int y, int w, int h) {
        boolean pressed = key.isPressed();
        int bg = pressed ? 0xA000E5B0 : VisualConfig.BG_DARK;
        int border = pressed ? 0xFFFFFFFF : VisualConfig.ACCENT_SECONDARY;
        int txtCol = pressed ? 0xFF041214 : VisualConfig.TEXT_WHITE;

        RenderUtils.drawPulseBox(context, x, y, w, h, bg, border);
        int tx = x + (w - mc.textRenderer.getWidth(label)) / 2;
        int ty = y + (h - 8) / 2;
        context.drawText(mc.textRenderer, label, tx, ty, txtCol, !pressed);
    }

    private static void renderTargetHud(DrawContext context, MinecraftClient mc) {
        if (!(mc.crosshairTarget instanceof EntityHitResult hit) || !(hit.getEntity() instanceof LivingEntity target)) {
            return;
        }
        TextRenderer tr = mc.textRenderer;
        int sw = mc.getWindow().getScaledWidth();
        int sh = mc.getWindow().getScaledHeight();

        int w = 136, h = 38;
        int x = sw / 2 + 16;
        int y = sh / 2 + 14;

        float hp = target.getHealth();
        float maxHp = target.getMaxHealth();
        animatedTargetHp += (hp - animatedTargetHp) * 0.18f;

        RenderUtils.drawPulseBox(context, x, y, w, h, VisualConfig.BG_DARK, VisualConfig.ACCENT_PRIMARY);
        context.drawTextWithShadow(tr, target.getName().getString(), x + 7, y + 6, VisualConfig.TEXT_WHITE);

        String hpStr = String.format("%.1f", hp);
        context.drawTextWithShadow(tr, hpStr, x + w - tr.getWidth(hpStr) - 7, y + 6, VisualConfig.ACCENT_PRIMARY);

        RenderUtils.drawSeaBar(context, x + 7, y + 22, w - 14, 7, animatedTargetHp / maxHp);
    }

    private static void renderArmorHud(DrawContext context, MinecraftClient mc) {
        int sw = mc.getWindow().getScaledWidth();
        int sh = mc.getWindow().getScaledHeight();
        int x = sw / 2 + 18;
        int y = sh - 56;

        int offset = 0;
        for (EquipmentSlot slot : ARMOR_SLOTS) {
            ItemStack stack = mc.player.getEquippedStack(slot);
            if (!stack.isEmpty()) {
                context.drawItem(stack, x + offset, y);
                context.drawStackOverlay(mc.textRenderer, stack, x + offset, y);
                offset += 18;
            }
        }
    }

    private static void renderPotionHud(DrawContext context, MinecraftClient mc) {
        Collection<StatusEffectInstance> effects = mc.player.getStatusEffects();
        if (effects.isEmpty()) return;

        TextRenderer tr = mc.textRenderer;
        int sw = mc.getWindow().getScaledWidth();
        int y = 8;

        for (StatusEffectInstance effect : effects) {
            String name = effect.getEffectType().value().getName().getString();
            int sec = effect.getDuration() / 20;
            String text = String.format("%s (%d:%02d)", name, sec / 60, sec % 60);
            int w = tr.getWidth(text) + 12;
            int x = sw - w - 8;

            RenderUtils.drawPulseBox(context, x, y, w, 16, VisualConfig.BG_DARK, VisualConfig.ACCENT_SECONDARY);
            context.drawTextWithShadow(tr, text, x + 6, y + 4, VisualConfig.TEXT_WHITE);
            y += 19;
        }
    }

    private static void renderCustomCrosshair(DrawContext context, MinecraftClient mc) {
        int cx = mc.getWindow().getScaledWidth() / 2;
        int cy = mc.getWindow().getScaledHeight() / 2;
        int col = VisualConfig.ACCENT_PRIMARY;
        int gap = 3;
        int len = 4;

        context.fill(cx, cy, cx + 1, cy + 1, 0xFFFFFFFF);
        context.fill(cx - gap - len, cy, cx - gap, cy + 1, col);
        context.fill(cx + gap + 1, cy, cx + gap + len + 1, cy + 1, col);
        context.fill(cx, cy - gap - len, cx + 1, cy - gap, col);
        context.fill(cx, cy + gap + 1, cx + 1, cy + gap + len + 1, col);
    }
}
