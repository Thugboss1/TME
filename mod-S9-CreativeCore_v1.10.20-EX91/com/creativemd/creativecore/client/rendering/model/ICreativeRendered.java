// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.client.rendering.model;

import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.creativemd.creativecore.client.rendering.RenderBox;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;

public interface ICreativeRendered
{
    @SideOnly(Side.CLIENT)
    List<? extends RenderBox> getRenderingCubes(final IBlockState p0, final TileEntity p1, final ItemStack p2);
    
    @SideOnly(Side.CLIENT)
    default void applyCustomOpenGLHackery(final ItemStack stack, final ItemCameraTransforms.TransformType cameraTransformType) {
    }
    
    @SideOnly(Side.CLIENT)
    default List<BakedQuad> getCachedModel(final EnumFacing facing, final BlockRenderLayer layer, final IBlockState state, final TileEntity te, final ItemStack stack, final boolean threaded) {
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    default void saveCachedModel(final EnumFacing facing, final BlockRenderLayer layer, final List<BakedQuad> cachedQuads, final IBlockState state, final TileEntity te, final ItemStack stack, final boolean threaded) {
    }
}
