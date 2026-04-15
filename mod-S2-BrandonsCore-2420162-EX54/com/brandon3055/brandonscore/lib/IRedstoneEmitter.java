// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib;

import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;

public interface IRedstoneEmitter
{
    int getWeakPower(final IBlockState p0, final EnumFacing p1);
    
    int getStrongPower(final IBlockState p0, final EnumFacing p1);
}
