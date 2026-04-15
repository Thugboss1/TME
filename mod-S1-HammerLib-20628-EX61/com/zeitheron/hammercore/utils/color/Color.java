// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.color;

import com.zeitheron.hammercore.utils.math.MathHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.GlStateManager;
import com.zeitheron.hammercore.utils.ICopyable;

public abstract class Color implements ICopyable<Color>
{
    public byte r;
    public byte g;
    public byte b;
    public byte a;
    
    public Color(final int r, final int g, final int b, final int a) {
        this.r = (byte)r;
        this.g = (byte)g;
        this.b = (byte)b;
        this.a = (byte)a;
    }
    
    public Color(final Color color) {
        this.r = color.r;
        this.g = color.g;
        this.b = color.b;
        this.a = color.a;
    }
    
    @SideOnly(Side.CLIENT)
    public void glColor() {
        GlStateManager.func_179131_c((this.r & 0xFF) / 255.0f, (this.g & 0xFF) / 255.0f, (this.b & 0xFF) / 255.0f, (this.a & 0xFF) / 255.0f);
    }
    
    @SideOnly(Side.CLIENT)
    public void glColor(final int a) {
        GlStateManager.func_179131_c((this.r & 0xFF) / 255.0f, (this.g & 0xFF) / 255.0f, (this.b & 0xFF) / 255.0f, a / 255.0f);
    }
    
    public abstract int pack();
    
    public abstract float[] packArray();
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "[0x" + Integer.toHexString(this.pack()).toUpperCase() + "]";
    }
    
    public Color add(final Color color2) {
        this.a += color2.a;
        this.r += color2.r;
        this.g += color2.g;
        this.b += color2.b;
        return this;
    }
    
    public Color sub(final Color color2) {
        final int ia = (this.a & 0xFF) - (color2.a & 0xFF);
        final int ir = (this.r & 0xFF) - (color2.r & 0xFF);
        final int ig = (this.g & 0xFF) - (color2.g & 0xFF);
        final int ib = (this.b & 0xFF) - (color2.b & 0xFF);
        this.a = (byte)((ia < 0) ? 0 : ia);
        this.r = (byte)((ir < 0) ? 0 : ir);
        this.g = (byte)((ig < 0) ? 0 : ig);
        this.b = (byte)((ib < 0) ? 0 : ib);
        return this;
    }
    
    public Color invert() {
        this.a = (byte)(255 - (this.a & 0xFF));
        this.r = (byte)(255 - (this.r & 0xFF));
        this.g = (byte)(255 - (this.g & 0xFF));
        this.b = (byte)(255 - (this.b & 0xFF));
        return this;
    }
    
    public Color multiply(final Color color2) {
        this.a = (byte)((this.a & 0xFF) * ((color2.a & 0xFF) / 255.0));
        this.r = (byte)((this.r & 0xFF) * ((color2.r & 0xFF) / 255.0));
        this.g = (byte)((this.g & 0xFF) * ((color2.g & 0xFF) / 255.0));
        this.b = (byte)((this.b & 0xFF) * ((color2.b & 0xFF) / 255.0));
        return this;
    }
    
    public Color scale(final double d) {
        this.a = (byte)((this.a & 0xFF) * d);
        this.r = (byte)((this.r & 0xFF) * d);
        this.g = (byte)((this.g & 0xFF) * d);
        this.b = (byte)((this.b & 0xFF) * d);
        return this;
    }
    
    public Color interpolate(final Color color2, final double d) {
        return this.add(color2.copy().sub(this).scale(d));
    }
    
    public static int interpolateARGB(final int ca, final int cb, final double d) {
        final int a1 = ca >> 24 & 0xFF;
        final int a2 = cb >> 24 & 0xFF;
        final int r1 = ca >> 16 & 0xFF;
        final int r2 = cb >> 16 & 0xFF;
        final int g1 = ca >> 8 & 0xFF;
        final int g2 = cb >> 8 & 0xFF;
        final int b1 = ca >> 0 & 0xFF;
        final int b2 = cb >> 0 & 0xFF;
        final int inta = (int)((a1 - a2) * d) + a1;
        final int intr = (int)((r1 - r2) * d) + r1;
        final int intg = (int)((g1 - g2) * d) + g1;
        final int intb = (int)((b1 - b2) * d) + b1;
        return packARGB(intr, intg, intb, inta);
    }
    
    public static int interpolateRGBA(final int ca, final int cb, final double d) {
        final int r1 = ca >> 24 & 0xFF;
        final int r2 = cb >> 24 & 0xFF;
        final int g1 = ca >> 16 & 0xFF;
        final int g2 = cb >> 16 & 0xFF;
        final int b1 = ca >> 8 & 0xFF;
        final int b2 = cb >> 8 & 0xFF;
        final int a1 = ca >> 0 & 0xFF;
        final int a2 = cb >> 0 & 0xFF;
        final int inta = (int)((a1 - a2) * d) + a1;
        final int intr = (int)((r1 - r2) * d) + r1;
        final int intg = (int)((g1 - g2) * d) + g1;
        final int intb = (int)((b1 - b2) * d) + b1;
        return packARGB(intr, intg, intb, inta);
    }
    
    public Color multiplyC(final double d) {
        this.r = (byte)MathHelper.clip((this.r & 0xFF) * d, 0.0, 255.0);
        this.g = (byte)MathHelper.clip((this.g & 0xFF) * d, 0.0, 255.0);
        this.b = (byte)MathHelper.clip((this.b & 0xFF) * d, 0.0, 255.0);
        return this;
    }
    
    @Override
    public abstract Color copy();
    
    public int rgb() {
        return (this.r & 0xFF) << 16 | (this.g & 0xFF) << 8 | (this.b & 0xFF);
    }
    
    public int argb() {
        return (this.a & 0xFF) << 24 | (this.r & 0xFF) << 16 | (this.g & 0xFF) << 8 | (this.b & 0xFF);
    }
    
    public int rgba() {
        return (this.r & 0xFF) << 24 | (this.g & 0xFF) << 16 | (this.b & 0xFF) << 8 | (this.a & 0xFF);
    }
    
    public abstract Color set(final int p0);
    
    public Color set(final Color color) {
        this.r = color.r;
        this.g = color.g;
        this.b = color.b;
        this.a = color.a;
        return this;
    }
    
    public Color set(final double r, final double g, final double b, final double a) {
        return this.set((int)(255.0 * r), (int)(255.0 * g), (int)(255.0 * b), (int)(255.0 * a));
    }
    
    public Color set(final int r, final int g, final int b, final int a) {
        this.r = (byte)r;
        this.g = (byte)g;
        this.b = (byte)b;
        this.a = (byte)a;
        return this;
    }
    
    public static int packRGBA(final byte r, final byte g, final byte b, final byte a) {
        return (r & 0xFF) << 24 | (g & 0xFF) << 16 | (b & 0xFF) << 8 | (a & 0xFF);
    }
    
    public static int packARGB(final byte r, final byte g, final byte b, final byte a) {
        return (a & 0xFF) << 24 | (r & 0xFF) << 16 | (g & 0xFF) << 8 | (b & 0xFF);
    }
    
    public static int packRGBA(final int r, final int g, final int b, final int a) {
        return r << 24 | g << 16 | b << 8 | a;
    }
    
    public static int packARGB(final int r, final int g, final int b, final int a) {
        return a << 24 | r << 16 | g << 8 | b;
    }
    
    public static int packRGBA(final double r, final double g, final double b, final double a) {
        return (int)(r * 255.0) << 24 | (int)(g * 255.0) << 16 | (int)(b * 255.0) << 8 | (int)(a * 255.0);
    }
    
    public static int packARGB(final double r, final double g, final double b, final double a) {
        return (int)(a * 255.0) << 24 | (int)(r * 255.0) << 16 | (int)(g * 255.0) << 8 | (int)(b * 255.0);
    }
    
    public static int packRGBA(final float[] data) {
        return packRGBA(data[0], data[1], data[2], data[3]);
    }
    
    public static int packARGB(final float[] data) {
        return packARGB(data[0], data[1], data[2], data[3]);
    }
    
    public static void glColourRGBA(final int color) {
        final float r = (color >> 24 & 0xFF) / 255.0f;
        final float g = (color >> 16 & 0xFF) / 255.0f;
        final float b = (color >> 8 & 0xFF) / 255.0f;
        final float a = (color & 0xFF) / 255.0f;
        GlStateManager.func_179131_c(r, g, b, a);
    }
    
    public static void glColourRGB(final int color) {
        final float r = (color >> 16 & 0xFF) / 255.0f;
        final float g = (color >> 8 & 0xFF) / 255.0f;
        final float b = (color >> 0 & 0xFF) / 255.0f;
        GlStateManager.func_179131_c(r, g, b, 1.0f);
    }
    
    public static void glColourARGB(final int color) {
        final float r = (color >> 16 & 0xFF) / 255.0f;
        final float g = (color >> 8 & 0xFF) / 255.0f;
        final float b = (color & 0xFF) / 255.0f;
        final float a = (color >> 24 & 0xFF) / 255.0f;
        GlStateManager.func_179131_c(r, g, b, a);
    }
    
    public boolean equals(final Color color) {
        return color != null && this.rgba() == color.rgba();
    }
}
