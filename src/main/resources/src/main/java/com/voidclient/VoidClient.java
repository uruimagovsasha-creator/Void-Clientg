package com.voidclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class VoidClient implements ClientModInitializer {
    private static boolean wasPressed = false;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            boolean pressed = GLFW.glfwGetKey(
                client.getWindow().getHandle(),
                GLFW.GLFW_KEY_RIGHT_SHIFT
            ) == GLFW.GLFW_PRESS;

            if (pressed && !wasPressed && client.currentScreen == null) {
                client.setScreen(new VoidMenu());
            }

            wasPressed = pressed;
        });
    }

    private static class VoidMenu extends Screen {
        protected VoidMenu() {
            super(Text.literal("Void Client"));
        }

        @Override
        public void render(DrawContext context, int mouseX,
                           int mouseY, float delta) {
            context.fill(0, 0, width, height, 0x99000000);

            int left = width / 2 - 110;
            int top = height / 2 - 65;

            context.fill(left, top, left + 220, top + 130,
                0xFF171322);

            context.fill(left, top, left + 220, top + 3,
                0xFF8844FF);

            context.drawCenteredTextWithShadow(
                textRenderer,
                Text.literal("VOID CLIENT"),
                width / 2,
                top + 18,
                0xFFFFFFFF
            );

            context.drawCenteredTextWithShadow(
                textRenderer,
                Text.literal("Client menu"),
                width / 2,
                top + 48,
                0xFFBBBBBB
            );

            context.drawCenteredTextWithShadow(
                textRenderer,
                Text.literal("Press ESC to close"),
                width / 2,
                top + 95,
                0xFFAAAAAA
            );

            super.render(context, mouseX, mouseY, delta);
        }
    }
}
