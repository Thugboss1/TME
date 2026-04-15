// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui;

import net.minecraft.util.text.TextFormatting;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.text.event.ClickEvent;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.TextureManager;
import com.feed_the_beast.ftblib.lib.ClientATHelper;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import net.minecraft.init.SoundEvents;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.Minecraft;
import net.minecraft.util.SoundEvent;
import net.minecraft.client.renderer.GlStateManager;
import java.util.Stack;

public class GuiHelper
{
    private static final Stack<Scissor> SCISSOR;
    public static final GuiBase BLANK_GUI;
    
    public static void setupDrawing() {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179140_f();
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
    }
    
    public static void playSound(final SoundEvent event, final float pitch) {
        Minecraft.func_71410_x().func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(event, pitch));
    }
    
    public static void playClickSound() {
        playSound(SoundEvents.field_187909_gi, 1.0f);
    }
    
    public static void drawTexturedRect(final int x, final int y, final int w, final int h, final Color4I col, final double u0, final double v0, final double u1, final double v1) {
        if (u0 == u1 || v0 == v1) {
            final Tessellator tessellator = Tessellator.func_178181_a();
            final BufferBuilder buffer = tessellator.func_178180_c();
            buffer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
            addRectToBuffer(buffer, x, y, w, h, col);
            tessellator.func_78381_a();
        }
        else {
            final Tessellator tessellator = Tessellator.func_178181_a();
            final BufferBuilder buffer = tessellator.func_178180_c();
            buffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
            addRectToBufferWithUV(buffer, x, y, w, h, col, u0, v0, u1, v1);
            tessellator.func_78381_a();
        }
    }
    
    public static void addRectToBuffer(final BufferBuilder buffer, final int x, final int y, final int w, final int h, final Color4I col) {
        final int r = col.redi();
        final int g = col.greeni();
        final int b = col.bluei();
        final int a = col.alphai();
        buffer.func_181662_b((double)x, (double)(y + h), 0.0).func_181669_b(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)(x + w), (double)(y + h), 0.0).func_181669_b(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)(x + w), (double)y, 0.0).func_181669_b(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)x, (double)y, 0.0).func_181669_b(r, g, b, a).func_181675_d();
    }
    
    public static void addRectToBufferWithUV(final BufferBuilder buffer, final int x, final int y, final int w, final int h, final Color4I col, final double u0, final double v0, final double u1, final double v1) {
        final int r = col.redi();
        final int g = col.greeni();
        final int b = col.bluei();
        final int a = col.alphai();
        buffer.func_181662_b((double)x, (double)(y + h), 0.0).func_187315_a(u0, v1).func_181669_b(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)(x + w), (double)(y + h), 0.0).func_187315_a(u1, v1).func_181669_b(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)(x + w), (double)y, 0.0).func_187315_a(u1, v0).func_181669_b(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)x, (double)y, 0.0).func_187315_a(u0, v0).func_181669_b(r, g, b, a).func_181675_d();
    }
    
    public static void drawHollowRect(final int x, final int y, final int w, final int h, final Color4I col, final boolean roundEdges) {
        if (w <= 1 || h <= 1 || col.isEmpty()) {
            col.draw(x, y, w, h);
            return;
        }
        GlStateManager.func_179090_x();
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        addRectToBuffer(buffer, x, y + 1, 1, h - 2, col);
        addRectToBuffer(buffer, x + w - 1, y + 1, 1, h - 2, col);
        if (roundEdges) {
            addRectToBuffer(buffer, x + 1, y, w - 2, 1, col);
            addRectToBuffer(buffer, x + 1, y + h - 1, w - 2, 1, col);
        }
        else {
            addRectToBuffer(buffer, x, y, w, 1, col);
            addRectToBuffer(buffer, x, y + h - 1, w, 1, col);
        }
        tessellator.func_78381_a();
        GlStateManager.func_179098_w();
    }
    
    public static void drawRectWithShade(final int x, final int y, final int w, final int h, Color4I col, final int intensity) {
        GlStateManager.func_179090_x();
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        addRectToBuffer(buffer, x, y, w - 1, 1, col);
        addRectToBuffer(buffer, x, y + 1, 1, h - 1, col);
        col = col.mutable().addBrightness(-intensity);
        addRectToBuffer(buffer, x + w - 1, y, 1, 1, col);
        addRectToBuffer(buffer, x, y + h - 1, 1, 1, col);
        col = col.mutable().addBrightness(-intensity);
        addRectToBuffer(buffer, x + w - 1, y + 1, 1, h - 2, col);
        addRectToBuffer(buffer, x + 1, y + h - 1, w - 1, 1, col);
        tessellator.func_78381_a();
        GlStateManager.func_179098_w();
    }
    
    public static boolean drawItem(final ItemStack stack, final double x, final double y, final double scaleX, final double scaleY, final boolean renderOverlay) {
        if (stack.func_190926_b()) {
            return false;
        }
        boolean result = true;
        final RenderItem renderItem = Minecraft.func_71410_x().func_175599_af();
        renderItem.field_77023_b = 180.0f;
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y, 32.0);
        if (scaleX != 1.0 || scaleY != 1.0) {
            GlStateManager.func_179139_a(scaleX, scaleY, 1.0);
        }
        RenderHelper.func_74520_c();
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, 240.0f, 240.0f);
        GlStateManager.func_179098_w();
        try {
            renderItem.func_180450_b(stack, 0, 0);
            if (renderOverlay) {
                FontRenderer font = stack.func_77973_b().getFontRenderer(stack);
                if (font == null) {
                    font = Minecraft.func_71410_x().field_71466_p;
                }
                renderItem.func_180453_a(font, stack, 0, 0, (String)null);
            }
        }
        catch (final Exception ex) {
            ex.printStackTrace();
            result = false;
        }
        GlStateManager.func_179121_F();
        renderItem.field_77023_b = 0.0f;
        return result;
    }
    
    public static boolean drawItem(final ItemStack stack, final double x, final double y, final boolean renderOverlay) {
        return drawItem(stack, x, y, 1.0, 1.0, renderOverlay);
    }
    
    public static void pushScissor(final ScaledResolution screen, final int x, final int y, final int w, final int h) {
        if (GuiHelper.SCISSOR.isEmpty()) {
            GL11.glEnable(3089);
        }
        final Scissor scissor = GuiHelper.SCISSOR.isEmpty() ? new Scissor(x, y, w, h) : GuiHelper.SCISSOR.lastElement().crop(x, y, w, h);
        GuiHelper.SCISSOR.push(scissor);
        scissor.scissor(screen);
    }
    
    public static void popScissor(final ScaledResolution screen) {
        GuiHelper.SCISSOR.pop();
        if (GuiHelper.SCISSOR.isEmpty()) {
            GL11.glDisable(3089);
        }
        else {
            GuiHelper.SCISSOR.lastElement().scissor(screen);
        }
    }
    
    public static void setFixUnicode(final boolean enabled) {
        final TextureManager textureManager = Minecraft.func_71410_x().func_110434_K();
        final int mode = enabled ? 9729 : 9728;
        for (int i = 0; i < 256; ++i) {
            final ResourceLocation loc = ClientATHelper.getFontUnicodePage(i);
            if (loc != null) {
                textureManager.func_110577_a(loc);
                GL11.glTexParameteri(3553, 10240, mode);
                GL11.glTexParameteri(3553, 10240, mode);
            }
        }
    }
    
    public static String clickEventToString(@Nullable final ClickEvent event) {
        if (event == null) {
            return "";
        }
        switch (event.func_150669_a()) {
            case OPEN_URL:
            case CHANGE_PAGE: {
                return event.func_150668_b();
            }
            case OPEN_FILE: {
                return "file:" + event.func_150668_b();
            }
            case RUN_COMMAND: {
                return "command:" + event.func_150668_b();
            }
            case SUGGEST_COMMAND: {
                return "suggest_command:" + event.func_150668_b();
            }
            default: {
                return "";
            }
        }
    }
    
    public static void addStackTooltip(final ItemStack stack, final List<String> list) {
        addStackTooltip(stack, list, "");
    }
    
    public static void addStackTooltip(final ItemStack stack, final List<String> list, final String prefix) {
        final List<String> tooltip = stack.func_82840_a((EntityPlayer)Minecraft.func_71410_x().field_71439_g, (ITooltipFlag)(Minecraft.func_71410_x().field_71474_y.field_82882_x ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL));
        list.add((prefix.isEmpty() ? stack.func_77953_t().field_77937_e.toString() : prefix) + tooltip.get(0));
        for (int i = 1; i < tooltip.size(); ++i) {
            list.add(TextFormatting.GRAY + tooltip.get(i));
        }
    }
    
    static {
        SCISSOR = new Stack<Scissor>();
        BLANK_GUI = new GuiBase() {
            @Override
            public void addWidgets() {
            }
            
            @Override
            public void alignWidgets() {
            }
        };
    }
    
    private static class Scissor
    {
        private final int x;
        private final int y;
        private final int w;
        private final int h;
        
        private Scissor(final int _x, final int _y, final int _w, final int _h) {
            this.x = _x;
            this.y = _y;
            this.w = Math.max(0, _w);
            this.h = Math.max(0, _h);
        }
        
        public Scissor crop(final int sx, final int sy, final int sw, final int sh) {
            final int x0 = Math.max(this.x, sx);
            final int y0 = Math.max(this.y, sy);
            final int x2 = Math.min(this.x + this.w, sx + sw);
            final int y2 = Math.min(this.y + this.h, sy + sh);
            return new Scissor(x0, y0, x2 - x0, y2 - y0);
        }
        
        public void scissor(final ScaledResolution screen) {
            final int scale = screen.func_78325_e();
            final int sx = this.x * scale;
            final int sy = (int)((screen.func_78324_d() - (this.y + this.h)) * scale);
            final int sw = this.w * scale;
            final int sh = this.h * scale;
            GL11.glScissor(sx, sy, sw, sh);
        }
    }
}
