// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.texture;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;

public interface IWorldBlockTextureProvider extends IItemBlockTextureProvider
{
    TextureAtlasSprite getTexture(final EnumFacing p0, final IBlockState p1, final BlockRenderLayer p2, final IBlockAccess p3, final BlockPos p4);
}
