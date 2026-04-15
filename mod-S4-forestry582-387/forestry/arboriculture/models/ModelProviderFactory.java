// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.models;

import forestry.api.arboriculture.EnumForestryWoodType;
import forestry.api.arboriculture.EnumVanillaWoodType;
import forestry.api.arboriculture.IGermlingModelProvider;
import forestry.api.arboriculture.ILeafSpriteProvider;
import forestry.api.arboriculture.IWoodType;

public class ModelProviderFactory
{
    public static IGermlingModelProvider create(final IWoodType woodType, final String modelUid, final ILeafSpriteProvider leafSpriteProvider) {
        if (woodType instanceof EnumVanillaWoodType) {
            return new ModelProviderGermlingVanilla((EnumVanillaWoodType)woodType, leafSpriteProvider);
        }
        if (woodType instanceof EnumForestryWoodType) {
            return new ModelProviderGermling(modelUid, leafSpriteProvider);
        }
        throw new IllegalArgumentException("Unknown wood type: " + woodType);
    }
}
