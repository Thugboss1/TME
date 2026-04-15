// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.colour;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import codechicken.lib.math.MathHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.GlStateManager;
import codechicken.lib.config.ConfigTag;
import codechicken.lib.util.Copyable;

public abstract class Colour implements Copyable<Colour>
{
    public static ConfigTag.IConfigType<Colour> configRGB;
    public byte r;
    public byte g;
    public byte b;
    public byte a;
    
    public Colour(final int r, final int g, final int b, final int a) {
        this.r = (byte)r;
        this.g = (byte)g;
        this.b = (byte)b;
        this.a = (byte)a;
    }
    
    public Colour(final Colour colour) {
        this.r = colour.r;
        this.g = colour.g;
        this.b = colour.b;
        this.a = colour.a;
    }
    
    @SideOnly(Side.CLIENT)
    public void glColour() {
        GlStateManager.func_179131_c((this.r & 0xFF) / 255.0f, (this.g & 0xFF) / 255.0f, (this.b & 0xFF) / 255.0f, (this.a & 0xFF) / 255.0f);
    }
    
    @SideOnly(Side.CLIENT)
    public void glColour(final int a) {
        GlStateManager.func_179131_c((this.r & 0xFF) / 255.0f, (this.g & 0xFF) / 255.0f, (this.b & 0xFF) / 255.0f, a / 255.0f);
    }
    
    public abstract int pack();
    
    public abstract float[] packArray();
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "[0x" + Integer.toHexString(this.pack()).toUpperCase() + "]";
    }
    
    public Colour add(final Colour colour2) {
        this.a += colour2.a;
        this.r += colour2.r;
        this.g += colour2.g;
        this.b += colour2.b;
        return this;
    }
    
    public Colour sub(final Colour colour2) {
        final int ia = (this.a & 0xFF) - (colour2.a & 0xFF);
        final int ir = (this.r & 0xFF) - (colour2.r & 0xFF);
        final int ig = (this.g & 0xFF) - (colour2.g & 0xFF);
        final int ib = (this.b & 0xFF) - (colour2.b & 0xFF);
        this.a = (byte)((ia < 0) ? 0 : ia);
        this.r = (byte)((ir < 0) ? 0 : ir);
        this.g = (byte)((ig < 0) ? 0 : ig);
        this.b = (byte)((ib < 0) ? 0 : ib);
        return this;
    }
    
    public Colour invert() {
        this.a = (byte)(255 - (this.a & 0xFF));
        this.r = (byte)(255 - (this.r & 0xFF));
        this.g = (byte)(255 - (this.g & 0xFF));
        this.b = (byte)(255 - (this.b & 0xFF));
        return this;
    }
    
    public Colour multiply(final Colour colour2) {
        this.a = (byte)((this.a & 0xFF) * ((colour2.a & 0xFF) / 255.0));
        this.r = (byte)((this.r & 0xFF) * ((colour2.r & 0xFF) / 255.0));
        this.g = (byte)((this.g & 0xFF) * ((colour2.g & 0xFF) / 255.0));
        this.b = (byte)((this.b & 0xFF) * ((colour2.b & 0xFF) / 255.0));
        return this;
    }
    
    public Colour scale(final double d) {
        this.a = (byte)((this.a & 0xFF) * d);
        this.r = (byte)((this.r & 0xFF) * d);
        this.g = (byte)((this.g & 0xFF) * d);
        this.b = (byte)((this.b & 0xFF) * d);
        return this;
    }
    
    public Colour interpolate(final Colour colour2, final double d) {
        return this.add(colour2.copy().sub(this).scale(d));
    }
    
    public Colour multiplyC(final double d) {
        this.r = (byte)MathHelper.clip((this.r & 0xFF) * d, 0.0, 255.0);
        this.g = (byte)MathHelper.clip((this.g & 0xFF) * d, 0.0, 255.0);
        this.b = (byte)MathHelper.clip((this.b & 0xFF) * d, 0.0, 255.0);
        return this;
    }
    
    @Override
    public abstract Colour copy();
    
    public int rgb() {
        return (this.r & 0xFF) << 16 | (this.g & 0xFF) << 8 | (this.b & 0xFF);
    }
    
    public int argb() {
        return (this.a & 0xFF) << 24 | (this.r & 0xFF) << 16 | (this.g & 0xFF) << 8 | (this.b & 0xFF);
    }
    
    public int rgba() {
        return (this.r & 0xFF) << 24 | (this.g & 0xFF) << 16 | (this.b & 0xFF) << 8 | (this.a & 0xFF);
    }
    
    public abstract Colour set(final int p0);
    
    public Colour set(final Colour colour) {
        this.r = colour.r;
        this.g = colour.g;
        this.b = colour.b;
        this.a = colour.a;
        return this;
    }
    
    public Colour set(final double r, final double g, final double b, final double a) {
        return this.set((int)(255.0 * r), (int)(255.0 * g), (int)(255.0 * b), (int)(255.0 * a));
    }
    
    public Colour set(final int r, final int g, final int b, final int a) {
        this.r = (byte)r;
        this.g = (byte)g;
        this.b = (byte)b;
        this.a = (byte)a;
        return this;
    }
    
    public static int[] unpack(final int colour) {
        return new int[] { colour >> 24 & 0xFF, colour >> 16 & 0xFF, colour >> 8 & 0xFF, colour & 0xFF };
    }
    
    public static int pack(final int[] data) {
        return (data[0] & 0xFF) << 24 | (data[1] & 0xFF) << 16 | (data[2] & 0xFF) << 8 | (data[3] & 0xFF);
    }
    
    public float[] getRGBA() {
        return new float[] { this.r / 255.0f, this.g / 255.0f, this.b / 255.0f, this.a / 255.0f };
    }
    
    public float[] getARGB() {
        return new float[] { this.a / 255.0f, this.r / 255.0f, this.g / 255.0f, this.b / 255.0f };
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
    
    public static void glColourRGBA(final int colour) {
        final float r = (colour >> 24 & 0xFF) / 255.0f;
        final float g = (colour >> 16 & 0xFF) / 255.0f;
        final float b = (colour >> 8 & 0xFF) / 255.0f;
        final float a = (colour & 0xFF) / 255.0f;
        GlStateManager.func_179131_c(r, g, b, a);
    }
    
    public static void glColourARGB(final int colour) {
        final float r = (colour >> 16 & 0xFF) / 255.0f;
        final float g = (colour >> 8 & 0xFF) / 255.0f;
        final float b = (colour & 0xFF) / 255.0f;
        final float a = (colour >> 24 & 0xFF) / 255.0f;
        GlStateManager.func_179131_c(r, g, b, a);
    }
    
    public boolean equals(final Colour colour) {
        return colour != null && this.rgba() == colour.rgba();
    }
    
    static {
        Colour.configRGB = new ConfigTag.IConfigType<Colour>() {
            private final Pattern patternRGB = Pattern.compile("(\\d+),(\\d+),(\\d+)");
            
            @Override
            public String configValue(final Colour entry) {
                String s;
                for (s = Long.toString((long)entry.rgb() << 32 >>> 32, 16); s.length() < 6; s = "0" + s) {}
                return "0x" + s.toUpperCase();
            }
            
            @Override
            public Colour valueOf(final String text) throws Exception {
                final Matcher matcherRGB = this.patternRGB.matcher(text.replaceAll("\\s", ""));
                if (matcherRGB.matches()) {
                    return new ColourRGBA(Integer.parseInt(matcherRGB.group(1)), Integer.parseInt(matcherRGB.group(2)), Integer.parseInt(matcherRGB.group(3)), 255);
                }
                final int hex = (int)Long.parseLong(text.replace("0x", ""), 16);
                return new ColourRGBA(hex << 8 | 0xFF);
            }
        };
    }
}
