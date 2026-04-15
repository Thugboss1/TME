// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render.block;

import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;

public interface ICCBlockRenderer
{
    @SideOnly(Side.CLIENT)
    void handleRenderBlockDamage(final IBlockAccess p0, final BlockPos p1, final IBlockState p2, final TextureAtlasSprite p3, final BufferBuilder p4);
    
    @SideOnly(Side.CLIENT)
    boolean renderBlock(final IBlockAccess p0, final BlockPos p1, final IBlockState p2, final BufferBuilder p3);
    
    @SideOnly(Side.CLIENT)
    void renderBrightness(final IBlockState p0, final float p1);
    
    @SideOnly(Side.CLIENT)
    @Deprecated
    void registerTextures(final TextureMap p0);
}
