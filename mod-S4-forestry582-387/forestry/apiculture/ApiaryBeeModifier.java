// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture;

import forestry.api.apiculture.IBeeGenome;
import forestry.api.apiculture.DefaultBeeModifier;

public class ApiaryBeeModifier extends DefaultBeeModifier
{
    @Override
    public float getProductionModifier(final IBeeGenome genome, final float currentModifier) {
        return 0.1f;
    }
}
