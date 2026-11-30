package com.wardenvisuals.gui;

import com.wardenvisuals.config.VisualConfig;
import com.wardenvisuals.render.RenderUtils;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class WardenClickGui extends Screen {
    private final List<ToggleButton> buttons = new ArrayList<>();

    public WardenClickGui() {
        super(Text.literal("Warden Visuals GUI"));
    }

    @Override
    protected void init() {
        buttons.clear();
        int panelW = 280;
        int startX = (this.width - panelW) / 2;
        int startY = 45;

        addModule("Watermark (HUD)", startX, startY, () -> VisualConfig.watermark, v -> VisualConfig.watermark = v);
        addModule("Target HUD", startX, startY + 24, () -> VisualConfig.targetHud, v -> VisualConfig.targetHud = v);
        addModule("Keystrokes", startX, startY + 48, () -> VisualConfig.keystrokes, v -> VisualConfig.keystrokes = v);
        addModule("Armor & Potions HUD", startX, startY + 72, () -> VisualConfig.armorHud, v -> {
            VisualConfig.armorHud = v;
            VisualConfig.potionHud = v;
        });
        addModule("Custom Crosshair", startX, startY + 96, () -> VisualConfig.customCrosshair, v -> VisualConfig.customCrosshair = v);
        addModule("Hit Particles (Sea Sparks)", startX, startY + 120, () -> VisualConfig.hitParticles, v -> VisualConfig.hitParticles = v);
        addModule("Player Trails", startX, startY + 144, () -> VisualConfig.playerTrails, v -> VisualConfig.playerTrails = v);
        addModule("Swing Animation (1.7/Pulse)", startX, startY + 168, () -> VisualConfig.swingAnimation, v -> VisualConfig.swingAnimation = v);
        addModule("Fullbright (Night Vision)", startX, startY + 192, () -> VisualConfig.fullbright, v -> VisualConfig.fullbright = v);
        addModule("No Hurt Cam", startX, startY + 216, () -> VisualConfig.noHurtCam, v -> VisualConfig.noHurtCam = v);
    }

    private void addModule(String name, int x, int y, Supplier<Boolean> getter, Consumer<Boolean> setter) {
        buttons.add(new ToggleButton(name, x + 10, y + 26, 260, 20, getter, setter));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);

        int panelW = 280;
        int panelH = 278;
        int px = (this.width - panelW) / 2;
        int py = 40;

        RenderUtils.drawPulseBox(context, px, py, panelW, panelH, 0xE0060E12, VisualConfig.getSeaPulseColor(0));
        context.drawCenteredTextWithShadow(this.textRenderer, "WARDEN VISUALS // SEA EDITION", this.width / 2, py + 10, VisualConfig.ACCENT_PRIMARY);

        for (ToggleButton btn : buttons) {
            btn.render(context, this.textRenderer, mouseX, mouseY);
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            for (ToggleButton btn : buttons) {
                if (btn.isHovered(mouseX, mouseY)) {
                    btn.toggle();
                    return true;
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    private record ToggleButton(String name, int x, int y, int w, int h, Supplier<Boolean> getter, Consumer<Boolean> setter) {
        public void render(DrawContext ctx, net.minecraft.client.font.TextRenderer tr, int mx, int my) {
            boolean enabled = getter.get();
            boolean hovered = isHovered(mx, my);
            int bg = enabled ? 0x5500E5B0 : (hovered ? 0x40FFFFFF : 0x40000000);
            int border = enabled ? VisualConfig.ACCENT_PRIMARY : 0xFF1D3A40;

            RenderUtils.drawPulseBox(ctx, x, y, w, h, bg, border);
            ctx.drawTextWithShadow(tr, name, x + 8, y + 6, enabled ? VisualConfig.TEXT_WHITE : 0xFF8AA8A8);
            String state = enabled ? "ON" : "OFF";
            ctx.drawTextWithShadow(tr, state, x + w - tr.getWidth(state) - 8, y + 6, enabled ? VisualConfig.ACCENT_PRIMARY : 0xFF557070);
        }

        public boolean isHovered(double mx, double my) {
            return mx >= x && mx <= x + w && my >= y && my <= y + h;
        }

        public void toggle() {
            setter.accept(!getter.get());
        }
    }
}
