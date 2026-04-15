// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.genetics;

import forestry.apiculture.ModuleApiculture;
import forestry.api.genetics.IIndividual;
import net.minecraftforge.common.EnumPlantType;
import forestry.api.arboriculture.ITree;
import forestry.api.genetics.ICheckPollinatable;

public class CheckPollinatableTree implements ICheckPollinatable
{
    private final ITree tree;
    
    public CheckPollinatableTree(final ITree tree) {
        this.tree = tree;
    }
    
    @Override
    public EnumPlantType getPlantType() {
        return this.tree.getGenome().getPrimary().getPlantType();
    }
    
    @Override
    public ITree getPollen() {
        return this.tree;
    }
    
    @Override
    public boolean canMateWith(final IIndividual pollen) {
        return pollen instanceof ITree && this.tree.getMate() == null && (ModuleApiculture.doSelfPollination || !this.tree.isGeneticEqual(pollen));
    }
    
    @Override
    public boolean isPollinated() {
        return this.tree.getMate() != null;
    }
}
