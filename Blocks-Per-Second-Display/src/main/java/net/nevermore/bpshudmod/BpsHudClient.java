package net.nevermore.bpshudmod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class BpsHudClient implements ClientModInitializer {

    public static KeyBinding openHudEditor;
    public static KeyBinding hideTracker;
    public static boolean hudVisible = true;

    @Override
    public void onInitializeClient() {

        // Register keybinding
        openHudEditor = KeyBindingHelper.registerKeyBinding(
                new KeyBinding(
                        "key.bpshud.edit",
                        InputUtil.Type.KEYSYM,
                        GLFW.GLFW_KEY_H,
                        "Bps Hud"
                )
        );

        hideTracker = KeyBindingHelper.registerKeyBinding(
                new KeyBinding(
                        "key.bpshud.hide",
                        InputUtil.Type.KEYSYM,
                        GLFW.GLFW_KEY_P,
                        "Bps Hud"
                )
        );


        // Listen for key presses
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (openHudEditor.wasPressed()) {
                client.setScreen(new HudPositionScreen());
            }
        });
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (hideTracker.wasPressed()) {
                hudVisible = !hudVisible; // toggle visibility
            }
        });
    }
}
