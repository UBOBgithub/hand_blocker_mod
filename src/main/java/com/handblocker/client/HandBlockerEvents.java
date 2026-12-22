package com.handblocker.client;

import com.handblocker.HandBlockerMod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.client.event.RenderGuiLayerEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;

@EventBusSubscriber(modid = HandBlockerMod.MOD_ID, bus = EventBusSubscriber.Bus.GAME, value = Dist.CLIENT)
public final class HandBlockerEvents {
    private static final int BORDER_COLOR = 0xEEFF3B30;
    private static final int TINT_COLOR = 0x33FF3B30;
    private static final int LOCK_OUTLINE_COLOR = 0xFF1A1A1A;
    private static final int LOCK_SHACKLE_COLOR = 0xFFD9DEE3;
    private static final int LOCK_BODY_COLOR = 0xFFFF453A;
    private static final int LOCK_KEYHOLE_COLOR = 0xFF2A0908;

    private HandBlockerEvents() {
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        while (HandBlockerClient.TOGGLE_LOCK_KEY.consumeClick()) {
            HandBlockerState.toggle();
        }

        if (HandBlockerState.isLocked()) {
            Minecraft mc = Minecraft.getInstance();
            LocalPlayer player = mc.player;
            if (player != null && mc.gameMode != null
                    && player.isUsingItem()
                    && player.getUsedItemHand() == InteractionHand.OFF_HAND) {
                mc.gameMode.releaseUsingItem(player);
            }
        }
    }

    @SubscribeEvent
    public static void onInteractionKeyTriggered(InputEvent.InteractionKeyMappingTriggered event) {
        if (!HandBlockerState.isLocked()) {
            return;
        }
        if (event.isUseItem() && event.getHand() == InteractionHand.OFF_HAND) {
            event.setSwingHand(false);
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onRenderGuiLayer(RenderGuiLayerEvent.Post event) {
        if (!HandBlockerState.isLocked()) {
            return;
        }
        if (!event.getName().equals(VanillaGuiLayers.HOTBAR)) {
            return;
        }

        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null || player.isSpectator()) {
            return;
        }

        GuiGraphics guiGraphics = event.getGuiGraphics();
        int centerX = guiGraphics.guiWidth() / 2;
        int height = guiGraphics.guiHeight();

        // Vanilla off-hand 16x16 item slot coordinates (mirrored by main arm).
        int slotX = player.getMainArm() == HumanoidArm.RIGHT
                ? centerX - 91 - 26
                : centerX + 91 + 10;
        int slotY = height - 19;

        int left = slotX - 1;
        int top = slotY - 1;
        int right = slotX + 17;
        int bottom = slotY + 17;

        // Subtle red tint over the slot.
        guiGraphics.fill(slotX, slotY, slotX + 16, slotY + 16, TINT_COLOR);

        // Crisp 1px red border around the 18x18 off-hand slot.
        guiGraphics.fill(left, top, right, top + 1, BORDER_COLOR);
        guiGraphics.fill(left, bottom - 1, right, bottom, BORDER_COLOR);
        guiGraphics.fill(left, top + 1, left + 1, bottom - 1, BORDER_COLOR);
        guiGraphics.fill(right - 1, top + 1, right, bottom - 1, BORDER_COLOR);

        // Compact 7x8 padlock icon in the top-right corner of the slot.
        drawLockIcon(guiGraphics, slotX + 10, slotY - 2);
    }

    private static void drawLockIcon(GuiGraphics g, int x, int y) {
        // Dark outline backing for readability against any background.
        g.fill(x + 1, y, x + 6, y + 3, LOCK_OUTLINE_COLOR);
        g.fill(x, y + 3, x + 7, y + 8, LOCK_OUTLINE_COLOR);

        // Metallic shackle arch.
        g.fill(x + 2, y + 1, x + 5, y + 2, LOCK_SHACKLE_COLOR);
        g.fill(x + 2, y + 2, x + 3, y + 3, LOCK_SHACKLE_COLOR);
        g.fill(x + 4, y + 2, x + 5, y + 3, LOCK_SHACKLE_COLOR);

        // Red lock body.
        g.fill(x + 1, y + 4, x + 6, y + 7, LOCK_BODY_COLOR);

        // Keyhole dot.
        g.fill(x + 3, y + 5, x + 4, y + 7, LOCK_KEYHOLE_COLOR);
    }
}
