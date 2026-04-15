// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.apiculture;

import javax.annotation.Nullable;

public class DefaultBeeModifier implements IBeeModifier
{
    @Override
    public float getTerritoryModifier(final IBeeGenome genome, final float currentModifier) {
        return 1.0f;
    }
    
    @Override
    public float getMutationModifier(final IBeeGenome genome, final IBeeGenome mate, final float currentModifier) {
        return 1.0f;
    }
    
    @Override
    public float getLifespanModifier(final IBeeGenome genome, @Nullable final IBeeGenome mate, final float currentModifier) {
        return 1.0f;
    }
    
    @Override
    public float getProductionModifier(final IBeeGenome genome, final float currentModifier) {
        return 1.0f;
    }
    
    @Override
    public float getFloweringModifier(final IBeeGenome genome, final float currentModifier) {
        return 1.0f;
    }
    
    @Override
    public float getGeneticDecay(final IBeeGenome genome, final float currentModifier) {
        return 1.0f;
    }
    
    @Override
    public boolean isSealed() {
        return false;
    }
    
    @Override
    public boolean isSelfLighted() {
        return false;
    }
    
    @Override
    public boolean isSunlightSimulated() {
        return false;
    }
    
    @Override
    public boolean isHellish() {
        return false;
    }
}
