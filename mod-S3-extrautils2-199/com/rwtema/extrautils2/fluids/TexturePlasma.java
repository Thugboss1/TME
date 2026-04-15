// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.fluids;

import java.awt.image.BufferedImage;
import java.io.IOException;
import com.rwtema.extrautils2.utils.XURandom;
import net.minecraft.client.resources.IResource;
import com.rwtema.extrautils2.utils.helpers.CIELabHelper;
import com.rwtema.extrautils2.utils.helpers.ColorHelper;
import net.minecraft.util.ResourceLocation;
import java.awt.image.DirectColorModel;
import com.rwtema.extrautils2.textures.SpriteLoaderProcessing;

public class TexturePlasma extends SpriteLoaderProcessing
{
    public static final DirectColorModel directColorModel;
    final int[] colorPalette;
    
    public TexturePlasma(final String spriteName, final ResourceLocation baseTexture, final int... colorPalette) {
        super(spriteName, baseTexture);
        this.colorPalette = colorPalette;
    }
    
    public static int interpolate(final float intensity, final int[] colorPalette) {
        final int n = colorPalette.length;
        if (n == 0) {
            throw new IllegalArgumentException("Palette is empty");
        }
        if (n == 1) {
            return colorPalette[0];
        }
        if (intensity <= 0.0f) {
            return colorPalette[0];
        }
        if (intensity >= 1.0f) {
            return colorPalette[n - 1];
        }
        float dv = intensity * (n - 1);
        final int t = (int)Math.floor(dv);
        dv -= t;
        if (dv == 0.0f) {
            return colorPalette[t];
        }
        final float a1 = ColorHelper.getAF(colorPalette[t]);
        final float a2 = ColorHelper.getAF(colorPalette[t + 1]);
        if (a1 <= 0.005) {
            return ColorHelper.alpha(colorPalette[t + 1], dv);
        }
        if (a2 <= 0.005) {
            return ColorHelper.alpha(colorPalette[t], 1.0f - dv);
        }
        final float[] lab1 = CIELabHelper.rgb2lab(colorPalette[t], new float[3]);
        final float[] lab2 = CIELabHelper.rgb2lab(colorPalette[t + 1], new float[3]);
        final float[] labf = { lab1[0] + dv * (lab2[0] - lab1[0]), lab1[1] + dv * (lab2[1] - lab1[1]), lab1[2] + dv * (lab2[2] - lab1[2]) };
        final float[] rgb = CIELabHelper.lab2rgb(labf, new float[3]);
        return ColorHelper.colorClamp(rgb[0], rgb[1], rgb[2], a1 + (a2 - a1) * dv);
    }
    
    @Override
    public void func_188539_a(final IResource resource, final int p_188539_2_) throws IOException {
        super.func_188539_a(resource, p_188539_2_);
        final int j = (this.field_110982_k.func_110473_c() == 0) ? this.field_110976_a.size() : this.field_110982_k.func_110473_c();
        this.field_110973_g = XURandom.rand.nextInt(j);
    }
    
    @Override
    protected void process(final BufferedImage image, final int i, final int n, final int w) {
        for (int px = 0; px < w; ++px) {
            for (int py = 0; py < w; ++py) {
                final int col = image.getRGB(px, py);
                final int a = ColorHelper.getA(col);
                final int intensity = (ColorHelper.getR(col) + ColorHelper.getG(col) + ColorHelper.getB(col)) / 3;
                image.setRGB(px, py, interpolate(intensity / 255.0f, this.colorPalette));
            }
        }
    }
    
    static {
        directColorModel = new DirectColorModel(32, 16711680, 65280, 255, -16777216);
    }
}
