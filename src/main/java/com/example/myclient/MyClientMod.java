package com.example.myclient;

import com.mojang.blaze3d.matrix.MatrixStack;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod("myclient")
public class MyClientMod {
    public MyClientMod() {
        MinecraftForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void onRenderOverlay(RenderGameOverlayEvent.Text event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.gameSettings.showDebugInfo) return;

        MatrixStack matrixStack = event.getMatrixStack();
        int fps = Minecraft.getDebugFPS();
        mc.fontRenderer.drawStringWithShadow(matrixStack, "MyClient 1.16.5 | FPS: " + fps, 6, 6, 0x00FFAA);
    }
}
