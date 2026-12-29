
package com.novex;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class NovexScreen extends Screen {

    public NovexScreen() {
        super(Component.literal("NOVEX CLIENT"));
    }

    @Override
    public void render(
        GuiGraphics graphics,
        int mouseX,
        int mouseY,
        float delta
    ) {
        this.renderBackground(graphics, mouseX, mouseY, delta);

        int centerX = this.width / 2;
        int centerY = this.height / 2;

        graphics.fill(
            centerX - 150,
            centerY - 110,
            centerX + 150,
            centerY + 110,
            0xEE151515
        );

        graphics.drawCenteredString(
            this.font,
            "NOVEX CLIENT",
            centerX,
            centerY - 85,
            0xFFFFC928
        );

        graphics.drawCenteredString(
            this.font,
            "Welcome to NOVEX",
            centerX,
            centerY - 55,
            0xFFFFFFFF
        );

        super.render(graphics, mouseX, mouseY, delta);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
