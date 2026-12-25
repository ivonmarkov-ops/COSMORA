package com.cosmora.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class CosmeticScreen extends Screen {
    private static final int PANEL_WIDTH = 260;
    private static final int PANEL_HEIGHT = 190;

    public CosmeticScreen() {
        super(Component.literal("COSMORA"));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics);

        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;
        int right = left + PANEL_WIDTH;
        int bottom = top + PANEL_HEIGHT;

        // Dark fantasy panel
        graphics.fill(left, top, right, bottom, 0xF0181722);
        graphics.fill(left, top, right, top + 2, 0xFF9B5DE5);
        graphics.fill(left, bottom - 2, right, bottom, 0xFF9B5DE5);

        graphics.drawCenteredString(this.font, "COSMORA", this.width / 2, top + 14, 0xFFE9D8FF);
        graphics.drawCenteredString(this.font, "COSMETIC COLLECTION", this.width / 2, top + 31, 0xFFAAA0B8);

        graphics.drawString(this.font, "AURA", left + 18, top + 61, 0xFFC9B6E4, false);
        graphics.drawString(this.font, "WINGS", left + 18, top + 82, 0xFFC9B6E4, false);
        graphics.drawString(this.font, "BACK ACCESSORY", left + 18, top + 103, 0xFFC9B6E4, false);
        graphics.drawString(this.font, "CAPE", left + 18, top + 124, 0xFFC9B6E4, false);
        graphics.drawString(this.font, "EMOTES", left + 18, top + 145, 0xFFC9B6E4, false);

        String auraStatus = ClientEvents.isAuraEnabled() ? "ON" : "OFF";
        graphics.drawString(this.font, "Aura preview: " + auraStatus, left + 18, top + 166, 0xFFBFA6E8, false);
        graphics.drawCenteredString(this.font, "Press K to open • Click outside / ESC to close",
                this.width / 2, bottom + 10, 0xFFB5ADBF);

        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == 256) {
            this.onClose();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
