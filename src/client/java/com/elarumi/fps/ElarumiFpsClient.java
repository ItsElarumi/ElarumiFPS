package com.elarumi.fps;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

public class ElarumiFpsClient implements ClientModInitializer {

    private static final int PURPLE = 0xFFB66CFF;
    private static final int WHITE = 0xFFFFFFFF;
    private static final int MUTED = 0xFFCBA6FF;
    private static final int BACKGROUND = 0xB0100D18;

    @Override
    public void onInitializeClient() {
        HudElementRegistry.addLast(
            Identifier.fromNamespaceAndPath("elarumi_fps", "fps_counter"),
            (graphics, deltaTracker) -> render(graphics)
        );
    }

    private static void render(
        net.minecraft.client.gui.GuiGraphics graphics
    ) {
        Minecraft minecraft = Minecraft.getInstance();

        if (minecraft.level == null || minecraft.options.hideGui) {
            return;
        }

        int x = 8;
        int y = 8;

        // Background
        graphics.fill(x, y, x + 104, y + 39, BACKGROUND);

        // Purple accent
        graphics.fill(x, y, x + 2, y + 39, PURPLE);

        // Branding
        graphics.drawString(
            minecraft.font,
            "ELARUMI",
            x + 8,
            y + 5,
            MUTED,
            false
        );

        // Live FPS
        String fps = minecraft.getFps() + " FPS";

        graphics.drawString(
            minecraft.font,
            fps,
            x + 8,
            y + 19,
            WHITE,
            false
        );
    }
}
