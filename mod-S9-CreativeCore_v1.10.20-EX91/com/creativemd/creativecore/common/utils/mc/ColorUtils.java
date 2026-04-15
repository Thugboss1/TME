// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.mc;

import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import org.lwjgl.util.Color;

public class ColorUtils
{
    public static final int WHITE = -1;
    public static final int RED = -65536;
    public static final int GREEN = -16711936;
    public static final int BLUE = -16776961;
    public static final int LIGHT_BLUE = -16740609;
    public static final int ORANGE = -23296;
    public static final int YELLOW = -256;
    public static final int CYAN = 16711681;
    public static final int MAGENTA = -65281;
    public static final int BLACK = -16777216;
    
    public static float getAlphaDecimal(final int color) {
        return (color >> 24 & 0xFF) / 255.0f;
    }
    
    public static float getRedDecimal(final int color) {
        return (color >> 16 & 0xFF) / 255.0f;
    }
    
    public static float getGreenDecimal(final int color) {
        return (color >> 8 & 0xFF) / 255.0f;
    }
    
    public static float getBlueDecimal(final int color) {
        return (color & 0xFF) / 255.0f;
    }
    
    public static int getAlpha(final int color) {
        return color >> 24 & 0xFF;
    }
    
    public static int getRed(final int color) {
        return color >> 16 & 0xFF;
    }
    
    public static int getGreen(final int color) {
        return color >> 8 & 0xFF;
    }
    
    public static int getBlue(final int color) {
        return color & 0xFF;
    }
    
    public static int RGBAToInt(final int red, final int green, final int blue, final int alpha) {
        return (alpha & 0xFF) << 24 | (red & 0xFF) << 16 | (green & 0xFF) << 8 | (blue & 0xFF);
    }
    
    public static int RGBAToInt(final Color color) {
        return (color.getAlpha() & 0xFF) << 24 | (color.getRed() & 0xFF) << 16 | (color.getGreen() & 0xFF) << 8 | (color.getBlue() & 0xFF);
    }
    
    public static Color IntToRGBA(final int color) {
        final int a = color >> 24 & 0xFF;
        final int r = color >> 16 & 0xFF;
        final int g = color >> 8 & 0xFF;
        final int b = color & 0xFF;
        return new Color(r, g, b, a);
    }
    
    public static int RGBToInt(final Vec3i color) {
        return 0xFF000000 | (color.func_177958_n() & 0xFF) << 16 | (color.func_177956_o() & 0xFF) << 8 | (color.func_177952_p() & 0xFF);
    }
    
    public static Vec3i IntToRGB(final int color) {
        final float r = (float)(color >> 16 & 0xFF);
        final float g = (float)(color >> 8 & 0xFF);
        final float b = (float)(color & 0xFF);
        return new Vec3i((double)r, (double)g, (double)b);
    }
    
    public static Vec3d IntToVec(final int color) {
        final float r = (float)(color >> 16 & 0xFF);
        final float g = (float)(color >> 8 & 0xFF);
        final float b = (float)(color & 0xFF);
        return new Vec3d((double)(r / 255.0f), (double)(g / 255.0f), (double)(b / 255.0f));
    }
    
    public static int VecToInt(final Vec3d color) {
        return RGBToInt(new Vec3i(color.field_72450_a * 255.0, color.field_72448_b * 255.0, color.field_72449_c * 255.0));
    }
    
    public static Vec3i colorToVec(final Color color) {
        return new Vec3i(color.getRed(), color.getGreen(), color.getBlue());
    }
    
    public static boolean isWhite(final int color) {
        final int r = color >> 16 & 0xFF;
        final int g = color >> 8 & 0xFF;
        final int b = color & 0xFF;
        return r == 255 && g == 255 && b == 255;
    }
    
    public static boolean isTransparent(final int color) {
        final int a = color >> 24 & 0xFF;
        return a < 255;
    }
    
    public static boolean isInvisible(final int color) {
        final int a = color >> 24 & 0xFF;
        return a == 0;
    }
    
    public static int blend(final int i1, final int i2) {
        return blend(i1, i2, 0.5f);
    }
    
    public static int blend(final int i1, final int i2, float ratio) {
        if (ratio > 1.0f) {
            ratio = 1.0f;
        }
        else if (ratio < 0.0f) {
            ratio = 0.0f;
        }
        final float iRatio = 1.0f - ratio;
        final int a1 = i1 >> 24 & 0xFF;
        final int r1 = (i1 & 0xFF0000) >> 16;
        final int g1 = (i1 & 0xFF00) >> 8;
        final int b1 = i1 & 0xFF;
        final int a2 = i2 >> 24 & 0xFF;
        final int r2 = (i2 & 0xFF0000) >> 16;
        final int g2 = (i2 & 0xFF00) >> 8;
        final int b2 = i2 & 0xFF;
        final int a3 = (int)(a1 * iRatio + a2 * ratio);
        final int r3 = (int)(r1 * iRatio + r2 * ratio);
        final int g3 = (int)(g1 * iRatio + g2 * ratio);
        final int b3 = (int)(b1 * iRatio + b2 * ratio);
        return a3 << 24 | r3 << 16 | g3 << 8 | b3;
    }
    
    public enum ColorPart
    {
        RED {
            @Override
            public int getColor(final Color color) {
                return color.getRed();
            }
            
            @Override
            public void setColor(final Color color, final int intenstiy) {
                color.setRed(intenstiy);
            }
            
            @Override
            public int getBrightest() {
                return 16711680;
            }
        }, 
        GREEN {
            @Override
            public int getColor(final Color color) {
                return color.getGreen();
            }
            
            @Override
            public void setColor(final Color color, final int intenstiy) {
                color.setGreen(intenstiy);
            }
            
            @Override
            public int getBrightest() {
                return 65280;
            }
        }, 
        BLUE {
            @Override
            public int getColor(final Color color) {
                return color.getBlue();
            }
            
            @Override
            public void setColor(final Color color, final int intenstiy) {
                color.setBlue(intenstiy);
            }
            
            @Override
            public int getBrightest() {
                return 255;
            }
        }, 
        ALPHA {
            @Override
            public int getColor(final Color color) {
                return color.getAlpha();
            }
            
            @Override
            public void setColor(final Color color, final int intenstiy) {
                color.setAlpha(intenstiy);
            }
            
            @Override
            public int getBrightest() {
                return 255;
            }
        };
        
        public abstract int getColor(final Color p0);
        
        public abstract void setColor(final Color p0, final int p1);
        
        public abstract int getBrightest();
    }
}
