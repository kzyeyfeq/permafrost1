package com.permafrost.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.permafrost.Permafrost;
import com.permafrost.warmth.ClientWarmthData;
import net.minecraft.client.gui.GuiComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.gui.overlay.IGuiOverlay;

public final class WarmthOverlay {
    private static final ResourceLocation ICONS =
            new ResourceLocation(Permafrost.MODID, "textures/gui/warmth.png");

    /** Шкала температуры: 10 значков над шкалой голода, цвет зависит от стадии. */
    public static final IGuiOverlay BAR = (gui, poseStack, partialTick, width, height) -> {
        if (!gui.shouldDrawSurvivalElements()) return;
        gui.setupOverlayRenderState(true, false, ICONS);

        float value = ClientWarmthData.value;
        int row = Math.max(0, Math.min(3, ClientWarmthData.stage)) * 9;
        int left = width / 2 + 91;
        int top = height - gui.rightHeight;

        for (int i = 0; i < 10; i++) {
            int x = left - i * 8 - 9;
            float from = i * 10.0F;
            int u;
            if (value >= from + 10.0F) {
                u = 18;         // полный
            } else if (value >= from + 5.0F) {
                u = 9;          // половина
            } else {
                u = 0;          // пустой
            }
            gui.blit(poseStack, x, top, u, row, 9, 9);
        }
        gui.rightHeight += 10;
    };

    /** Иней по краям экрана, сильнее при низкой температуре. */
    public static final IGuiOverlay FROST = (gui, poseStack, partialTick, width, height) -> {
        float value = ClientWarmthData.value;
        if (value >= 60.0F || !gui.shouldDrawSurvivalElements()) return;
        float strength = Math.min(1.0F, (60.0F - value) / 60.0F);
        drawFrost(poseStack, width, height, strength);
    };

    private static void drawFrost(PoseStack ps, int w, int h, float strength) {
        int bands = 14;
        int unit = Math.max(2, h / 90);
        for (int i = 0; i < bands; i++) {
            float fade = 1.0F - (float) i / bands;
            int alpha = (int) (255.0F * strength * 0.6F * fade * fade);
            if (alpha <= 0) continue;
            int color = (alpha << 24) | 0xE8F4FF;
            int a = i * unit;
            int b = (i + 1) * unit;
            GuiComponent.fill(ps, 0, a, w, b, color);          // верх
            GuiComponent.fill(ps, 0, h - b, w, h - a, color);  // низ
            GuiComponent.fill(ps, a, b, b, h - b, color);      // лево
            GuiComponent.fill(ps, w - b, b, w - a, h - b, color); // право
        }
    }

    private WarmthOverlay() {}
}
