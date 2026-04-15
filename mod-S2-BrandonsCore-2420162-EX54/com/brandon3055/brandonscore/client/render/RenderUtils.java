// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.render;

import net.minecraft.client.renderer.entity.RenderManager;
import com.brandon3055.brandonscore.client.utils.GuiHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;

public class RenderUtils
{
    public static void drawTextInWorld(final Minecraft mc, final String text, final double x, final double y, final double z, final int color) {
        drawTextInWorld(mc, text, x, y, z, color, 2130706432, 1.0f);
    }
    
    public static void drawTextInWorld(final Minecraft mc, final String text, final double x, final double y, final double z, final int color, final int backgroundColour, final float scale) {
        final int strWidth = mc.field_71466_p.func_78256_a(text);
        final int strCenter = strWidth / 2;
        final int yOffset = -4;
        final RenderManager renderManager = mc.func_175598_ae();
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y, z);
        GlStateManager.func_187432_a(0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(-renderManager.field_78735_i, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(renderManager.field_78732_j, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179152_a(-0.025f * scale, -0.025f * scale, 0.025f * scale);
        GlStateManager.func_179140_f();
        GlStateManager.func_179132_a(false);
        GlStateManager.func_179097_i();
        GlStateManager.func_179147_l();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GuiHelper.drawColouredRect(-strCenter - 1, yOffset - 1, strWidth + 1, 9, backgroundColour);
        GlStateManager.func_179132_a(true);
        mc.field_71466_p.func_78276_b(text, -strCenter, yOffset, color);
        GlStateManager.func_179145_e();
        GlStateManager.func_179084_k();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179121_F();
    }
}
