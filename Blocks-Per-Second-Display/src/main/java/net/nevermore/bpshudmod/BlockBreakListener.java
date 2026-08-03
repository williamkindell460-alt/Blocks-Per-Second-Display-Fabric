package net.nevermore.bpshudmod;

import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;

public class BlockBreakListener {
	public static double blocksBroken = 0;
	public static void register() {
		PlayerBlockBreakEvents.AFTER.register((world, player, pos, state, entity) -> {
			// This runs whenever a player breaks a block
			if (!world.isClient()) {
				blocksBroken++;
				TickCounter.blocksBrokenThisSecond++;
			}
		});
	}
	public static double getBlocksBroken() {
		return blocksBroken;
	}
}
