// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.genetics;

import forestry.api.genetics.IAlleleSpecies;
import forestry.api.lepidopterology.IButterfly;
import forestry.api.genetics.IIndividual;
import forestry.api.lepidopterology.ButterflyManager;
import forestry.api.genetics.IBreedingTracker;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.lepidopterology.ILepidopteristTracker;
import forestry.core.genetics.BreedingTracker;

public class LepidopteristTracker extends BreedingTracker implements ILepidopteristTracker
{
    public LepidopteristTracker(final String s) {
        super(s, "NORMAL");
    }
    
    @Override
    protected IBreedingTracker getBreedingTracker(final EntityPlayer player) {
        return ButterflyManager.butterflyRoot.getBreedingTracker(player.field_70170_p, player.func_146103_bH());
    }
    
    @Override
    protected String speciesRootUID() {
        return "rootButterflies";
    }
    
    public void registerPickup(final IIndividual individual) {
    }
    
    @Override
    public void registerCatch(final IButterfly butterfly) {
        this.registerSpecies(butterfly.getGenome().getPrimary());
        this.registerSpecies(butterfly.getGenome().getSecondary());
    }
}
