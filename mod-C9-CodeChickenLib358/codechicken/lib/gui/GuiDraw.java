// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.gui;

import net.minecraft.client.gui.Gui;
import java.util.Iterator;
import net.minecraft.util.math.MathHelper;
import java.util.ArrayList;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.client.event.RenderTooltipEvent;
import net.minecraft.item.ItemStack;
import java.util.List;
import java.util.Collections;
import org.lwjgl.input.Mouse;
import java.awt.Point;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import java.awt.Dimension;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import codechicken.lib.colour.Colour;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.gui.FontRenderer;

public class GuiDraw
{
    public static final GuiHook gui;
    public static FontRenderer fontRenderer;
    public static TextureManager renderEngine;
    
    public static void drawRect(final int x, final int y, final int w, final int h, final int colour) {
        drawGradientRect(x, y, w, h, colour, colour);
    }
    
    public static void drawGradientRectDirect(final int left, final int top, final int right, final int bottom, final int colour1, final int colour2) {
        GuiDraw.gui.func_73733_a(left, top, right, bottom, colour1, colour2);
    }
    
    public static void drawGradientRect(final int x, final int y, final int w, final int h, final int colour1, final int colour2) {
        GuiDraw.gui.func_73733_a(x, y, x + w, y + h, colour1, colour2);
    }
    
    public static void drawTexturedModalRect(final int x, final int y, final int tx, final int ty, final int w, final int h) {
        GuiDraw.gui.func_73729_b(x, y, tx, ty, w, h);
    }
    
    public static void drawLine(final int x1, final int y1, final int x2, final int y2, final float thickness, final int colour) {
        GlStateManager.func_187441_d(thickness);
        GlStateManager.func_179090_x();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        Colour.glColourARGB(colour);
        final Tessellator tess = Tessellator.func_178181_a();
        final BufferBuilder vb = tess.func_178180_c();
        vb.func_181668_a(3, DefaultVertexFormats.field_181705_e);
        vb.func_181662_b((double)x1, (double)y1, (double)GuiDraw.gui.getZLevel()).func_181675_d();
        vb.func_181662_b((double)x2, (double)y2, (double)GuiDraw.gui.getZLevel()).func_181675_d();
        tess.func_78381_a();
        GlStateManager.func_179117_G();
        GlStateManager.func_179084_k();
        GlStateManager.func_179098_w();
    }
    
    public static void drawString(final String text, final int x, final int y, final int colour, final boolean shadow) {
        if (shadow) {
            GuiDraw.fontRenderer.func_175063_a(text, (float)x, (float)y, colour);
        }
        else {
            GuiDraw.fontRenderer.func_78276_b(text, x, y, colour);
        }
    }
    
    public static void drawString(final String text, final int x, final int y, final int colour) {
        drawString(text, x, y, colour, true);
    }
    
    public static void drawStringC(final String text, final int x, final int y, final int w, final int h, final int colour, final boolean shadow) {
        drawString(text, x + (w - getStringWidth(text)) / 2, y + (h - 8) / 2, colour, shadow);
    }
    
    public static void drawStringC(final String text, final int x, final int y, final int w, final int h, final int colour) {
        drawStringC(text, x, y, w, h, colour, true);
    }
    
    public static void drawStringC(final String text, final int x, final int y, final int colour, final boolean shadow) {
        drawString(text, x - getStringWidth(text) / 2, y, colour, shadow);
    }
    
    public static void drawStringC(final String text, final int x, final int y, final int colour) {
        drawStringC(text, x, y, colour, true);
    }
    
    public static void drawStringR(final String text, final int x, final int y, final int colour, final boolean shadow) {
        drawString(text, x - getStringWidth(text), y, colour, shadow);
    }
    
    public static void drawStringR(final String text, final int x, final int y, final int colour) {
        drawStringR(text, x, y, colour, true);
    }
    
    public static int getStringWidth(final String s) {
        if (s == null || s.equals("")) {
            return 0;
        }
        return GuiDraw.fontRenderer.func_78256_a(TextFormatting.func_110646_a(s));
    }
    
    public static Dimension getDisplaySize() {
        final Minecraft mc = Minecraft.func_71410_x();
        final ScaledResolution res = new ScaledResolution(mc);
        return new Dimension(res.func_78326_a(), res.func_78328_b());
    }
    
    public static Dimension getDisplayRes() {
        final Minecraft mc = Minecraft.func_71410_x();
        return new Dimension(mc.field_71443_c, mc.field_71440_d);
    }
    
    public static Point getMousePosition(final int eventX, final int eventY) {
        final Dimension size = getDisplaySize();
        final Dimension res = getDisplayRes();
        return new Point(eventX * size.width / res.width, size.height - eventY * size.height / res.height - 1);
    }
    
    public static Point getMousePosition() {
        return getMousePosition(Mouse.getX(), Mouse.getY());
    }
    
    public static void drawTip(final int x, final int y, final String text) {
        drawMultiLineTip(x, y, Collections.singletonList(text));
    }
    
    public static void drawMultiLineTip(final int x, final int y, final List<String> list) {
        drawMultiLineTip(ItemStack.field_190927_a, x, y, list);
    }
    
    public static void drawMultiLineTip(final ItemStack stack, int x, int y, List<String> lines) {
        if (lines.isEmpty()) {
            return;
        }
        final ScaledResolution res = new ScaledResolution(Minecraft.func_71410_x());
        int screenWidth = res.func_78326_a();
        int screenHeight = res.func_78328_b();
        final RenderTooltipEvent.Pre event = new RenderTooltipEvent.Pre(stack, (List)lines, x, y, screenWidth, screenHeight, -1, GuiDraw.fontRenderer);
        if (MinecraftForge.EVENT_BUS.post((Event)event)) {
            return;
        }
        x = event.getX();
        y = event.getY();
        screenWidth = event.getScreenWidth();
        screenHeight = event.getScreenHeight();
        final int maxTextWidth = event.getMaxWidth();
        final FontRenderer font = event.getFontRenderer();
        GlStateManager.func_179101_C();
        RenderHelper.func_74518_a();
        GlStateManager.func_179140_f();
        GlStateManager.func_179097_i();
        int tooltipTextWidth = 0;
        for (final String textLine : lines) {
            final int textLineWidth = font.func_78256_a(textLine);
            if (textLineWidth > tooltipTextWidth) {
                tooltipTextWidth = textLineWidth;
            }
        }
        boolean needsWrap = false;
        int titleLinesCount = 1;
        int tooltipX = x + 12;
        if (tooltipX + tooltipTextWidth + 4 > screenWidth) {
            tooltipX = x - 16 - tooltipTextWidth;
            if (tooltipX < 4) {
                if (x > screenWidth / 2) {
                    tooltipTextWidth = x - 12 - 8;
                }
                else {
                    tooltipTextWidth = screenWidth - 16 - x;
                }
                needsWrap = true;
            }
        }
        if (maxTextWidth > 0 && tooltipTextWidth > maxTextWidth) {
            tooltipTextWidth = maxTextWidth;
            needsWrap = true;
        }
        if (needsWrap) {
            int wrappedTooltipWidth = 0;
            final List<String> wrappedTextLines = new ArrayList<String>();
            for (int i = 0; i < lines.size(); ++i) {
                final String textLine2 = lines.get(i);
                final List<String> wrappedLine = font.func_78271_c(textLine2, tooltipTextWidth);
                if (i == 0) {
                    titleLinesCount = wrappedLine.size();
                }
                for (final String line : wrappedLine) {
                    final int lineWidth = font.func_78256_a(line);
                    if (lineWidth > wrappedTooltipWidth) {
                        wrappedTooltipWidth = lineWidth;
                    }
                    wrappedTextLines.add(line);
                }
            }
            tooltipTextWidth = wrappedTooltipWidth;
            lines = wrappedTextLines;
            if (x > screenWidth / 2) {
                tooltipX = x - 16 - tooltipTextWidth;
            }
            else {
                tooltipX = x;
            }
        }
        int tooltipY = y;
        int tooltipHeight = 8;
        if (lines.size() > 1) {
            tooltipHeight += (lines.size() - 1) * 10;
            if (lines.size() > titleLinesCount) {
                tooltipHeight += 2;
            }
        }
        tooltipY = MathHelper.func_76125_a(tooltipY, 6, screenHeight - 6);
        if (tooltipY + tooltipHeight + 6 > screenHeight) {
            tooltipY = screenHeight - tooltipHeight - 6;
        }
        final int backgroundColor = -267386864;
        drawGradientRectDirect(tooltipX - 3, tooltipY - 4, tooltipX + tooltipTextWidth + 3, tooltipY - 3, backgroundColor, backgroundColor);
        drawGradientRectDirect(tooltipX - 3, tooltipY + tooltipHeight + 3, tooltipX + tooltipTextWidth + 3, tooltipY + tooltipHeight + 4, backgroundColor, backgroundColor);
        drawGradientRectDirect(tooltipX - 3, tooltipY - 3, tooltipX + tooltipTextWidth + 3, tooltipY + tooltipHeight + 3, backgroundColor, backgroundColor);
        drawGradientRectDirect(tooltipX - 4, tooltipY - 3, tooltipX - 3, tooltipY + tooltipHeight + 3, backgroundColor, backgroundColor);
        drawGradientRectDirect(tooltipX + tooltipTextWidth + 3, tooltipY - 3, tooltipX + tooltipTextWidth + 4, tooltipY + tooltipHeight + 3, backgroundColor, backgroundColor);
        final int borderColorStart = 1347420415;
        final int borderColorEnd = (borderColorStart & 0xFEFEFE) >> 1 | (borderColorStart & 0xFF000000);
        drawGradientRectDirect(tooltipX - 3, tooltipY - 3 + 1, tooltipX - 3 + 1, tooltipY + tooltipHeight + 3 - 1, borderColorStart, borderColorEnd);
        drawGradientRectDirect(tooltipX + tooltipTextWidth + 2, tooltipY - 3 + 1, tooltipX + tooltipTextWidth + 3, tooltipY + tooltipHeight + 3 - 1, borderColorStart, borderColorEnd);
        drawGradientRectDirect(tooltipX - 3, tooltipY - 3, tooltipX + tooltipTextWidth + 3, tooltipY - 3 + 1, borderColorStart, borderColorStart);
        drawGradientRectDirect(tooltipX - 3, tooltipY + tooltipHeight + 2, tooltipX + tooltipTextWidth + 3, tooltipY + tooltipHeight + 3, borderColorEnd, borderColorEnd);
        MinecraftForge.EVENT_BUS.post((Event)new RenderTooltipEvent.PostBackground(stack, (List)lines, tooltipX, tooltipY, font, tooltipTextWidth, tooltipHeight));
        final int tooltipTop = tooltipY;
        for (int lineNumber = 0; lineNumber < lines.size(); ++lineNumber) {
            final String line2 = lines.get(lineNumber);
            font.func_175063_a(line2, (float)tooltipX, (float)tooltipY, -1);
            if (lineNumber + 1 == titleLinesCount) {
                tooltipY += 2;
            }
            tooltipY += 10;
        }
        MinecraftForge.EVENT_BUS.post((Event)new RenderTooltipEvent.PostText(stack, (List)lines, tooltipX, tooltipTop, font, tooltipTextWidth, tooltipHeight));
        GlStateManager.func_179145_e();
        GlStateManager.func_179126_j();
        RenderHelper.func_74519_b();
        GlStateManager.func_179091_B();
    }
    
    static {
        gui = new GuiHook();
        GuiDraw.fontRenderer = Minecraft.func_71410_x().field_71466_p;
        GuiDraw.renderEngine = Minecraft.func_71410_x().field_71446_o;
    }
    
    public static class GuiHook extends Gui
    {
        public void setZLevel(final float f) {
            this.field_73735_i = f;
        }
        
        public float getZLevel() {
            return this.field_73735_i;
        }
        
        public void incZLevel(final float f) {
            this.field_73735_i += f;
        }
        
        public void func_73733_a(final int par1, final int par2, final int par3, final int par4, final int par5, final int par6) {
            super.func_73733_a(par1, par2, par3, par4, par5, par6);
        }
    }
}
