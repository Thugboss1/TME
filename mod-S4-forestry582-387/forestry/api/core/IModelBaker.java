// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.core;

import net.minecraftforge.common.model.IModelState;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@Deprecated
@SideOnly(Side.CLIENT)
public interface IModelBaker
{
    void setColorIndex(final int p0);
    
    void addBlockModel(@Nullable final BlockPos p0, final TextureAtlasSprite[] p1, final int p2);
    
    void addBlockModel(@Nullable final BlockPos p0, final TextureAtlasSprite p1, final int p2);
    
    void addModel(final TextureAtlasSprite[] p0, final int p1);
    
    void addModel(final TextureAtlasSprite p0, final int p1);
    
    void addBakedModel(@Nullable final IBlockState p0, final IBakedModel p1);
    
    void addBakedModelPost(@Nullable final IBlockState p0, final IBakedModel p1);
    
    void addFace(final EnumFacing p0, final TextureAtlasSprite p1);
    
    void setModelState(@Nullable final IModelState p0);
    
    void setParticleSprite(final TextureAtlasSprite p0);
    
    IModelBakerModel bakeModel(final boolean p0);
}
