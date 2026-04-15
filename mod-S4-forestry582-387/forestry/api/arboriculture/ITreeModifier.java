// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.arboriculture;

public interface ITreeModifier
{
    float getHeightModifier(final ITreeGenome p0, final float p1);
    
    float getYieldModifier(final ITreeGenome p0, final float p1);
    
    float getSappinessModifier(final ITreeGenome p0, final float p1);
    
    float getMaturationModifier(final ITreeGenome p0, final float p1);
    
    float getMutationModifier(final ITreeGenome p0, final ITreeGenome p1, final float p2);
}
