// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.genetics;

import forestry.arboriculture.models.SpriteProviderLeaves;
import java.awt.Color;
import forestry.api.arboriculture.EnumLeafType;
import forestry.api.arboriculture.ILeafProvider;
import forestry.arboriculture.genetics.alleles.AlleleTreeSpecies;
import forestry.api.arboriculture.IAlleleTreeSpeciesBuilder;
import forestry.api.arboriculture.ITreeGenerator;
import forestry.api.arboriculture.IWoodProvider;
import forestry.api.arboriculture.IGermlingModelProvider;
import forestry.api.arboriculture.ILeafSpriteProvider;
import forestry.api.genetics.IClassification;
import forestry.api.arboriculture.ITreeFactory;

public class TreeFactory implements ITreeFactory
{
    @Deprecated
    @Override
    public IAlleleTreeSpeciesBuilder createSpecies(final String uid, final String unlocalizedName, final String authority, final String unlocalizedDescription, final boolean dominant, final IClassification branch, final String binomial, final String modID, final ILeafSpriteProvider leafSpriteProvider, final IGermlingModelProvider germlingModelProvider, final IWoodProvider woodProvider, final ITreeGenerator generator) {
        return new AlleleTreeSpecies(uid, unlocalizedName, authority, unlocalizedDescription, dominant, branch, binomial, modID, leafSpriteProvider, germlingModelProvider, woodProvider, generator, null);
    }
    
    @Override
    public IAlleleTreeSpeciesBuilder createSpecies(final String uid, final String unlocalizedName, final String authority, final String unlocalizedDescription, final boolean dominant, final IClassification branch, final String binomial, final String modID, final ILeafSpriteProvider leafSpriteProvider, final IGermlingModelProvider germlingModelProvider, final IWoodProvider woodProvider, final ITreeGenerator generator, final ILeafProvider leafProvider) {
        return new AlleleTreeSpecies(uid, unlocalizedName, authority, unlocalizedDescription, dominant, branch, binomial, modID, leafSpriteProvider, germlingModelProvider, woodProvider, generator, leafProvider);
    }
    
    @Override
    public ILeafSpriteProvider getLeafIconProvider(final EnumLeafType enumLeafType, final Color color, final Color colorPollinated) {
        return new SpriteProviderLeaves(enumLeafType, color, colorPollinated);
    }
}
