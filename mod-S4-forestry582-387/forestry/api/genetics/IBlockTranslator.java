// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;

public interface IBlockTranslator<I extends IIndividual> extends IIndividualTranslator<I, IBlockState>
{
    @Nullable
    I getIndividualFromObject(final IBlockState p0);
}
