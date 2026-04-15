// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.genetics;

import forestry.lepidopterology.genetics.alleles.AlleleButterflySpecies;
import forestry.api.lepidopterology.IAlleleButterflySpeciesBuilder;
import java.awt.Color;
import forestry.api.genetics.IClassification;
import forestry.api.lepidopterology.IButterflyFactory;

public class ButterflyFactory implements IButterflyFactory
{
    @Override
    public IAlleleButterflySpeciesBuilder createSpecies(final String uid, final String unlocalizedName, final String authority, final String unlocalizedDescription, final String modID, final String texturePath, final boolean isDominant, final IClassification branch, final String binomial, final Color serumColour) {
        return new AlleleButterflySpecies(uid, unlocalizedName, authority, unlocalizedDescription, modID, texturePath, isDominant, branch, binomial, serumColour);
    }
}
