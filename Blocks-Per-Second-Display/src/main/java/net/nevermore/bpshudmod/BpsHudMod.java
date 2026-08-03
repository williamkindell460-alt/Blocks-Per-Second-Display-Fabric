package net.nevermore.bpshudmod;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BpsHudMod implements ModInitializer {
	public static int color_value = 0xFFFFFF;
	public static final String MOD_ID = "bps-hud-mod";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.
		HudRenderCallback.EVENT.register(new HudOverlay());
		BlockBreakListener.register();
		BlockPlaceListener.register();
		TickCounter.register();
	}
	public static class HudOverlay implements HudRenderCallback {

		@Override
		public void onHudRender(DrawContext drawContext, float tickDelta) {
			if (!BpsHudClient.hudVisible) return;
			MinecraftClient client = MinecraftClient.getInstance();

			drawContext.drawText(
					client.textRenderer,
					blocksPersecond() + " Blocks/Second",
					HudConfig.hudX, HudConfig.hudY, color_value, true
			);
		}
	}
	public static Identifier id(String path) {
		return new Identifier(MOD_ID, path);
	}
	public static String blocksPersecond() {
		if (TickCounter.blocksPlacedLastSecond > 0){
			return  String.format("%.2f", TickCounter.smoothBPPS);
		}
		if (TickCounter.blocksBrokenLastSecond > 0) {
			return String.format("%.2f", TickCounter.smoothBBPS * -1);
		}
		return "0";
	}
}
