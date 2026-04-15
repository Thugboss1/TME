// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.blocks.devices;

import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import thaumcraft.common.blocks.IBlockEnabled;
import thaumcraft.common.blocks.IBlockFacing;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TileDimensionalRipper;
import com.verdantartifice.thaumicwonders.common.blocks.base.BlockDeviceTW;

public class BlockDimensionalRipper extends BlockDeviceTW<TileDimensionalRipper> implements IBlockFacing, IBlockEnabled
{
    public BlockDimensionalRipper() {
        super(Material.field_151573_f, TileDimensionalRipper.class, "dimensional_ripper");
        this.func_149672_a(SoundType.field_185852_e);
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        final EnumFacing blockFacing = (EnumFacing)state.func_177229_b((IProperty)IBlockFacing.FACING);
        if (blockFacing.func_176734_d() == face) {
            return BlockFaceShape.SOLID;
        }
        return BlockFaceShape.UNDEFINED;
    }
}
