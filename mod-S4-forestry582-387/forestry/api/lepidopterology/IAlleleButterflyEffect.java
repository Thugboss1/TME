// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.lepidopterology;

import forestry.api.genetics.IEffectData;
import forestry.api.genetics.IAlleleEffect;

public interface IAlleleButterflyEffect extends IAlleleEffect
{
    IEffectData doEffect(final IEntityButterfly p0, final IEffectData p1);
}
