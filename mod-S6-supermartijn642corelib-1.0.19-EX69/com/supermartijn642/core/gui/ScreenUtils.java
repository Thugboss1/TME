// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.core.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import com.supermartijn642.core.ClientUtils;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.util.ResourceLocation;

public class ScreenUtils
{
    private static final ResourceLocation BUTTON_BACKGROUND;
    private static final ResourceLocation SCREEN_BACKGROUND;
    public static final int DEFAULT_TEXT_COLOR = 4210752;
    public static final int ACTIVE_TEXT_COLOR = 14737632;
    public static final int INACTIVE_TEXT_COLOR = 7368816;
    
    public static void drawString(final FontRenderer fontRenderer, final ITextComponent text, final float x, final float y, final int color) {
        fontRenderer.func_78276_b(text.func_150254_d(), (int)x, (int)y, color);
    }
    
    public static void drawString(final FontRenderer fontRenderer, final ITextComponent text, final float x, final float y) {
        fontRenderer.func_78276_b(text.func_150254_d(), (int)x, (int)y, 4210752);
    }
    
    public static void drawString(final ITextComponent text, final float x, final float y, final int color) {
        drawString(ClientUtils.getFontRenderer(), text, x, y, color);
    }
    
    public static void drawString(final ITextComponent text, final float x, final float y) {
        drawString(ClientUtils.getFontRenderer(), text, x, y);
    }
    
    public static void drawStringWithShadow(final FontRenderer fontRenderer, final ITextComponent text, final float x, final float y, final int color) {
        fontRenderer.func_175063_a(text.func_150254_d(), x, y, color);
    }
    
    public static void drawStringWithShadow(final FontRenderer fontRenderer, final ITextComponent text, final float x, final float y) {
        fontRenderer.func_175063_a(text.func_150254_d(), x, y, 4210752);
    }
    
    public static void drawStringWithShadow(final ITextComponent text, final float x, final float y, final int color) {
        drawStringWithShadow(ClientUtils.getFontRenderer(), text, x, y, color);
    }
    
    public static void drawStringWithShadow(final ITextComponent text, final float x, final float y) {
        drawStringWithShadow(ClientUtils.getFontRenderer(), text, x, y);
    }
    
    public static void drawCenteredString(final FontRenderer fontRenderer, final ITextComponent text, final float x, final float y, final int color) {
        final String s = text.func_150254_d();
        fontRenderer.func_78276_b(s, (int)(x - fontRenderer.func_78256_a(s) / 2.0f), (int)y, color);
    }
    
    public static void drawCenteredString(final FontRenderer fontRenderer, final ITextComponent text, final float x, final float y) {
        final String s = text.func_150254_d();
        fontRenderer.func_78276_b(s, (int)(x - fontRenderer.func_78256_a(s) / 2.0f), (int)y, 4210752);
    }
    
    public static void drawCenteredString(final ITextComponent text, final float x, final float y, final int color) {
        drawCenteredString(ClientUtils.getFontRenderer(), text, x, y, color);
    }
    
    public static void drawCenteredString(final ITextComponent text, final float x, final float y) {
        drawCenteredString(ClientUtils.getFontRenderer(), text, x, y);
    }
    
    public static void drawCenteredStringWithShadow(final FontRenderer fontRenderer, final ITextComponent text, final float x, final float y, final int color) {
        final String s = text.func_150254_d();
        fontRenderer.func_175063_a(s, x - fontRenderer.func_78256_a(s) / 2.0f, y, color);
    }
    
    public static void drawCenteredStringWithShadow(final FontRenderer fontRenderer, final ITextComponent text, final float x, final float y) {
        final String s = text.func_150254_d();
        fontRenderer.func_175063_a(s, x - fontRenderer.func_78256_a(s) / 2.0f, y, 4210752);
    }
    
    public static void drawCenteredStringWithShadow(final ITextComponent text, final float x, final float y, final int color) {
        drawCenteredStringWithShadow(ClientUtils.getFontRenderer(), text, x, y, color);
    }
    
    public static void drawCenteredStringWithShadow(final ITextComponent text, final float x, final float y) {
        drawCenteredStringWithShadow(ClientUtils.getFontRenderer(), text, x, y);
    }
    
    public static void drawString(final FontRenderer fontRenderer, final String text, final float x, final float y, final int color) {
        fontRenderer.func_78276_b(text, (int)x, (int)y, color);
    }
    
    public static void drawString(final FontRenderer fontRenderer, final String text, final float x, final float y) {
        fontRenderer.func_78276_b(text, (int)x, (int)y, 4210752);
    }
    
    public static void drawString(final String text, final float x, final float y, final int color) {
        drawString(ClientUtils.getFontRenderer(), text, x, y, color);
    }
    
    public static void drawString(final String text, final float x, final float y) {
        drawString(ClientUtils.getFontRenderer(), text, x, y);
    }
    
    public static void drawStringWithShadow(final FontRenderer fontRenderer, final String text, final float x, final float y, final int color) {
        fontRenderer.func_175063_a(text, x - fontRenderer.func_78256_a(text) / 2.0f, y, color);
    }
    
    public static void drawStringWithShadow(final FontRenderer fontRenderer, final String text, final float x, final float y) {
        fontRenderer.func_175063_a(text, x - fontRenderer.func_78256_a(text) / 2.0f, y, 4210752);
    }
    
    public static void drawStringWithShadow(final String text, final float x, final float y, final int color) {
        drawStringWithShadow(ClientUtils.getFontRenderer(), text, x, y, color);
    }
    
    public static void drawStringWithShadow(final String text, final float x, final float y) {
        drawStringWithShadow(ClientUtils.getFontRenderer(), text, x, y);
    }
    
    public static void drawCenteredString(final FontRenderer fontRenderer, final String text, final float x, final float y, final int color) {
        fontRenderer.func_78276_b(text, (int)(x - fontRenderer.func_78256_a(text) / 2.0f), (int)y, color);
    }
    
    public static void drawCenteredString(final FontRenderer fontRenderer, final String text, final float x, final float y) {
        fontRenderer.func_78276_b(text, (int)(x - fontRenderer.func_78256_a(text) / 2.0f), (int)y, 4210752);
    }
    
    public static void drawCenteredString(final String text, final float x, final float y, final int color) {
        drawCenteredString(ClientUtils.getFontRenderer(), text, x, y, color);
    }
    
    public static void drawCenteredString(final String text, final float x, final float y) {
        drawCenteredString(ClientUtils.getFontRenderer(), text, x, y);
    }
    
    public static void drawCenteredStringWithShadow(final FontRenderer fontRenderer, final String text, final float x, final float y, final int color) {
        fontRenderer.func_175063_a(text, x - fontRenderer.func_78256_a(text) / 2.0f, y, color);
    }
    
    public static void drawCenteredStringWithShadow(final FontRenderer fontRenderer, final String text, final float x, final float y) {
        fontRenderer.func_175063_a(text, x - fontRenderer.func_78256_a(text) / 2.0f, y, 4210752);
    }
    
    public static void drawCenteredStringWithShadow(final String text, final float x, final float y, final int color) {
        drawCenteredStringWithShadow(ClientUtils.getFontRenderer(), text, x, y, color);
    }
    
    public static void drawCenteredStringWithShadow(final String text, final float x, final float y) {
        drawCenteredStringWithShadow(ClientUtils.getFontRenderer(), text, x, y);
    }
    
    public static void drawScreenBackground(final float x, final float y, final float width, final float height) {
        bindTexture(ScreenUtils.SCREEN_BACKGROUND);
        drawTexture(x, y, 4.0f, 4.0f, 0.0f, 0.0f, 0.44444445f, 0.44444445f);
        drawTexture(x + width - 4.0f, y, 4.0f, 4.0f, 0.5555556f, 0.0f, 0.44444445f, 0.44444445f);
        drawTexture(x + width - 4.0f, y + height - 4.0f, 4.0f, 4.0f, 0.5555556f, 0.5555556f, 0.44444445f, 0.44444445f);
        drawTexture(x, y + height - 4.0f, 4.0f, 4.0f, 0.0f, 0.5555556f, 0.44444445f, 0.44444445f);
        drawTexture(x + 4.0f, y, width - 8.0f, 4.0f, 0.44444445f, 0.0f, 0.11111111f, 0.44444445f);
        drawTexture(x + 4.0f, y + height - 4.0f, width - 8.0f, 4.0f, 0.44444445f, 0.5555556f, 0.11111111f, 0.44444445f);
        drawTexture(x, y + 4.0f, 4.0f, height - 8.0f, 0.0f, 0.44444445f, 0.44444445f, 0.11111111f);
        drawTexture(x + width - 4.0f, y + 4.0f, 4.0f, height - 8.0f, 0.5555556f, 0.44444445f, 0.44444445f, 0.11111111f);
        drawTexture(x + 4.0f, y + 4.0f, width - 8.0f, height - 8.0f, 0.44444445f, 0.44444445f, 0.11111111f, 0.11111111f);
    }
    
    public static void drawButtonBackground(final float x, final float y, final float width, final float height, final float yOffset) {
        bindTexture(ScreenUtils.BUTTON_BACKGROUND);
        drawTexture(x, y, 2.0f, 2.0f, 0.0f, yOffset, 0.4f, 0.13333334f);
        drawTexture(x + width - 2.0f, y, 2.0f, 2.0f, 0.6f, yOffset, 0.4f, 0.13333334f);
        drawTexture(x + width - 2.0f, y + height - 2.0f, 2.0f, 2.0f, 0.6f, yOffset + 0.2f, 0.4f, 0.13333334f);
        drawTexture(x, y + height - 2.0f, 2.0f, 2.0f, 0.0f, yOffset + 0.2f, 0.4f, 0.13333334f);
        drawTexture(x + 2.0f, y, width - 4.0f, 2.0f, 0.4f, yOffset, 0.2f, 0.13333334f);
        drawTexture(x + 2.0f, y + height - 2.0f, width - 4.0f, 2.0f, 0.4f, yOffset + 0.2f, 0.2f, 0.13333334f);
        drawTexture(x, y + 2.0f, 2.0f, height - 4.0f, 0.0f, yOffset + 0.13333334f, 0.4f, 0.06666667f);
        drawTexture(x + width - 2.0f, y + 2.0f, 2.0f, height - 4.0f, 0.6f, yOffset + 0.13333334f, 0.4f, 0.06666667f);
        drawTexture(x + 2.0f, y + 2.0f, width - 4.0f, height - 4.0f, 0.4f, yOffset + 0.13333334f, 0.2f, 0.06666667f);
    }
    
    public static void drawTexture(final float x, final float y, final float width, final float height) {
        drawTexture(x, y, width, height, 0.0f, 0.0f, 1.0f, 1.0f);
    }
    
    public static void drawTexture(final float x, final float y, final float width, final float height, final float tx, final float ty, final float twidth, final float theight) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b((double)x, (double)(y + height), 0.0).func_187315_a((double)tx, (double)(ty + theight)).func_181675_d();
        buffer.func_181662_b((double)(x + width), (double)(y + height), 0.0).func_187315_a((double)(tx + twidth), (double)(ty + theight)).func_181675_d();
        buffer.func_181662_b((double)(x + width), (double)y, 0.0).func_187315_a((double)(tx + twidth), (double)ty).func_181675_d();
        buffer.func_181662_b((double)x, (double)y, 0.0).func_187315_a((double)tx, (double)ty).func_181675_d();
        tessellator.func_78381_a();
    }
    
    public static void fillRect(final float x, final float y, final float width, final float height, final int color) {
        final float alpha = (color >> 24 & 0xFF) / 255.0f;
        final float red = (color >> 16 & 0xFF) / 255.0f;
        final float green = (color >> 8 & 0xFF) / 255.0f;
        final float blue = (color & 0xFF) / 255.0f;
        fillRect(x, y, width, height, red, green, blue, alpha);
    }
    
    public static void fillRect(final float x, final float y, final float width, final float height, final float red, final float green, final float blue, final float alpha) {
        GlStateManager.func_179147_l();
        GlStateManager.func_179090_x();
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        buffer.func_181662_b((double)x, (double)(y + height), 0.0).func_181666_a(red, green, blue, alpha).func_181675_d();
        buffer.func_181662_b((double)(x + width), (double)(y + height), 0.0).func_181666_a(red, green, blue, alpha).func_181675_d();
        buffer.func_181662_b((double)(x + width), (double)y, 0.0).func_181666_a(red, green, blue, alpha).func_181675_d();
        buffer.func_181662_b((double)x, (double)y, 0.0).func_181666_a(red, green, blue, alpha).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179098_w();
        GlStateManager.func_179084_k();
    }
    
    public static void bindTexture(final ResourceLocation location) {
        Minecraft.func_71410_x().func_110434_K().func_110577_a(location);
    }
    
    static {
        BUTTON_BACKGROUND = new ResourceLocation("supermartijn642corelib", "textures/gui/buttons.png");
        SCREEN_BACKGROUND = new ResourceLocation("supermartijn642corelib", "textures/gui/background.png");
    }
}
