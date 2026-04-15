// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.block;

import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.BlockStateContainer;

public class TileEntityState extends BlockStateContainer.StateImplementation
{
    public final TileEntity te;
    
    public TileEntityState(final IBlockState state, final TileEntity te) {
        super(state.func_177230_c(), state.func_177228_b());
        this.te = te;
    }
}
