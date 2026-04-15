// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture;

import forestry.api.apiculture.IBeeGenome;
import forestry.api.apiculture.DefaultBeeModifier;

public class AlvearyBeeModifier extends DefaultBeeModifier
{
    @Override
    public float getTerritoryModifier(final IBeeGenome genome, final float currentModifier) {
        return 2.0f;
    }
}
