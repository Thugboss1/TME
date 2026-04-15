// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils;

import java.awt.Color;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ColorUtils
{
    public static int getColorFrom(final ResourceLocation location) {
        final TextureMap textureMap = Minecraft.func_71410_x().func_147117_R();
        final TextureAtlasSprite sprite = textureMap.getTextureExtry(location.toString());
        return getColorFrom(sprite);
    }
    
    public static int getColorFrom(final TextureAtlasSprite sprite) {
        if (sprite == null) {
            return -1;
        }
        if (sprite.func_110970_k() == 0) {
            return -1;
        }
        final int[][] pixelMatrix = sprite.func_147965_a(0);
        int total = 0;
        int red = 0;
        int blue = 0;
        int green = 0;
        for (final int pixel : pixelMatrix[pixelMatrix.length - 1]) {
            final Color color = new Color(pixel);
            if (color.getAlpha() >= 255) {
                ++total;
                red += color.getRed();
                green += color.getGreen();
                blue += color.getBlue();
            }
        }
        if (total > 0) {
            return new Color(red / total, green / total, blue / total, 255).getRGB();
        }
        return -1;
    }
    
    public static int getColorFrom(final TextureAtlasSprite sprite, final Color filter) {
        if (sprite == null) {
            return -1;
        }
        if (sprite.func_110970_k() == 0) {
            return -1;
        }
        final int[][] pixelMatrix = sprite.func_147965_a(0);
        int total = 0;
        int red = 0;
        int blue = 0;
        int green = 0;
        for (final int pixel : pixelMatrix[pixelMatrix.length - 1]) {
            final Color color = new Color(pixel);
            if (color.getAlpha() >= 255) {
                if (color.getRGB() - filter.getRGB() >= 100 || color.getRGB() - filter.getRGB() <= 100) {
                    ++total;
                    red += color.getRed();
                    green += color.getGreen();
                    blue += color.getBlue();
                }
            }
        }
        if (total > 0) {
            return new Color(red / total, green / total, blue / total, 255).brighter().getRGB();
        }
        return -1;
    }
}
