// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture;

import javax.annotation.Nullable;
import forestry.api.apiculture.IBeeGenome;
import forestry.api.apiculture.DefaultBeeModifier;

public class BeehouseBeeModifier extends DefaultBeeModifier
{
    @Override
    public float getProductionModifier(final IBeeGenome genome, final float currentModifier) {
        return 0.25f;
    }
    
    @Override
    public float getMutationModifier(final IBeeGenome genome, final IBeeGenome mate, final float currentModifier) {
        return 0.0f;
    }
    
    @Override
    public float getLifespanModifier(final IBeeGenome genome, @Nullable final IBeeGenome mate, final float currentModifier) {
        return 3.0f;
    }
    
    @Override
    public float getFloweringModifier(final IBeeGenome genome, final float currentModifier) {
        return 3.0f;
    }
    
    @Override
    public float getGeneticDecay(final IBeeGenome genome, final float currentModifier) {
        return 0.0f;
    }
}
