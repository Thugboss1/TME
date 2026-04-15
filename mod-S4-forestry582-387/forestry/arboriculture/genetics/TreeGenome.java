// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.genetics;

import forestry.api.genetics.IAllele;
import forestry.api.arboriculture.IAlleleLeafEffect;
import forestry.api.genetics.IAlleleBoolean;
import forestry.api.genetics.IAlleleInteger;
import forestry.api.genetics.IAlleleFloat;
import forestry.api.arboriculture.IAlleleFruit;
import forestry.api.arboriculture.IFruitProvider;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.genetics.IChromosomeType;
import forestry.api.arboriculture.EnumTreeChromosome;
import forestry.api.genetics.ISpeciesRoot;
import com.google.common.base.Preconditions;
import forestry.api.arboriculture.TreeManager;
import forestry.api.arboriculture.IAlleleTreeSpecies;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import forestry.api.genetics.IChromosome;
import javax.annotation.Nullable;
import forestry.api.arboriculture.ITreeGenome;
import forestry.core.genetics.Genome;

public class TreeGenome extends Genome implements ITreeGenome
{
    @Nullable
    private Boolean matchesTemplateCached;
    
    public TreeGenome(final IChromosome[] chromosomes) {
        super(chromosomes);
    }
    
    public TreeGenome(final NBTTagCompound nbttagcompound) {
        super(nbttagcompound);
    }
    
    public static IAlleleTreeSpecies getSpecies(final ItemStack itemStack) {
        Preconditions.checkArgument(TreeManager.treeRoot.isMember(itemStack), (Object)"ItemStack must be a tree");
        final IAlleleSpecies species = Genome.getSpeciesDirectly(TreeManager.treeRoot, itemStack);
        if (species instanceof IAlleleTreeSpecies) {
            return (IAlleleTreeSpecies)species;
        }
        return (IAlleleTreeSpecies)Genome.getActiveAllele(itemStack, EnumTreeChromosome.SPECIES, TreeManager.treeRoot);
    }
    
    @Override
    public IAlleleTreeSpecies getPrimary() {
        return (IAlleleTreeSpecies)this.getActiveAllele(EnumTreeChromosome.SPECIES);
    }
    
    @Override
    public IAlleleTreeSpecies getSecondary() {
        return (IAlleleTreeSpecies)this.getInactiveAllele(EnumTreeChromosome.SPECIES);
    }
    
    @Override
    public IFruitProvider getFruitProvider() {
        return ((IAlleleFruit)this.getActiveAllele(EnumTreeChromosome.FRUITS)).getProvider();
    }
    
    @Override
    public float getHeight() {
        return ((IAlleleFloat)this.getActiveAllele(EnumTreeChromosome.HEIGHT)).getValue();
    }
    
    @Override
    public float getFertility() {
        return ((IAlleleFloat)this.getActiveAllele(EnumTreeChromosome.FERTILITY)).getValue();
    }
    
    @Override
    public float getYield() {
        return ((IAlleleFloat)this.getActiveAllele(EnumTreeChromosome.YIELD)).getValue();
    }
    
    @Override
    public float getSappiness() {
        return ((IAlleleFloat)this.getActiveAllele(EnumTreeChromosome.SAPPINESS)).getValue();
    }
    
    @Override
    public int getMaturationTime() {
        return ((IAlleleInteger)this.getActiveAllele(EnumTreeChromosome.MATURATION)).getValue();
    }
    
    @Override
    public int getGirth() {
        return ((IAlleleInteger)this.getActiveAllele(EnumTreeChromosome.GIRTH)).getValue();
    }
    
    @Override
    public boolean getFireproof() {
        return ((IAlleleBoolean)this.getActiveAllele(EnumTreeChromosome.FIREPROOF)).getValue();
    }
    
    @Override
    public IAlleleLeafEffect getEffect() {
        return (IAlleleLeafEffect)this.getActiveAllele(EnumTreeChromosome.EFFECT);
    }
    
    @Override
    public ItemStack getDecorativeLeaves() {
        return this.getPrimary().getLeafProvider().getDecorativeLeaves();
    }
    
    @Override
    public ISpeciesRoot getSpeciesRoot() {
        return TreeManager.treeRoot;
    }
    
    @Override
    public boolean matchesTemplateGenome() {
        if (this.matchesTemplateCached == null) {
            this.matchesTemplateCached = this.calculateMatchesTemplateGenome();
        }
        return this.matchesTemplateCached;
    }
    
    private boolean calculateMatchesTemplateGenome() {
        final IAlleleTreeSpecies primary = this.getPrimary();
        final IAllele[] template = this.getSpeciesRoot().getTemplate(primary);
        final IChromosome[] chromosomes = this.getChromosomes();
        for (int i = 0; i < chromosomes.length; ++i) {
            final IChromosome chromosome = chromosomes[i];
            final String templateUid = template[i].getUID();
            final IAllele primaryAllele = chromosome.getPrimaryAllele();
            if (!primaryAllele.getUID().equals(templateUid)) {
                return false;
            }
            final IAllele secondaryAllele = chromosome.getSecondaryAllele();
            if (!secondaryAllele.getUID().equals(templateUid)) {
                return false;
            }
        }
        return true;
    }
}
