// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics;

import net.minecraft.block.state.IBlockState;
import forestry.api.apiculture.IJubilanceProvider;
import forestry.api.apiculture.IJubilanceFactory;

public class JubilanceFactory implements IJubilanceFactory
{
    @Override
    public IJubilanceProvider getDefault() {
        return JubilanceDefault.instance;
    }
    
    @Override
    public IJubilanceProvider getRequiresResource(final IBlockState... acceptedBlockStates) {
        return new JubilanceRequiresResource(acceptedBlockStates);
    }
}
