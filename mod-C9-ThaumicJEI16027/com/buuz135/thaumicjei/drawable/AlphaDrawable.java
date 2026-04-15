// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.thaumicjei.drawable;

import net.minecraft.client.gui.Gui;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import mezz.jei.api.gui.IDrawableStatic;

public class AlphaDrawable implements IDrawableStatic
{
    private final ResourceLocation resourceLocation;
    private final int u;
    private final int v;
    private final int width;
    private final int height;
    private final int paddingTop;
    private final int paddingBottom;
    private final int paddingLeft;
    private final int paddingRight;
    
    public AlphaDrawable(final ResourceLocation resourceLocation, final int u, final int v, final int width, final int height) {
        this(resourceLocation, u, v, width, height, 0, 0, 0, 0);
    }
    
    public AlphaDrawable(final ResourceLocation resourceLocation, final int u, final int v, final int width, final int height, final int paddingTop, final int paddingBottom, final int paddingLeft, final int paddingRight) {
        this.resourceLocation = resourceLocation;
        this.u = u;
        this.v = v;
        this.width = width;
        this.height = height;
        this.paddingTop = paddingTop;
        this.paddingBottom = paddingBottom;
        this.paddingLeft = paddingLeft;
        this.paddingRight = paddingRight;
    }
    
    public int getWidth() {
        return this.width + this.paddingLeft + this.paddingRight;
    }
    
    public int getHeight() {
        return this.height + this.paddingTop + this.paddingBottom;
    }
    
    public void draw(final Minecraft minecraft) {
        this.draw(minecraft, 0, 0);
    }
    
    public void draw(final Minecraft minecraft, final int xOffset, final int yOffset) {
        this.draw(minecraft, xOffset, yOffset, 0, 0, 0, 0);
    }
    
    public void draw(final Minecraft minecraft, final int xOffset, final int yOffset, final int maskTop, final int maskBottom, final int maskLeft, final int maskRight) {
        minecraft.func_110434_K().func_110577_a(this.resourceLocation);
        GL11.glEnable(3042);
        final int x = xOffset + this.paddingLeft + maskLeft;
        final int y = yOffset + this.paddingTop + maskTop;
        final int u = this.u + maskLeft;
        final int v = this.v + maskTop;
        final int width = this.width - maskRight - maskLeft;
        final int height = this.height - maskBottom - maskTop;
        Gui.func_146110_a(x, y, (float)u, (float)v, width, height, 512.0f, 512.0f);
        GL11.glDisable(3042);
    }
}
