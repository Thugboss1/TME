// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import javax.annotation.Nullable;
import com.rwtema.extrautils2.tile.TileAnalogCrafter;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import com.rwtema.extrautils2.backend.XUBlockStatic;

public class BlockAnalogCrafter extends XUBlockStatic
{
    public BlockAnalogCrafter() {
        super(Material.field_151575_d);
    }
    
    @Override
    public BoxModel getModel(final IBlockState state) {
        final BoxModel model = BoxModel.newStandardBlock("analog_crafter_side");
        model.setTextures(EnumFacing.UP, "analog_crafter");
        model.setTextures(EnumFacing.DOWN, "analog_crafter_bottom");
        return model;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nullable
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileAnalogCrafter();
    }
}
