// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.utils;

import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.item.ItemStack;
import net.minecraft.client.Minecraft;
import net.minecraft.util.text.TextFormatting;
import com.brandon3055.brandonscore.utils.Utils;
import net.minecraft.util.text.translation.I18n;
import com.brandon3055.brandonscore.utils.InfoHelper;
import java.util.ArrayList;
import com.brandon3055.brandonscore.client.ResourceHelperBC;
import net.minecraft.client.gui.Gui;
import java.util.Iterator;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.fml.client.config.GuiUtils;
import net.minecraft.client.gui.FontRenderer;
import java.util.List;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;

public class GuiHelper
{
    public static final double PXL128 = 0.0078125;
    public static final double PXL256 = 0.00390625;
    
    public static boolean isInRect(final int x, final int y, final int xSize, final int ySize, final int mouseX, final int mouseY) {
        return mouseX >= x && mouseX < x + xSize && mouseY >= y && mouseY < y + ySize;
    }
    
    public static void drawTexturedRect(final int x, final int y, final int u, final int v, final int width, final int height) {
        drawTexturedRect(x, y, width, height, u, v, width, height, 0.0, 0.00390625);
    }
    
    public static void drawTexturedRect(final double x, final double y, final double width, final double height, final int u, final int v, final int uSize, final int vSize, final double zLevel, final double pxl) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexBuffer = tessellator.func_178180_c();
        vertexBuffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        vertexBuffer.func_181662_b(x, y + height, zLevel).func_187315_a(u * pxl, (v + vSize) * pxl).func_181675_d();
        vertexBuffer.func_181662_b(x + width, y + height, zLevel).func_187315_a((u + uSize) * pxl, (v + vSize) * pxl).func_181675_d();
        vertexBuffer.func_181662_b(x + width, y, zLevel).func_187315_a((u + uSize) * pxl, v * pxl).func_181675_d();
        vertexBuffer.func_181662_b(x, y, zLevel).func_187315_a(u * pxl, v * pxl).func_181675_d();
        tessellator.func_78381_a();
    }
    
    public static void drawTiledTextureRectWithTrim(final int xPos, final int yPos, final int xSize, final int ySize, final int topTrim, final int leftTrim, final int bottomTrim, final int rightTrim, final int texU, final int texV, final int texWidth, final int texHeight, final double zLevel) {
        int trimWidth = texWidth - leftTrim - rightTrim;
        final int trimHeight = texHeight - topTrim - bottomTrim;
        if (xSize <= texWidth) {
            trimWidth = Math.min(trimWidth, xSize - rightTrim);
        }
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        for (int x = 0; x < xSize; x += trimWidth) {
            int rWidth = Math.min(xSize - x, trimWidth);
            final int trimU = (x == 0) ? texU : ((x + texWidth <= xSize) ? (texU + leftTrim) : (texU + (texWidth - (xSize - x))));
            bufferTexturedModalRect(buffer, xPos + x, yPos, trimU, texV, rWidth, topTrim, zLevel);
            bufferTexturedModalRect(buffer, xPos + x, yPos + ySize - bottomTrim, trimU, texV + texHeight - bottomTrim, rWidth, bottomTrim, zLevel);
            rWidth = Math.min(xSize - x - leftTrim - rightTrim, trimWidth);
            for (int y = 0; y < ySize; y += trimHeight) {
                final int rHeight = Math.min(ySize - y - topTrim - bottomTrim, trimHeight);
                final int trimV = (y + texHeight <= ySize) ? (texV + topTrim) : (texV + (texHeight - (ySize - y)));
                if (x == 0) {
                    bufferTexturedModalRect(buffer, xPos, yPos + y + topTrim, texU, trimV, leftTrim, rHeight, zLevel);
                    bufferTexturedModalRect(buffer, xPos + xSize - rightTrim, yPos + y + topTrim, trimU + texWidth - rightTrim, trimV, rightTrim, rHeight, zLevel);
                }
                bufferTexturedModalRect(buffer, xPos + x + leftTrim, yPos + y + topTrim, texU + leftTrim, texV + topTrim, rWidth, rHeight, zLevel);
            }
        }
        tessellator.func_78381_a();
    }
    
    private static void bufferTexturedModalRect(final BufferBuilder buffer, final int x, final int y, final int textureX, final int textureY, final int width, final int height, final double zLevel) {
        buffer.func_181662_b((double)x, (double)(y + height), zLevel).func_187315_a((double)(textureX * 0.00390625f), (double)((textureY + height) * 0.00390625f)).func_181675_d();
        buffer.func_181662_b((double)(x + width), (double)(y + height), zLevel).func_187315_a((double)((textureX + width) * 0.00390625f), (double)((textureY + height) * 0.00390625f)).func_181675_d();
        buffer.func_181662_b((double)(x + width), (double)y, zLevel).func_187315_a((double)((textureX + width) * 0.00390625f), (double)(textureY * 0.00390625f)).func_181675_d();
        buffer.func_181662_b((double)x, (double)y, zLevel).func_187315_a((double)(textureX * 0.00390625f), (double)(textureY * 0.00390625f)).func_181675_d();
    }
    
    public static void drawHoveringText(final List list, final int x, final int y, final FontRenderer font, final int guiWidth, final int guiHeight) {
        GuiUtils.drawHoveringText(list, x, y, guiWidth, guiHeight, -1, font);
    }
    
    public static void drawHoveringTextScaled(final List list, int mouseX, int mouseY, final FontRenderer font, final float fade, final double scale, final int guiWidth, final int guiHeight) {
        if (!list.isEmpty()) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179101_C();
            RenderHelper.func_74518_a();
            GlStateManager.func_179140_f();
            GlStateManager.func_179097_i();
            GlStateManager.func_179139_a(scale, scale, 1.0);
            mouseX /= (int)scale;
            mouseY /= (int)scale;
            int tooltipTextWidth = 0;
            for (final Object aList : list) {
                final String s = (String)aList;
                final int l = font.func_78256_a(s);
                if (l > tooltipTextWidth) {
                    tooltipTextWidth = l;
                }
            }
            int tooltipX = mouseX + 12;
            int tooltipY = mouseY - 12;
            int tooltipHeight = 6;
            if (list.size() > 1) {
                tooltipHeight += 2 + (list.size() - 1) * 10;
            }
            if (tooltipX + tooltipTextWidth > (int)(guiWidth / scale)) {
                tooltipX -= 28 + tooltipTextWidth;
            }
            if (tooltipY + tooltipHeight + 6 > (int)(guiHeight / scale)) {
                tooltipY = (int)(guiHeight / scale) - tooltipHeight - 6;
            }
            final int backgroundColor = -267386864;
            drawGradientRect(tooltipX - 3, tooltipY - 4, tooltipX + tooltipTextWidth + 3, tooltipY - 3, backgroundColor, backgroundColor, fade, scale);
            drawGradientRect(tooltipX - 3, tooltipY + tooltipHeight + 3, tooltipX + tooltipTextWidth + 3, tooltipY + tooltipHeight + 4, backgroundColor, backgroundColor, fade, scale);
            drawGradientRect(tooltipX - 3, tooltipY - 3, tooltipX + tooltipTextWidth + 3, tooltipY + tooltipHeight + 3, backgroundColor, backgroundColor, fade, scale);
            drawGradientRect(tooltipX - 4, tooltipY - 3, tooltipX - 3, tooltipY + tooltipHeight + 3, backgroundColor, backgroundColor, fade, scale);
            drawGradientRect(tooltipX + tooltipTextWidth + 3, tooltipY - 3, tooltipX + tooltipTextWidth + 4, tooltipY + tooltipHeight + 3, backgroundColor, backgroundColor, fade, scale);
            final int k1 = 1347420415;
            final int l2 = (k1 & 0xFEFEFE) >> 1 | (k1 & 0xFF000000);
            drawGradientRect(tooltipX - 3, tooltipY - 3 + 1, tooltipX - 3 + 1, tooltipY + tooltipHeight + 3 - 1, k1, l2, fade, scale);
            drawGradientRect(tooltipX + tooltipTextWidth + 2, tooltipY - 3 + 1, tooltipX + tooltipTextWidth + 3, tooltipY + tooltipHeight + 3 - 1, k1, l2, fade, scale);
            drawGradientRect(tooltipX - 3, tooltipY - 3, tooltipX + tooltipTextWidth + 3, tooltipY - 3 + 1, k1, k1, fade, scale);
            drawGradientRect(tooltipX - 3, tooltipY + tooltipHeight + 2, tooltipX + tooltipTextWidth + 3, tooltipY + tooltipHeight + 3, l2, l2, fade, scale);
            for (int i2 = 0; i2 < list.size(); ++i2) {
                final String s2 = list.get(i2);
                GlStateManager.func_179147_l();
                GlStateManager.func_179118_c();
                OpenGlHelper.func_148821_a(770, 771, 1, 0);
                font.func_175063_a(s2, (float)tooltipX, (float)tooltipY, (int)(fade * 240.0f) + 16 << 24 | 0xFFFFFF);
                GlStateManager.func_179141_d();
                tooltipY += 10;
            }
            GlStateManager.func_179145_e();
            GlStateManager.func_179126_j();
            RenderHelper.func_74519_b();
            GlStateManager.func_179091_B();
            GlStateManager.func_179121_F();
        }
    }
    
    public static void drawGradientRect(final int left, final int top, final int right, final int bottom, final int colour1, final int colour2, final float fade, final double zLevel) {
        final float f = (colour1 >> 24 & 0xFF) / 255.0f * fade;
        final float f2 = (colour1 >> 16 & 0xFF) / 255.0f;
        final float f3 = (colour1 >> 8 & 0xFF) / 255.0f;
        final float f4 = (colour1 & 0xFF) / 255.0f;
        final float f5 = (colour2 >> 24 & 0xFF) / 255.0f * fade;
        final float f6 = (colour2 >> 16 & 0xFF) / 255.0f;
        final float f7 = (colour2 >> 8 & 0xFF) / 255.0f;
        final float f8 = (colour2 & 0xFF) / 255.0f;
        GlStateManager.func_179090_x();
        GlStateManager.func_179147_l();
        GlStateManager.func_179118_c();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_179103_j(7425);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        vertexbuffer.func_181662_b((double)right, (double)top, zLevel).func_181666_a(f2, f3, f4, f).func_181675_d();
        vertexbuffer.func_181662_b((double)left, (double)top, zLevel).func_181666_a(f2, f3, f4, f).func_181675_d();
        vertexbuffer.func_181662_b((double)left, (double)bottom, zLevel).func_181666_a(f6, f7, f8, f5).func_181675_d();
        vertexbuffer.func_181662_b((double)right, (double)bottom, zLevel).func_181666_a(f6, f7, f8, f5).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179103_j(7424);
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        GlStateManager.func_179098_w();
    }
    
    public static void drawEnergyBar(final Gui gui, final int posX, final int posZ, final int size, final long energy, final long maxEnergy) {
        drawEnergyBar(gui, posX, posZ, size, false, energy, maxEnergy, false, 0, 0);
    }
    
    public static void drawEnergyBar(final Gui gui, int posX, int posY, final int size, final boolean horizontal, final long energy, final long maxEnergy, final boolean toolTip, final int mouseX, final int mouseY) {
        ResourceHelperBC.bindTexture("textures/gui/energy_gui.png");
        final int draw = (int)(energy / (double)maxEnergy * (size - 2));
        final boolean inRect = isInRect(posX, posY, size, 14, mouseX, mouseY);
        if (horizontal) {
            final int x = posY;
            posY = posX;
            posX = x;
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)(size + posY * 2), 0.0f, 0.0f);
            GlStateManager.func_179114_b(90.0f, 0.0f, 0.0f, 1.0f);
        }
        GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
        gui.func_73729_b(posX, posY, 0, 0, 14, size);
        gui.func_73729_b(posX, posY + size - 1, 0, 255, 14, 1);
        gui.func_73729_b(posX + 1, posY + size - draw - 1, 14, size - draw, 12, draw);
        if (horizontal) {
            GlStateManager.func_179121_F();
        }
        if (toolTip && inRect) {
            final List<String> list = new ArrayList<String>();
            list.add(InfoHelper.ITC() + I18n.func_74838_a("gui.de.energyStorage.txt"));
            list.add(InfoHelper.HITC() + Utils.formatNumber(energy) + " / " + Utils.formatNumber(maxEnergy));
            list.add(TextFormatting.GRAY + "[" + Utils.addCommas(energy) + " RF]");
            drawHoveringText(list, mouseX, mouseY, Minecraft.func_71410_x().field_71466_p, Minecraft.func_71410_x().field_71443_c, Minecraft.func_71410_x().field_71440_d);
        }
    }
    
    public static void drawGuiBaseBackground(final Gui gui, final int posX, final int posY, final int xSize, final int ySize) {
        ResourceHelperBC.bindTexture("textures/gui/base_gui.png");
        GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
        gui.func_73729_b(posX, posY, 0, 0, xSize - 3, ySize - 3);
        gui.func_73729_b(posX + xSize - 3, posY, 253, 0, 3, ySize - 3);
        gui.func_73729_b(posX, posY + ySize - 3, 0, 253, xSize - 3, 3);
        gui.func_73729_b(posX + xSize - 3, posY + ySize - 3, 253, 253, 3, 3);
    }
    
    public static void drawPlayerSlots(final Gui gui, int posX, final int posY, final boolean center) {
        ResourceHelperBC.bindTexture("textures/gui/bc_widgets.png");
        if (center) {
            posX -= 81;
        }
        for (int y = 0; y < 3; ++y) {
            for (int x = 0; x < 9; ++x) {
                gui.func_73729_b(posX + x * 18, posY + y * 18, 138, 0, 18, 18);
            }
        }
        for (int x2 = 0; x2 < 9; ++x2) {
            gui.func_73729_b(posX + x2 * 18, posY + 58, 138, 0, 18, 18);
        }
    }
    
    public static void drawCenteredString(final FontRenderer fontRenderer, final String text, final int x, final int y, final int color, final boolean dropShadow) {
        fontRenderer.func_175065_a(text, (float)(x - fontRenderer.func_78256_a(text) / 2), (float)y, color, dropShadow);
    }
    
    public static void drawCenteredSplitString(final FontRenderer fontRenderer, final String str, final int x, int y, final int wrapWidth, final int color, final boolean dropShadow) {
        for (final String s : fontRenderer.func_78271_c(str, wrapWidth)) {
            drawCenteredString(fontRenderer, s, x, y, color, dropShadow);
            y += fontRenderer.field_78288_b;
        }
    }
    
    public static void drawStack2D(final ItemStack stack, final Minecraft mc, final int x, final int y, final float scale) {
        if (stack.func_190926_b()) {
            return;
        }
        RenderHelper.func_74520_c();
        GlStateManager.func_179109_b(0.0f, 0.0f, 32.0f);
        mc.func_175599_af().field_77023_b = 200.0f;
        final FontRenderer font = mc.field_71466_p;
        mc.func_175599_af().func_180450_b(stack, x, y);
        final String count = (stack.func_190916_E() > 1) ? String.valueOf(stack.func_190916_E()) : "";
        mc.func_175599_af().func_180453_a(font, stack, x, y, count);
        mc.func_175599_af().field_77023_b = 0.0f;
    }
    
    public static void drawStack(final ItemStack stack, final Minecraft mc, final int x, final int y, final float scale) {
        if (stack.func_190926_b()) {
            return;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x, (float)y, 300.0f);
        GlStateManager.func_179152_a(scale, scale, scale);
        GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
        mc.func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.NONE);
        GlStateManager.func_179121_F();
    }
    
    public static void drawGradientRect(final int posX, final int posY, final int xSize, final int ySize, final int colour, final int colour2) {
        drawGradientRect(posX, posY, posX + xSize, posY + ySize, colour, colour2, 1.0f, 0.0);
    }
    
    public static void drawColouredRect(final int posX, final int posY, final int xSize, final int ySize, final int colour) {
        drawGradientRect(posX, posY, posX + xSize, posY + ySize, colour, colour, 1.0f, 0.0);
    }
    
    public static void drawBorderedRect(final int posX, final int posY, final int xSize, final int ySize, final int borderWidth, final int fillColour, final int borderColour) {
        drawColouredRect(posX, posY, xSize, borderWidth, borderColour);
        drawColouredRect(posX, posY + ySize - borderWidth, xSize, borderWidth, borderColour);
        drawColouredRect(posX, posY + borderWidth, borderWidth, ySize - 2 * borderWidth, borderColour);
        drawColouredRect(posX + xSize - borderWidth, posY + borderWidth, borderWidth, ySize - 2 * borderWidth, borderColour);
        drawColouredRect(posX + borderWidth, posY + borderWidth, xSize - 2 * borderWidth, ySize - 2 * borderWidth, fillColour);
    }
}
