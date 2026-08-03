package net.nevermore.bpshudmod;

import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.util.ActionResult;
import net.minecraft.item.BlockItem;

public class BlockPlaceListener {
    public static double blocksPlaced = 0;

    public static void register() {
        UseBlockCallback.EVENT.register((player, world, hand, hitResult) -> {
            if (!world.isClient()) {
                // Check if the player is holding a block item
                if (player.getStackInHand(hand).getItem() instanceof BlockItem) {
                    blocksPlaced++;
                    TickCounter.blocksPlacedThisSecond++;
                }
            }
            return ActionResult.PASS;
        });
    }
    public static double getBlocksPlaced() {
        return blocksPlaced;
    }
}
