// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.textures;

import net.minecraft.client.resources.IResource;
import java.io.IOException;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.ImageIO;
import net.minecraft.client.resources.data.AnimationMetadataSection;
import java.awt.image.BufferedImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;

public abstract class SpriteLoaderProcessing extends SpriteLoader
{
    protected final ResourceLocation baseTexture;
    
    public SpriteLoaderProcessing(final String spriteName, final ResourceLocation baseTexture) {
        super(spriteName);
        this.baseTexture = baseTexture;
    }
    
    @Override
    public boolean load(final IResourceManager manager, final ResourceLocation location) {
        ResourceLocation baseTexture = this.baseTexture;
        baseTexture = new ResourceLocation(baseTexture.func_110624_b(), String.format("%s/%s%s", "textures", baseTexture.func_110623_a(), ".png"));
        try (final IResource iresource = manager.func_110536_a(baseTexture)) {
            final int mipmapLevels = Minecraft.func_71410_x().field_71474_y.field_151442_I;
            final BufferedImage[] abufferedimage = new BufferedImage[1 + mipmapLevels];
            final AnimationMetadataSection animationmetadatasection = (AnimationMetadataSection)iresource.func_110526_a("animation");
            final BufferedImage image = ImageIO.read(iresource.func_110527_b());
            final int w = image.getWidth();
            final int h = image.getHeight();
            final BufferedImage newImage = ImageTypeSpecifier.createFromBufferedImageType(2).createBufferedImage(w, h);
            final int n = h / w;
            if (n * w != h) {
                return true;
            }
            final int[] tempArr = new int[w * w];
            for (int i = 0; i < n; ++i) {
                final BufferedImage temp = ImageTypeSpecifier.createFromBufferedImageType(2).createBufferedImage(w, w);
                image.getRGB(0, i * w, w, w, tempArr, 0, w);
                temp.setRGB(0, 0, w, w, tempArr, 0, w);
                this.process(temp, i, n, w);
                temp.getRGB(0, 0, w, w, tempArr, 0, w);
                newImage.setRGB(0, i * w, w, w, tempArr, 0, w);
            }
            abufferedimage[0] = newImage;
            this.loadSprite(abufferedimage, animationmetadatasection);
            this.func_147963_d(mipmapLevels);
        }
        catch (final IOException e) {
            e.printStackTrace();
            return true;
        }
        return false;
    }
    
    protected abstract void process(final BufferedImage p0, final int p1, final int p2, final int p3);
}
