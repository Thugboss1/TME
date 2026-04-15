// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.block;

import net.minecraft.block.state.IBlockState;

public interface BlockVariants
{
    Iterable<IBlockState> getValidStates();
    
    String getBlockStateName(final IBlockState p0);
}
