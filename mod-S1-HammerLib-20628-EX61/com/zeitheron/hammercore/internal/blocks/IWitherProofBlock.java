// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal.blocks;

import net.minecraft.block.state.IBlockState;

public interface IWitherProofBlock
{
    default boolean isWitherproof(final IBlockState state) {
        return true;
    }
}
