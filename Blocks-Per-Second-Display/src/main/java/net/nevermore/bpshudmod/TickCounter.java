package net.nevermore.bpshudmod;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public class TickCounter {
    public static int ticks = 0;
    public static int seconds = 0;

    public static double blocksBrokenLastSecond = 0;
    public static double blocksBrokenThisSecond = 0;
    public static double blocksPlacedThisSecond = 0;
    public static double blocksPlacedLastSecond = 0;
    public static double smoothBBPS = 0.0;
    public static double smoothBPPS = 0.0;
    public static double smoothing = 0.5;

    public static void register() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            ticks++;

            if (ticks >= 20) { // 20 ticks = 1 second
                ticks = 0;
                seconds++;

                //Smooth BBrokenPS
                smoothBBPS = (smoothBBPS * (1.0 - smoothing)) + (blocksBrokenThisSecond * smoothing);
                //Smooth BPlacedPS
                smoothBPPS = (smoothBPPS * (1.0 - smoothing)) + (blocksPlacedThisSecond * smoothing);

                // Move this second's count into the "last second" slot
                blocksBrokenLastSecond = blocksBrokenThisSecond;
                blocksPlacedLastSecond = blocksPlacedThisSecond;


                // Reset for the next second
                blocksBrokenThisSecond = 0;
                blocksPlacedThisSecond = 0;
            }
        });
    }
}

