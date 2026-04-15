// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.textures;

import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.function.Function;
import com.rwtema.extrautils2.backend.model.Textures;
import java.util.List;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public interface ISolidWorldTexture
{
    @SideOnly(Side.CLIENT)
    default List<TextureComponent> handleTexture(final TextureAtlasSprite icon) {
        return Textures.simpleCompositeTextureCache.computeIfAbsent(icon, Textures.simpleCompostiteFunction);
    }
    
    @SideOnly(Side.CLIENT)
    @Nullable
    TextureAtlasSprite getWorldIcon(final IBlockAccess p0, final BlockPos p1, final EnumFacing p2);
    
    @SideOnly(Side.CLIENT)
    String getItemTexture(final EnumFacing p0);
    
    @SideOnly(Side.CLIENT)
    default List<TextureComponent> getComposites(final IBlockAccess world, final BlockPos blockPos, final EnumFacing side) {
        final TextureAtlasSprite worldIcon = this.getWorldIcon(world, blockPos, side);
        return handleTexture(worldIcon);
    }
}
