package com.sunghoamai;

import com.sunghoamai.item.RepeatingFlintlockPistolItem;
import com.sunghoamai.network.ModNetworking;
import com.sunghoamai.registry.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.render.entity.EmptyEntityRenderer;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class SungHoaMaiClient implements ClientModInitializer {
    public static KeyBinding reloadKey;
    public static KeyBinding inspectKey;

    @Override
    public void onInitializeClient() {
        ModNetworking.registerS2CPackets();

        EntityRendererRegistry.register(ModEntities.LEAD_BALL, EmptyEntityRenderer::new);

        reloadKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.sung_hoa_mai.reload",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_R,
                "key.categories.sung_hoa_mai"
        ));

        inspectKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.sung_hoa_mai.inspect",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_I,
                "key.categories.sung_hoa_mai"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;
            boolean holdingPistol = RepeatingFlintlockPistolItem.isHoldingPistolInMainHand(client.player)
                    || RepeatingFlintlockPistolItem.isDualWielding(client.player);

            while (reloadKey.wasPressed()) {
                if (holdingPistol) {
                    ModNetworking.sendReloadPacket();
                }
            }
            while (inspectKey.wasPressed()) {
                if (holdingPistol) {
                    ModNetworking.sendInspectPacket();
                }
            }
        });
    }
}
