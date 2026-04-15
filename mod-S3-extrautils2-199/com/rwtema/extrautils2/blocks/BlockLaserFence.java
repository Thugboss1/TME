// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import net.minecraft.util.EnumFacing;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.color.BlockColors;
import net.minecraft.client.renderer.color.ItemColors;
import javax.annotation.Nullable;
import com.rwtema.extrautils2.tile.TileLaserBeam;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import com.rwtema.extrautils2.backend.XUBlockStatic;

public class BlockLaserFence extends XUBlockStatic
{
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nullable
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileLaserBeam();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addItemColors(final ItemColors itemColors, final BlockColors blockColors) {
    }
    
    @Override
    public BoxModel getModel(final IBlockState state) {
        final BoxModel model = new BoxModel();
        model.addBoxI(8, 8, 8, 12, 12, 12, "laser_fence_side");
        for (final EnumFacing facing : EnumFacing.values()) {
            model.addBoxI(5, 2, 5, 11, 4, 11, "laser_fence_side").rotateToSide(facing);
            model.addBoxI(6, 0, 6, 10, 2, 10, "laser_fence_side").rotateToSide(facing);
            model.addBoxI(5, 2, 5, 11, 4, 11, "laser_fence_color").rotateToSide(facing).setTint(0);
            model.addBoxI(6, 0, 6, 10, 2, 10, "laser_fence_color").rotateToSide(facing).setTint(0);
        }
        return model;
    }
}
