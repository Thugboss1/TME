// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.color;

public class ColorARGB extends Color
{
    public ColorARGB(final int color) {
        super(color >> 16 & 0xFF, color >> 8 & 0xFF, color & 0xFF, color >> 24 & 0xFF);
    }
    
    public ColorARGB(final int a, final int r, final int g, final int b) {
        super(r, g, b, a);
    }
    
    public ColorARGB(final ColorARGB color) {
        super(color);
    }
    
    @Override
    public ColorARGB copy() {
        return new ColorARGB(this);
    }
    
    @Override
    public Color set(final int color) {
        return this.set(new ColorARGB(color));
    }
    
    @Override
    public int pack() {
        return pack(this);
    }
    
    @Override
    public float[] packArray() {
        return new float[] { (float)((this.a & 0xFF) / 255), (float)((this.r & 0xFF) / 255), (float)((this.g & 0xFF) / 255), (float)((this.b & 0xFF) / 255) };
    }
    
    public static int pack(final Color color) {
        return (color.a & 0xFF) << 24 | (color.r & 0xFF) << 16 | (color.g & 0xFF) << 8 | (color.b & 0xFF);
    }
}
