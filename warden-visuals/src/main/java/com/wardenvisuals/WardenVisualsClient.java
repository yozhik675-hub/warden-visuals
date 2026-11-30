package com.wardenvisuals;

import com.wardenvisuals.config.VisualConfig;
import com.wardenvisuals.gui.WardenClickGui;
import com.wardenvisuals.modules.HitParticlesModule;
import com.wardenvisuals.modules.TrailsModule;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.ActionResult;
import org.lwjgl.glfw.GLFW;

public class WardenVisualsClient implements ClientModInitializer {
    public static KeyBinding openGuiKey;

    @Override
    public void onInitializeClient() {
        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.wardenvisuals.gui",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.wardenvisuals"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGuiKey.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new WardenClickGui());
                }
            }
            if (client.player != null && client.world != null) {
                TrailsModule.onTick(client);
            }
        });

        AttackEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
            if (world.isClient && VisualConfig.hitParticles) {
                HitParticlesModule.spawnHitParticles(world, entity);
            }
            return ActionResult.PASS;
        });
    }
}
