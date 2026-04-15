// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

public interface IAlleleEffect extends IAllele
{
    boolean isCombinable();
    
    IEffectData validateStorage(final IEffectData p0);
}
