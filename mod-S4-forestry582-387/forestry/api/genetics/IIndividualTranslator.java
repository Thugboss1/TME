// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import javax.annotation.Nullable;

public interface IIndividualTranslator<I extends IIndividual, O>
{
    @Nullable
    I getIndividualFromObject(final O p0);
}
