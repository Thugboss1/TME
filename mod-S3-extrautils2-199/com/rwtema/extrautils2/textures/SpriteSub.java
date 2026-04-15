// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.textures;

import java.util.List;
import com.google.common.collect.Lists;
import net.minecraft.client.resources.IResource;
import java.io.IOException;
import com.rwtema.extrautils2.utils.LogHelper;
import net.minecraft.client.resources.data.AnimationMetadataSection;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import net.minecraft.client.Minecraft;
import com.rwtema.extrautils2.backend.model.Textures;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.resources.IResourceManager;
import javax.annotation.Nonnull;

public class SpriteSub extends SpriteLoader
{
    String name;
    int x;
    int y;
    int size;
    int image_width;
    int image_height;
    
    public SpriteSub(final String spriteName, final int x, final int y, final int image_width, final int image_height, final int size) {
        super(spriteName);
        this.x = x;
        this.y = y;
        this.size = size;
        this.image_width = image_width;
        this.image_height = image_height;
        this.name = spriteName + "_" + x + "_" + y + "_" + image_width + "_" + image_height + "_" + size;
    }
    
    @Nonnull
    public String func_94215_i() {
        return this.name;
    }
    
    @Override
    public boolean load(final IResourceManager par1ResourceManager, final ResourceLocation location) {
        final ResourceLocation resourcelocation = new ResourceLocation("extrautils2:" + super.func_94215_i());
        final ResourceLocation resourcelocation2 = Textures.completeTextureResourceLocation(resourcelocation);
        try (final IResource iresource = par1ResourceManager.func_110536_a(resourcelocation2)) {
            final int mipmapLevels = Minecraft.func_71410_x().field_71474_y.field_151442_I;
            final BufferedImage[] abufferedimage = new BufferedImage[1 + mipmapLevels];
            abufferedimage[0] = ImageIO.read(iresource.func_110527_b());
            this.loadSprite(abufferedimage, null);
            this.func_147963_d(mipmapLevels);
        }
        catch (final IOException ioexception1) {
            LogHelper.logger.error("Using missing texture, unable to load " + resourcelocation2, (Throwable)ioexception1);
            return true;
        }
        return false;
    }
    
    public void loadSprite(final BufferedImage[] p_147964_1_, final AnimationMetadataSection p_147964_2_) {
        this.func_110968_a((List)Lists.newArrayList());
        final int w = p_147964_1_[0].getWidth();
        final int h = p_147964_1_[0].getHeight();
        if (w % this.image_width != 0) {
            throw new RuntimeException("Wrong width (must be divisible by " + this.image_width + ")");
        }
        if (h % this.image_height != 0) {
            throw new RuntimeException("Wrong height (must be divisible by " + this.image_height + ")");
        }
        final int scale = w / this.image_width;
        if (this.image_height * scale != h) {
            throw new RuntimeException("Wrong aspect ratio (must be " + this.image_width + "x" + this.image_height + ")");
        }
        final int s = this.size * scale;
        this.field_130223_c = s;
        this.field_130224_d = s;
        final int[][] aint = new int[p_147964_1_.length][];
        final BufferedImage bufferedimage = p_147964_1_[0];
        aint[0] = new int[s * s];
        bufferedimage.getRGB(this.x * scale, this.y * scale, s, s, aint[0], 0, w);
        this.field_110976_a.clear();
        this.field_110976_a.add(aint);
    }
}
