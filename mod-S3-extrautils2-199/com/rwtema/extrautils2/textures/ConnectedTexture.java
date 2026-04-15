// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.textures;

import java.util.ArrayList;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import java.awt.image.BufferedImage;
import net.minecraft.client.resources.IResource;
import java.io.IOException;
import javax.imageio.ImageIO;
import net.minecraft.client.Minecraft;
import com.rwtema.extrautils2.backend.model.Textures;
import net.minecraft.util.ResourceLocation;
import com.rwtema.extrautils2.backend.XUBlockConnectedTextureBase;
import net.minecraft.block.state.IBlockState;
import com.rwtema.extrautils2.backend.XUBlock;
import net.minecraft.util.EnumFacing;

public class ConnectedTexture implements ISolidWorldTexture
{
    public static EnumFacing[] up;
    public static EnumFacing[] left;
    public final String baseTextureName;
    final XUBlock base;
    final IBlockState state;
    public String texture;
    public SpriteConnectedTextures[] icons;
    boolean hasConnectedTextures;
    
    public ConnectedTexture(final String texture, final IBlockState state, final XUBlockConnectedTextureBase base) {
        this.icons = new SpriteConnectedTextures[47];
        this.hasConnectedTextures = false;
        this.texture = texture;
        this.state = state;
        this.base = base;
        final ResourceLocation resourcelocation = new ResourceLocation("extrautils2:connected/" + texture);
        final ResourceLocation resourcelocation2 = Textures.completeTextureResourceLocation(resourcelocation);
        try (final IResource iresource = Minecraft.func_71410_x().func_110442_L().func_110536_a(resourcelocation2)) {
            final BufferedImage read = ImageIO.read(iresource.func_110527_b());
            this.hasConnectedTextures = (read.getHeight() == read.getWidth() * 5);
        }
        catch (final IOException e) {
            this.hasConnectedTextures = false;
        }
        this.baseTextureName = "connected/" + texture;
        if (this.hasConnectedTextures) {
            for (final int i : ConnectedTexturesHelper.trueTextures) {
                Textures.textureNames.put(this.getTexKey(i), this.icons[i] = new SpriteConnectedTextures(texture, i));
            }
        }
        else {
            Textures.register(this.baseTextureName);
        }
    }
    
    private static BlockPos multiOffset(BlockPos base, final EnumFacing... sides) {
        for (final EnumFacing side : sides) {
            if (side != null) {
                base = base.func_177972_a(side);
            }
        }
        return base;
    }
    
    public String getTexKey(final int i) {
        if (this.hasConnectedTextures) {
            return this.baseTextureName + "#" + i;
        }
        return this.baseTextureName;
    }
    
    protected boolean matches(final IBlockAccess world, final BlockPos pos, final EnumFacing side, final BlockPos originalPos) {
        final IBlockState b = world.func_180495_p(pos);
        return b == this.state && b.func_185894_c(world, pos, side);
    }
    
    @Override
    public List<TextureComponent> getComposites(final IBlockAccess world, final BlockPos blockPos, final EnumFacing side) {
        if (side == null) {
            return null;
        }
        if (!this.hasConnectedTextures) {
            return ISolidWorldTexture.handleTexture(this.getBaseTexture());
        }
        final EnumFacing u = ConnectedTexture.up[side.func_176745_a()];
        final EnumFacing l = ConnectedTexture.left[side.func_176745_a()];
        final EnumFacing r = l.func_176734_d();
        final EnumFacing d = u.func_176734_d();
        int ar = 0;
        ar += this.matches(world, blockPos, side, u);
        ar += this.matches(world, blockPos, side, r) * 2;
        ar += this.matches(world, blockPos, side, d) * 4;
        ar += this.matches(world, blockPos, side, l) * 8;
        if (!ConnectedTexturesHelper.isAdvancedArrangement[ar]) {
            return this.getComposites(ConnectedTexturesHelper.textureFromArrangement[ar]);
        }
        ar += this.matches(world, blockPos, side, u, r) * 16;
        ar += this.matches(world, blockPos, side, d, r) * 32;
        ar += this.matches(world, blockPos, side, d, l) * 64;
        ar += this.matches(world, blockPos, side, u, l) * 128;
        return this.getComposites(ConnectedTexturesHelper.textureFromArrangement[ar]);
    }
    
    public List<TextureComponent> getComposites(final int texID) {
        final int[][] texes = ConnectedTexturesHelper.texBounds[texID];
        final ArrayList<TextureComponent> arrayList = Lists.newArrayListWithExpectedSize(texes.length);
        for (final int[] tex : texes) {
            arrayList.add(new TextureComponent(this.icons[tex[0]], tex[1], tex[2], tex[3], tex[4]));
        }
        return arrayList;
    }
    
    @Override
    public TextureAtlasSprite getWorldIcon(final IBlockAccess world, final BlockPos blockPos, final EnumFacing side) {
        if (side == null) {
            return null;
        }
        if (!this.hasConnectedTextures) {
            return this.getBaseTexture();
        }
        final EnumFacing u = ConnectedTexture.up[side.func_176745_a()];
        final EnumFacing l = ConnectedTexture.left[side.func_176745_a()];
        final EnumFacing r = l.func_176734_d();
        final EnumFacing d = u.func_176734_d();
        int ar = 0;
        ar += this.matches(world, blockPos, side, u);
        ar += this.matches(world, blockPos, side, r) * 2;
        ar += this.matches(world, blockPos, side, d) * 4;
        ar += this.matches(world, blockPos, side, l) * 8;
        if (!ConnectedTexturesHelper.isAdvancedArrangement[ar]) {
            return this.icons[ConnectedTexturesHelper.textureFromArrangement[ar]];
        }
        ar += this.matches(world, blockPos, side, u, r) * 16;
        ar += this.matches(world, blockPos, side, d, r) * 32;
        ar += this.matches(world, blockPos, side, d, l) * 64;
        ar += this.matches(world, blockPos, side, u, l) * 128;
        return this.icons[ConnectedTexturesHelper.textureFromArrangement[ar]];
    }
    
    @Override
    public String getItemTexture(final EnumFacing side) {
        if (this.hasConnectedTextures) {
            return this.getTexKey(ConnectedTexturesHelper.textureFromArrangement[15]);
        }
        return this.baseTextureName;
    }
    
    public TextureAtlasSprite getBaseTexture() {
        return Textures.getSprite(this.baseTextureName);
    }
    
    private int matches(final IBlockAccess world, final BlockPos pos, final EnumFacing side, final EnumFacing... dirs) {
        return this.matches(world, multiOffset(pos, dirs), side, pos) ? 0 : 1;
    }
    
    static {
        ConnectedTexture.up = new EnumFacing[] { EnumFacing.NORTH, EnumFacing.NORTH, EnumFacing.UP, EnumFacing.UP, EnumFacing.UP, EnumFacing.UP };
        ConnectedTexture.left = new EnumFacing[] { EnumFacing.WEST, EnumFacing.WEST, EnumFacing.EAST, EnumFacing.WEST, EnumFacing.NORTH, EnumFacing.SOUTH };
    }
}
