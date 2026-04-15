// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.textures;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.rwtema.extrautils2.utils.helpers.ColorHelper;
import java.awt.image.BufferedImage;
import com.rwtema.extrautils2.backend.model.Textures;
import net.minecraft.util.ResourceLocation;

public class SpriteColorMask extends SpriteLoaderProcessing
{
    final boolean isMask;
    
    public SpriteColorMask(final String tex, final String mask, final boolean isMask) {
        super(getSpriteName(tex, mask), new ResourceLocation(tex));
        this.isMask = isMask;
    }
    
    public static String registerSupplier(final String tex, final String mask, final boolean isMask) {
        final String spriteName = getSpriteName(tex, mask);
        Textures.registerSupplier(spriteName, () -> new SpriteColorMask(tex, mask, isMask));
        return spriteName;
    }
    
    public static String getSpriteName(final String tex, final String mask) {
        return "extrautils2:" + tex.replace(':', '_') + "_" + mask;
    }
    
    @Override
    protected void process(final BufferedImage image, final int i, final int n, final int w) {
        float min = 1.0f;
        float max = 0.0f;
        for (int px = 0; px < w; ++px) {
            for (int py = 0; py < w; ++py) {
                final int col = image.getRGB(px, py);
                final float intensity = ColorHelper.brightness(col) / 255.0f;
                min = Math.min(min, intensity);
                max = Math.max(max, intensity);
            }
        }
        final float k0 = min;
        final float k2 = 1.0f - min;
        for (int px2 = 0; px2 < w; ++px2) {
            for (int py2 = 0; py2 < w; ++py2) {
                final int col2 = image.getRGB(px2, py2);
                final float intensity2 = ColorHelper.brightness(col2) / 255.0f;
                float v = (intensity2 - min) / (max - min);
                v = k0 + k2 * v;
                float alpha;
                if (this.isMask) {
                    alpha = Math.min(v * (1.0f - v) * 2.0f, 1.0f);
                    alpha = alpha * 0.5f + 0.5f;
                }
                else {
                    alpha = 1.0f;
                }
                image.setRGB(px2, py2, ColorHelper.colorClamp(v, v, v, alpha));
            }
        }
    }
}
