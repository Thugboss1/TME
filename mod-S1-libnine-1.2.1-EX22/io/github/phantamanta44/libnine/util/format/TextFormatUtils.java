// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.format;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.util.text.TextFormatting;

public class TextFormatUtils
{
    public static int getTextColour(final TextFormatting format) {
        final int index = format.func_175746_b();
        return (index == -1) ? 16777215 : Minecraft.func_71410_x().field_71466_p.field_78285_g[index];
    }
    
    public static float getComponent(final int colour, final int compIndex) {
        return (colour >> compIndex * 8 & 0xFF) / 255.0f;
    }
    
    public static void setGlColour(final TextFormatting colour, final float alpha) {
        setGlColour(getTextColour(colour), alpha);
    }
    
    public static void setGlColour(final int colour, final float alpha) {
        GlStateManager.func_179131_c(getComponent(colour, 2), getComponent(colour, 1), getComponent(colour, 0), alpha);
    }
    
    public static void setGlColour(final TextFormatting colour) {
        setGlColour(colour, 1.0f);
    }
    
    public static TextFormatting getDarker(final TextFormatting colour) {
        switch (colour) {
            case GRAY: {
                return TextFormatting.DARK_GRAY;
            }
            case BLUE: {
                return TextFormatting.DARK_BLUE;
            }
            case GREEN: {
                return TextFormatting.DARK_GREEN;
            }
            case AQUA: {
                return TextFormatting.DARK_AQUA;
            }
            case RED: {
                return TextFormatting.DARK_RED;
            }
            case LIGHT_PURPLE: {
                return TextFormatting.DARK_PURPLE;
            }
            case YELLOW: {
                return TextFormatting.GOLD;
            }
            case WHITE: {
                return TextFormatting.GRAY;
            }
            default: {
                return colour;
            }
        }
    }
    
    public static String stripFormat(String str) {
        int index;
        while ((index = str.indexOf(167)) != -1) {
            str = str.substring(0, index) + str.substring(index + 2);
        }
        return str;
    }
}
