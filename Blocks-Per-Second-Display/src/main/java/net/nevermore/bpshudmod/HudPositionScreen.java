package net.nevermore.bpshudmod;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;

public class HudPositionScreen extends Screen {

    private boolean dragging = false;
    private int dragOffsetX;
    private int dragOffsetY;

    protected HudPositionScreen() {
        super(Text.literal("Move HUD"));
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        // Check if the mouse clicked inside the HUD box
        if (mouseX >= HudConfig.hudX && mouseX <= HudConfig.hudX + 100 &&
                mouseY >= HudConfig.hudY && mouseY <= HudConfig.hudY + 20) {

            dragging = true;
            dragOffsetX = (int) mouseX - HudConfig.hudX;
            dragOffsetY = (int) mouseY - HudConfig.hudY;
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        dragging = false;
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double dx, double dy) {
        if (dragging) {
            HudConfig.set((int) mouseX - dragOffsetX, (int) mouseY - dragOffsetY);
            return true;
        }
        return super.mouseDragged(mouseX, mouseY, button, dx, dy);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);

        // Draw a box where the HUD will be
        context.fill(HudConfig.hudX, HudConfig.hudY, HudConfig.hudX, HudConfig.hudY, 0xF0FFFFFF);

        assert client != null;
        context.drawText(client.textRenderer, BpsHudMod.blocksPersecond() + " Blocks/Second", HudConfig.hudX, HudConfig.hudY, 0xFFFFFF, true);
    }
}
