package com.example.examplemod;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class HudOverlayHandler extends Gui {

    @SubscribeEvent
    public void onRenderPre(RenderGameOverlayEvent.Pre event) {
        if (event.getType() == RenderGameOverlayEvent.ElementType.FOOD) {
            event.setCanceled(true); // Скрываем стандартную полоску голода
        }
    }

    @SubscribeEvent
    public void onRenderPost(RenderGameOverlayEvent.Post event) {
        if (event.getType() != RenderGameOverlayEvent.ElementType.ALL) return;
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.player == null || mc.player.isCreative()) return;

        PlayerNeeds needs = mc.player.getCapability(NeedsProvider.NEEDS_CAP, null);
        if (needs == null) return;

        ScaledResolution res = new ScaledResolution(mc);
        int x = res.getScaledWidth() / 2 + 10;
        int y = res.getScaledHeight() - 39;

        // 1. Путин (внизу, золотисто-коричневая)
        drawBar(x, y, needs.getPoutine(), 0xFFD98A2B);
        // 2. Кленовый сироп (выше, янтарно-красная)
        drawBar(x, y - 7, needs.getMapleSyrup(), 0xFFC8321E);
        // 3. Тревожность (выше, фиолетовая)
        drawBar(x, y - 14, needs.getAnxiety(), 0xFF8E44AD);
        // 4. Усталость (самая верхняя, синяя)
        drawBar(x, y - 21, needs.getFatigue(), 0xFF2980B9);
    }

    private void drawBar(int x, int y, float value, int color) {
        drawRect(x, y, x + 81, y + 6, 0xAA000000);
        int width = (int) (value * 0.79f);
        if (width > 0) {
            drawRect(x + 1, y + 1, x + 1 + width, y + 5, color);
        }
    }
}
