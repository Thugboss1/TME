// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils;

public class ColourUtil
{
    public static int addRGBComponents(final int colour, int r, int g, int b) {
        r += getRed(colour);
        g += getGreen(colour);
        b += getBlue(colour);
        r = ((r <= 255) ? r : 255);
        g = ((g <= 255) ? g : 255);
        b = ((b <= 255) ? b : 255);
        return (r & 0xFF) << 16 | (g & 0xFF) << 8 | (b & 0xFF);
    }
    
    public static int multiplyRGBComponents(final int colour, final float factor) {
        int r = (int)(getRed(colour) * factor);
        int g = (int)(getGreen(colour) * factor);
        int b = (int)(getBlue(colour) * factor);
        r = ((r <= 255) ? r : 255);
        g = ((g <= 255) ? g : 255);
        b = ((b <= 255) ? b : 255);
        return (r & 0xFF) << 16 | (g & 0xFF) << 8 | (b & 0xFF);
    }
    
    public static int getRed(final int colour) {
        return (colour & 0xFF0000) >> 16;
    }
    
    public static int getGreen(final int colour) {
        return (colour & 0xFF00) >> 8;
    }
    
    public static int getBlue(final int colour) {
        return colour & 0xFF;
    }
    
    public static float getRedAsFloat(final int colour) {
        return getRed(colour) / 255.0f;
    }
    
    public static float getGreenAsFloat(final int colour) {
        return getGreen(colour) / 255.0f;
    }
    
    public static float getBlueAsFloat(final int colour) {
        return getBlue(colour) / 255.0f;
    }
}
