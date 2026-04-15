// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.genetics;

import forestry.api.arboriculture.EnumForestryWoodType;
import forestry.api.arboriculture.EnumVanillaWoodType;
import forestry.api.arboriculture.IWoodProvider;
import forestry.api.arboriculture.IWoodType;

@Deprecated
public class WoodProviderFactory
{
    public static IWoodProvider create(final IWoodType woodType) {
        if (woodType instanceof EnumVanillaWoodType) {
            return new WoodProviderVanilla((EnumVanillaWoodType)woodType);
        }
        if (woodType instanceof EnumForestryWoodType) {
            return new WoodProvider((EnumForestryWoodType)woodType);
        }
        throw new IllegalArgumentException("Unknown wood type: " + woodType);
    }
}
