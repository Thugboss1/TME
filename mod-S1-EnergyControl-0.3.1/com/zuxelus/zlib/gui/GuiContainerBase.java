// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.zlib.gui;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.inventory.Container;
import net.minecraft.util.ResourceLocation;
import java.text.DecimalFormat;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.inventory.GuiContainer;

@SideOnly(Side.CLIENT)
public class GuiContainerBase extends GuiContainer
{
    private static final int[] oX;
    private static final int[] oY;
    private static final int MASKR = 16711680;
    private static final int MASKG = 65280;
    private static final int MASKB = 255;
    protected static final int GREEN = 5635925;
    protected static final int RED = 16733525;
    protected static final int GREENGLOW;
    protected static final int REDGLOW;
    protected DecimalFormat fraction;
    private final ResourceLocation texture;
    protected String name;
    
    public GuiContainerBase(final Container container, final String name, final ResourceLocation texture) {
        super(container);
        this.fraction = new DecimalFormat("##0.00");
        this.name = I18n.func_135052_a(name, new Object[0]);
        this.texture = texture;
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(this.texture);
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
    }
    
    public void drawCenteredText(final String text, final int x, final int y) {
        this.drawCenteredText(text, x, y, 4210752);
    }
    
    public void drawRightAlignedText(final String text, final int x, final int y) {
        this.drawRightAlignedText(text, x, y, 4210752);
    }
    
    public void drawLeftAlignedText(final String text, final int x, final int y) {
        this.drawLeftAlignedText(text, x, y, 4210752);
    }
    
    public void drawCenteredText(final String text, final int x, final int y, final int color) {
        this.field_146289_q.func_78276_b(text, (x - this.field_146289_q.func_78256_a(text)) / 2, y, color);
    }
    
    public void drawRightAlignedText(final String text, final int x, final int y, final int color) {
        this.field_146289_q.func_78276_b(text, x - this.field_146289_q.func_78256_a(text), y, color);
    }
    
    public void drawLeftAlignedText(final String text, final int x, final int y, final int color) {
        this.field_146289_q.func_78276_b(text, x, y, color);
    }
    
    public void drawRightAlignedGlowingText(final String text, final int x, final int y, final int color, final int glowColor) {
        this.drawGlowingText(text, x - this.field_146289_q.func_78256_a(text), y, color, glowColor);
    }
    
    public void drawGlowingText(final String text, final int x, final int y, final int color, final int glowColor) {
        for (int i = 0; i < 4; ++i) {
            this.field_146289_q.func_78276_b(text, x + GuiContainerBase.oX[i], y + GuiContainerBase.oY[i], glowColor);
        }
        this.field_146289_q.func_78276_b(text, x, y, color);
    }
    
    public void drawCenteredGlowingText(final String text, final int x, final int y, final int color, final int glowColor) {
        this.drawGlowingText(text, x - this.field_146289_q.func_78256_a(text) / 2, y, color, glowColor);
    }
    
    public static int multiplyColorComponents(final int color, final float brightnessFactor) {
        return ((int)(brightnessFactor * (color & 0xFF0000)) & 0xFF0000) | ((int)(brightnessFactor * (color & 0xFF00)) & 0xFF00) | ((int)(brightnessFactor * (color & 0xFF)) & 0xFF);
    }
    
    static {
        oX = new int[] { 0, -1, 0, 1 };
        oY = new int[] { -1, 0, 1, 0 };
        GREENGLOW = multiplyColorComponents(5635925, 0.16f);
        REDGLOW = multiplyColorComponents(16733525, 0.16f);
    }
}
