// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.apiculture;

import net.minecraft.block.state.IBlockState;

public interface IJubilanceFactory
{
    IJubilanceProvider getDefault();
    
    IJubilanceProvider getRequiresResource(final IBlockState... p0);
}
