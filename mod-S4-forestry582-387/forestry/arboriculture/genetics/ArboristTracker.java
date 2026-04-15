// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.genetics;

import forestry.api.genetics.IIndividual;
import forestry.api.arboriculture.TreeManager;
import forestry.api.genetics.IBreedingTracker;
import net.minecraft.entity.player.EntityPlayer;
import forestry.arboriculture.ModuleArboriculture;
import forestry.api.arboriculture.IArboristTracker;
import forestry.core.genetics.BreedingTracker;

public class ArboristTracker extends BreedingTracker implements IArboristTracker
{
    public ArboristTracker(final String s) {
        super(s, ModuleArboriculture.treekeepingMode);
    }
    
    @Override
    protected IBreedingTracker getBreedingTracker(final EntityPlayer player) {
        return TreeManager.treeRoot.getBreedingTracker(player.field_70170_p, player.func_146103_bH());
    }
    
    @Override
    protected String speciesRootUID() {
        return "rootTrees";
    }
    
    public void registerPickup(final IIndividual individual) {
    }
}
