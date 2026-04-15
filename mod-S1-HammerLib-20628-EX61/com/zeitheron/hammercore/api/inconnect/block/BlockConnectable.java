// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.inconnect.block;

import net.minecraft.util.math.AxisAlignedBB;
import com.zeitheron.hammercore.api.inconnect.InConnectAPI;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import com.zeitheron.hammercore.api.inconnect.IBlockConnectable;
import net.minecraft.block.Block;

public abstract class BlockConnectable extends Block implements IBlockConnectable
{
    public BlockConnectable(final Material materialIn) {
        super(materialIn);
    }
    
    public BlockConnectable(final Material materialIn, final MapColor mapColorIn) {
        super(materialIn, mapColorIn);
    }
    
    public IBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return InConnectAPI.makeExtendedPositionedState(world, pos, state);
    }
    
    public AxisAlignedBB getBlockShape(final IBlockAccess world, final BlockPos pos, final IBlockState state) {
        return BlockConnectable.field_185505_j;
    }
}
