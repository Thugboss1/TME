// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics;

import forestry.apiculture.genetics.alleles.AlleleBeeSpecies;
import com.google.common.base.Preconditions;
import forestry.api.apiculture.IAlleleBeeSpeciesBuilder;
import forestry.api.genetics.IClassification;
import forestry.api.apiculture.IBeeFactory;

public class BeeFactory implements IBeeFactory
{
    @Override
    public IAlleleBeeSpeciesBuilder createSpecies(final String modId, final String uid, final boolean dominant, final String authority, final String unlocalizedName, final String unlocalizedDescription, final IClassification branch, final String binomial, final int primaryColor, final int secondaryColor) {
        Preconditions.checkNotNull((Object)uid);
        Preconditions.checkNotNull((Object)authority);
        Preconditions.checkNotNull((Object)unlocalizedName);
        Preconditions.checkNotNull((Object)unlocalizedDescription);
        Preconditions.checkNotNull((Object)branch);
        return new AlleleBeeSpecies(modId, uid, unlocalizedName, authority, unlocalizedDescription, dominant, branch, binomial, primaryColor, secondaryColor);
    }
    
    @Override
    public IClassification createBranch(final String uid, final String scientific) {
        return new BranchBees(uid, scientific);
    }
    
    @Deprecated
    @Override
    public IAlleleBeeSpeciesBuilder createSpecies(final String uid, final boolean dominant, final String authority, final String unlocalizedName, final String unlocalizedDescription, final IClassification branch, final String binomial, final int primaryColor, final int secondaryColor) {
        return this.createSpecies("forestry", uid, dominant, authority, unlocalizedName, unlocalizedDescription, branch, binomial, primaryColor, secondaryColor);
    }
}
