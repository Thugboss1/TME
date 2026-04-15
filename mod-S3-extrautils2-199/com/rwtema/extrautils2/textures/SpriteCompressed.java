// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.textures;

import net.minecraft.client.resources.IResource;
import com.rwtema.extrautils2.utils.LogHelper;
import com.rwtema.extrautils2.utils.helpers.ColorHelper;
import net.minecraft.util.math.MathHelper;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.ImageIO;
import net.minecraft.client.resources.data.AnimationMetadataSection;
import java.awt.image.BufferedImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;

public class SpriteCompressed extends SpriteLoader
{
    private final int n;
    private final float max_n;
    private final ResourceLocation textureLocation;
    
    public SpriteCompressed(final String textureBase, final int n, final float max_n) {
        super("extrautils2:compressed/" + textureBase + "_" + n);
        this.n = n;
        this.max_n = max_n;
        this.textureLocation = new ResourceLocation("minecraft", "textures/blocks/" + textureBase + ".png");
    }
    
    @Override
    public boolean load(final IResourceManager manager, final ResourceLocation location) {
        try (final IResource iresource = manager.func_110536_a(this.textureLocation)) {
            final int mipmapLevels = Minecraft.func_71410_x().field_71474_y.field_151442_I;
            final BufferedImage[] abufferedimage = new BufferedImage[1 + mipmapLevels];
            final AnimationMetadataSection animationmetadatasection = (AnimationMetadataSection)iresource.func_110526_a("animation");
            final BufferedImage image = ImageIO.read(iresource.func_110527_b());
            final int w = image.getWidth();
            final int h = image.getHeight();
            final BufferedImage newImage = ImageTypeSpecifier.createFromBufferedImageType(2).createBufferedImage(w, h);
            final float border = (2.0f + this.n / this.max_n / 2.0f) / 32.0f;
            for (int px = 0; px < w; ++px) {
                for (int py = 0; py < h; ++py) {
                    final float x = px / (float)(w - 1);
                    final float y = py % w / (float)(w - 1);
                    final int col = image.getRGB(px, py);
                    final float d = MathHelper.func_76129_c((x - 0.5f) * (x - 0.5f) + (y - 0.5f) * (y - 0.5f));
                    float br = 1.0f - this.n / this.max_n + (0.5f - d) / 2.0f;
                    if (br > 1.0f) {
                        br = 1.0f;
                    }
                    if (x <= border || y < border || 1.0f - x <= border || 1.0f - y <= border) {
                        br *= 0.5f;
                    }
                    final int a = ColorHelper.getA(col);
                    final int r = MathHelper.func_76125_a(Math.round(ColorHelper.getR(col) * br), 0, 255);
                    final int g = MathHelper.func_76125_a(Math.round(ColorHelper.getG(col) * br), 0, 255);
                    final int b = MathHelper.func_76125_a(Math.round(ColorHelper.getB(col) * br), 0, 255);
                    newImage.setRGB(px, py, ColorHelper.color(r, g, b, a));
                }
            }
            abufferedimage[0] = newImage;
            this.loadSprite(abufferedimage, animationmetadatasection);
            this.func_147963_d(mipmapLevels);
        }
        catch (final Throwable ioexception1) {
            LogHelper.logger.error("Using missing texture, unable to load " + this.textureLocation, ioexception1);
            return true;
        }
        return false;
    }
}
