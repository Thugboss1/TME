// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.textures;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import java.awt.image.BufferedImage;
import net.minecraft.client.resources.IResource;
import java.io.IOException;
import com.google.common.base.Throwables;
import javax.imageio.ImageIO;
import net.minecraft.client.Minecraft;
import com.rwtema.extrautils2.backend.model.Textures;
import net.minecraft.util.ResourceLocation;

public abstract class TextureLocation implements ISolidWorldTexture
{
    protected final String[] textures;
    protected final String[] baseTexture;
    
    public TextureLocation(final String texture) {
        this.baseTexture = new String[6];
        final ResourceLocation resourcelocation = new ResourceLocation("extrautils2:connected/" + texture);
        final ResourceLocation resourcelocation2 = Textures.completeTextureResourceLocation(resourcelocation);
        try (final IResource iresource = Minecraft.func_71410_x().func_110442_L().func_110536_a(resourcelocation2)) {
            final BufferedImage read = ImageIO.read(iresource.func_110527_b());
            final int w = read.getWidth();
            final int h = read.getHeight();
            if (h % w != 0) {
                throw new RuntimeException("Height must be a multiple of the width.");
            }
            final int n = h / w;
            this.textures = new String[n];
            for (int i = 0; i < n; ++i) {
                final String key = texture + "#" + i;
                this.textures[i] = key;
                Textures.textureNames.put(key, new SpriteSub("connected/" + texture, 0, i, 1, n, 1));
            }
            this.assignBaseTextures();
        }
        catch (final IOException e) {
            throw Throwables.propagate((Throwable)e);
        }
    }
    
    protected abstract void assignBaseTextures();
    
    @SideOnly(Side.CLIENT)
    @Override
    public TextureAtlasSprite getWorldIcon(final IBlockAccess world, final BlockPos blockPos, final EnumFacing side) {
        final int a = this.getRandomIndex(world, blockPos, side);
        final int l = a % this.textures.length;
        return Textures.getSprite(this.textures[l]);
    }
    
    protected abstract int getRandomIndex(final IBlockAccess p0, final BlockPos p1, final EnumFacing p2);
    
    @Override
    public String getItemTexture(final EnumFacing side) {
        return this.baseTexture[side.ordinal()];
    }
}
