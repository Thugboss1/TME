// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.genetics;

import forestry.api.genetics.IAllele;
import binnie.extratrees.modules.ModuleWood;
import forestry.api.arboriculture.EnumTreeChromosome;
import forestry.arboriculture.genetics.TreeDefinition;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import forestry.api.arboriculture.IAlleleTreeSpecies;
import forestry.api.arboriculture.ILeafProvider;

public class ETLeafProvider implements ILeafProvider
{
    @Nullable
    private IAlleleTreeSpecies treeSpecies;
    
    public void init(final IAlleleTreeSpecies treeSpecies) {
        this.treeSpecies = treeSpecies;
    }
    
    public ItemStack getDecorativeLeaves() {
        IAllele species;
        if (this.treeSpecies == null) {
            species = TreeDefinition.Oak.getTemplate()[EnumTreeChromosome.SPECIES.ordinal()];
        }
        else {
            species = (IAllele)this.treeSpecies;
        }
        return ModuleWood.getDecorativeLeaves(species.getUID());
    }
}
