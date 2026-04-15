// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import com.rwtema.extrautils2.tile.TileCrafter;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.block.state.IBlockState;
import com.rwtema.extrautils2.backend.XUBlockStatic;

public class BlockCrafter extends XUBlockStatic
{
    @Override
    public BoxModel getModel(final IBlockState state) {
        final BoxModel model = BoxModel.newStandardBlock("autocraft_side");
        model.setTextures(EnumFacing.UP, "autocraft");
        model.setTextures(EnumFacing.DOWN, "interact_back");
        return model;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileCrafter();
    }
}
