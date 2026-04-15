// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.apiculture;

import javax.annotation.Nullable;

public interface IBeeModifier
{
    float getTerritoryModifier(final IBeeGenome p0, final float p1);
    
    float getMutationModifier(final IBeeGenome p0, final IBeeGenome p1, final float p2);
    
    float getLifespanModifier(final IBeeGenome p0, @Nullable final IBeeGenome p1, final float p2);
    
    float getProductionModifier(final IBeeGenome p0, final float p1);
    
    float getFloweringModifier(final IBeeGenome p0, final float p1);
    
    float getGeneticDecay(final IBeeGenome p0, final float p1);
    
    boolean isSealed();
    
    boolean isSelfLighted();
    
    boolean isSunlightSimulated();
    
    boolean isHellish();
}
