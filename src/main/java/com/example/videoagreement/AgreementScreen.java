package com.example.videoagreement;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.network.chat.Component;

public final class AgreementScreen extends Screen {
    private final String worldKey;

    public AgreementScreen(String worldKey) {
        super(Component.literal("Video Participation Agreement"));
        this.worldKey = worldKey;
    }

    @Override
    protected void init() {
        int buttonWidth = 120;
        int gap = 16;
        int left = (this.width - (buttonWidth * 2 + gap)) / 2;
        int buttonY = this.height / 2 + 42;

        this.addRenderableWidget(Button.builder(Component.literal("AGREE"), button -> {
            AgreementStore.accept(worldKey);
            if (this.minecraft != null) {
                this.minecraft.setScreen(null);
            }
        }).bounds(left, buttonY, buttonWidth, 24).build());

        this.addRenderableWidget(Button.builder(Component.literal("DECLINE"), button -> {
            if (this.minecraft != null) {
                this.minecraft.disconnect(new TitleScreen());
            }
        }).bounds(left + buttonWidth + gap, buttonY, buttonWidth, 24).build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics, mouseX, mouseY, partialTick);

        int centerX = this.width / 2;
        int centerY = this.height / 2;

        graphics.drawCenteredString(this.font, this.title, centerX, centerY - 62, 0xFFFFFF);
        graphics.drawCenteredString(this.font,
                Component.literal("This world is being recorded for a Minecraft video."),
                centerX, centerY - 28, 0xE0E0E0);
        graphics.drawCenteredString(this.font,
                Component.literal("By choosing AGREE, you consent to appearing in the video."),
                centerX, centerY - 14, 0xE0E0E0);
        graphics.drawCenteredString(this.font,
                Component.literal("Choose DECLINE if you do not want to take part."),
                centerX, centerY + 2, 0xE0E0E0);

        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return false;
    }

    @Override
    public boolean isPauseScreen() {
        return true;
    }
}
