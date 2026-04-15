// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal.blocks.base;

import net.minecraft.util.EnumFacing;
import net.minecraft.block.properties.PropertyDirection;

public interface IBlockHorizontal
{
    public static final PropertyDirection FACING = PropertyDirection.func_177712_a("facing", f -> f.func_176740_k() != EnumFacing.Axis.Y);
}
