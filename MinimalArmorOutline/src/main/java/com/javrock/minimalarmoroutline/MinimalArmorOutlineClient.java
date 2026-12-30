package com.javrock.minimalarmoroutline;

import com.javrock.minimalarmoroutline.config.OutlineConfig;
import com.javrock.minimalarmoroutline.gui.OutlineConfigScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.option.KeyBinding.Category;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class MinimalArmorOutlineClient implements ClientModInitializer {
    private static KeyBinding toggleOutlineKey;
    private static KeyBinding openSettingsKey;

    @Override
    public void onInitializeClient() {
        Category category = Category.create(Identifier.of("minimalarmoroutline", "category"));

        toggleOutlineKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.minimalarmoroutline.toggle",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_O,
                category
        ));

        openSettingsKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.minimalarmoroutline.settings",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_K,
                category
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleOutlineKey.wasPressed()) {
                OutlineConfig.toggle();
                if (client.player != null) {
                    client.player.sendMessage(
                            Text.literal("Minimal Armor Outline: " + (OutlineConfig.enabled ? "§aON" : "§cOFF")),
                            true
                    );
                }
            }
            while (openSettingsKey.wasPressed()) {
                client.setScreen(new OutlineConfigScreen(client.currentScreen));
            }
        });
    }
}
