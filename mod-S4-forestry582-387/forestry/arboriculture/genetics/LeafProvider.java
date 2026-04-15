// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.genetics;

import forestry.api.genetics.IAllele;
import forestry.arboriculture.ModuleArboriculture;
import forestry.api.arboriculture.EnumTreeChromosome;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import forestry.api.arboriculture.IAlleleTreeSpecies;
import forestry.api.arboriculture.ILeafProvider;

public class LeafProvider implements ILeafProvider
{
    @Nullable
    private IAlleleTreeSpecies treeSpecies;
    
    public LeafProvider() {
        this.treeSpecies = null;
    }
    
    @Override
    public void init(final IAlleleTreeSpecies treeSpecies) {
        this.treeSpecies = treeSpecies;
    }
    
    @Override
    public ItemStack getDecorativeLeaves() {
        IAllele allele = this.treeSpecies;
        if (allele == null) {
            allele = TreeDefinition.Oak.getTemplate()[EnumTreeChromosome.SPECIES.ordinal()];
        }
        return ModuleArboriculture.getBlocks().getDecorativeLeaves(allele.getUID());
    }
}
