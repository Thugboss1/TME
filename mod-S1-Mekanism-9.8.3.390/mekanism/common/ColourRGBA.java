// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common;

public class ColourRGBA
{
    public byte valR;
    public byte valG;
    public byte valB;
    public byte valA;
    
    public ColourRGBA(final double r, final double g, final double b, final double a) {
        this((int)(r * 255.0), (int)(g * 255.0), (int)(b * 255.0), (int)(a * 255.0));
    }
    
    public ColourRGBA(final int r, final int g, final int b, final int a) {
        this.valR = (byte)r;
        this.valG = (byte)g;
        this.valB = (byte)b;
        this.valA = (byte)a;
    }
    
    public int rgba() {
        return (this.valR & 0xFF) << 24 | (this.valG & 0xFF) << 16 | (this.valB & 0xFF) << 8 | (this.valA & 0xFF);
    }
    
    public int argb() {
        return (this.valA & 0xFF) << 24 | (this.valR & 0xFF) << 16 | (this.valG & 0xFF) << 8 | (this.valB & 0xFF);
    }
    
    public void setRGBFromInt(final int color) {
        this.valR = (byte)(color >> 16 & 0xFF);
        this.valG = (byte)(color >> 8 & 0xFF);
        this.valB = (byte)(color & 0xFF);
    }
}
