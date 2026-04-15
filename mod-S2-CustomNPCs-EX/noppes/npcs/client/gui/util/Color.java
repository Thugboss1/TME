// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.util;

import net.minecraft.client.renderer.GlStateManager;

public class Color
{
    public static final Color WHITE;
    public static final Color GRAY;
    public static final Color LIGHT_GRAY;
    public static final Color DARK_GRAY;
    public static final Color BLACK;
    public static final Color RED;
    public static final Color PINK;
    public static final Color ORANGE;
    public static final Color YELLOW;
    public static final Color GREEN;
    public static final Color MAGENTA;
    public static final Color CYAN;
    public static final Color BLUE;
    private final float r;
    private final float g;
    private final float b;
    private final float a;
    private final int argb;
    
    public Color() {
        this(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    public Color(final Color color) {
        this(color.r, color.g, color.b, color.a);
    }
    
    public Color(final int rgba) {
        this(rgba >> 16 & 0xFF, rgba >> 8 & 0xFF, rgba & 0xFF, rgba >> 24 & 0xFF);
    }
    
    public Color(final int red, final int green, final int blue) {
        this(red / 255.0f, green / 255.0f, blue / 255.0f, 1.0f);
    }
    
    public Color(final int red, final int green, final int blue, final int alpha) {
        this(red / 255.0f, green / 255.0f, blue / 255.0f, alpha / 255.0f);
    }
    
    public Color(final float r, final float g, final float b) {
        this(r, g, b, 1.0f);
    }
    
    public Color(final float r, final float g, final float b, final float a) {
        this.r = r;
        this.g = g;
        this.b = b;
        this.a = a;
        this.argb = getARGB(this);
    }
    
    public float getRed() {
        return this.r;
    }
    
    public float getGreen() {
        return this.g;
    }
    
    public float getBlue() {
        return this.b;
    }
    
    public float getAlpha() {
        return this.a;
    }
    
    public int getARGB() {
        return this.argb;
    }
    
    public void bind() {
        GlStateManager.func_179131_c(this.r, this.g, this.b, this.a);
    }
    
    public Color clone() {
        return new Color(this.r, this.g, this.b, this.a);
    }
    
    @Override
    public String toString() {
        return "Color[r=" + this.r + ", g=" + this.g + ", b=" + this.b + ", a=" + this.a + "]";
    }
    
    public static int getARGB(final Color color) {
        return getARGB(color.r, color.g, color.b, color.a);
    }
    
    public static int getARGB(final float red, final float green, final float blue, final float alpha) {
        return getARGB((int)(red * 255.0f), (int)(green * 255.0f), (int)(blue * 255.0f), (int)(alpha * 255.0f));
    }
    
    public static int getARGB(final int red, final int green, final int blue, final int alpha) {
        return ((0xFF & alpha) << 24) + ((0xFF & red) << 16) + ((0xFF & green) << 8) + ((0xFF & blue) << 0);
    }
    
    public static Color getColor(final int argb) {
        return getColor(argb >> 16 & 0xFF, argb >> 8 & 0xFF, argb & 0xFF, argb >> 24 & 0xFF);
    }
    
    public static Color getColor(final int red, final int green, final int blue, final int alpha) {
        return new Color(red / 255.0f, green / 255.0f, blue / 255.0f, alpha / 255.0f);
    }
    
    public static Color mix(final Color color0, final Color color1) {
        return new Color(color0.r * color1.r, color0.g * color1.g, color0.b * color1.b, color0.a * color1.a);
    }
    
    public static Color conversion(final Color from, final Color to, final float percentage) {
        return new Color(from.r + (to.r - from.r) * percentage, from.g + (to.g - from.g) * percentage, from.b + (to.b - from.b) * percentage, from.a + (to.a - from.a) * percentage);
    }
    
    static {
        WHITE = new Color(255, 255, 255);
        GRAY = new Color(128, 128, 128);
        LIGHT_GRAY = new Color(192, 192, 192);
        DARK_GRAY = new Color(64, 64, 64);
        BLACK = new Color(0, 0, 0);
        RED = new Color(255, 0, 0);
        PINK = new Color(255, 175, 175);
        ORANGE = new Color(255, 200, 0);
        YELLOW = new Color(255, 255, 0);
        GREEN = new Color(0, 255, 0);
        MAGENTA = new Color(255, 0, 255);
        CYAN = new Color(0, 255, 255);
        BLUE = new Color(0, 0, 255);
    }
}
