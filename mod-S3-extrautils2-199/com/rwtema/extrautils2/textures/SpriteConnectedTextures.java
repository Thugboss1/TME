// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.textures;

import net.minecraft.client.resources.IResource;
import java.io.IOException;
import com.rwtema.extrautils2.utils.LogHelper;
import javax.imageio.ImageIO;
import net.minecraft.client.Minecraft;
import com.rwtema.extrautils2.backend.model.Textures;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.resources.IResourceManager;
import java.util.List;
import com.google.common.collect.Lists;
import net.minecraft.client.resources.data.AnimationMetadataSection;
import java.awt.image.BufferedImage;
import javax.annotation.Nonnull;

public class SpriteConnectedTextures extends SpriteLoader
{
    public static final String basePath = "textures";
    public final int texID;
    
    protected SpriteConnectedTextures(final String spriteName, final int texID) {
        super(spriteName);
        this.texID = texID;
    }
    
    public static String iconName(final String name, final int offset) {
        return name + "_" + offset;
    }
    
    @Nonnull
    public String func_94215_i() {
        return iconName(super.func_94215_i(), this.texID);
    }
    
    @Override
    protected void loadSprite(final BufferedImage[] abufferedimage, final AnimationMetadataSection animationmetadatasection) {
        this.func_110968_a((List)Lists.newArrayList());
        final int size = abufferedimage[0].getWidth();
        final int h = abufferedimage[0].getHeight();
        this.field_130223_c = size;
        this.field_130224_d = size;
        if (size % 2 != 0) {
            throw new RuntimeException("Wrong width (must be divisible by 2)");
        }
        if (h != size * 5) {
            throw new RuntimeException("Wrong aspect ratio (must be 1x5)");
        }
        final int[][] aint = new int[abufferedimage.length][];
        final BufferedImage bufferedimage = abufferedimage[0];
        aint[0] = new int[size * size];
        int textureIndexMask = ConnectedTexturesHelper.textureIds[this.texID];
        final int half_size = size / 2;
        int subImageIndex = textureIndexMask / 125;
        bufferedimage.getRGB(0, subImageIndex * size, half_size, half_size, aint[0], 0, size);
        textureIndexMask -= subImageIndex * 125;
        subImageIndex = textureIndexMask / 25;
        bufferedimage.getRGB(0, subImageIndex * size + half_size, half_size, half_size, aint[0], half_size * size, size);
        textureIndexMask -= subImageIndex * 25;
        subImageIndex = textureIndexMask / 5;
        bufferedimage.getRGB(half_size, subImageIndex * size + half_size, half_size, half_size, aint[0], half_size * (size + 1), size);
        textureIndexMask = (subImageIndex = textureIndexMask - subImageIndex * 5);
        bufferedimage.getRGB(half_size, subImageIndex * size, half_size, half_size, aint[0], half_size, size);
        this.field_110976_a.clear();
        this.field_110976_a.add(aint);
    }
    
    @Override
    public boolean load(final IResourceManager par1ResourceManager, final ResourceLocation location) {
        final ResourceLocation resourcelocation = new ResourceLocation("extrautils2:connected/" + super.func_94215_i());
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
}
