// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.item;

import com.google.common.base.Preconditions;
import binnie.core.api.genetics.IBreedingSystem;
import binnie.core.util.I18N;
import binnie.core.Binnie;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IChromosome;
import forestry.api.genetics.IChromosomeType;
import binnie.genetics.genetics.IGeneItem;
import java.util.Iterator;
import binnie.core.genetics.Gene;
import forestry.api.genetics.IIndividual;
import forestry.api.genetics.AlleleManager;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import javax.annotation.Nullable;
import forestry.api.genetics.ISpeciesRoot;
import binnie.genetics.genetics.GeneArrayItem;
import net.minecraft.item.Item;
import binnie.genetics.modules.ModuleCore;
import net.minecraft.item.ItemStack;
import binnie.core.api.genetics.IGene;
import binnie.genetics.api.IItemSerum;

public class ItemSerumArray extends ItemGene implements IItemSerum
{
    public ItemSerumArray() {
        super("serum_array");
        this.func_77656_e(16);
    }
    
    public static ItemStack create(final IGene gene) {
        final ItemStack item = new ItemStack((Item)ModuleCore.itemSerumArray);
        item.func_77964_b(item.func_77958_k());
        final GeneArrayItem seq = new GeneArrayItem(gene);
        seq.writeToItem(item);
        return item;
    }
    
    @Override
    public int getCharges(final ItemStack stack) {
        return stack.func_77958_k() - stack.func_77952_i();
    }
    
    public int getMaxCharges(final ItemStack stack) {
        return stack.func_77958_k();
    }
    
    @Override
    public IGene[] getGenes(final ItemStack stack) {
        final GeneArrayItem geneItem = this.getGeneItem(stack);
        if (geneItem != null) {
            return geneItem.getGenes().toArray(new IGene[0]);
        }
        return new IGene[0];
    }
    
    @Nullable
    public ISpeciesRoot getSpeciesRoot(final ItemStack stack) {
        final GeneArrayItem geneItem = this.getGeneItem(stack);
        if (geneItem != null) {
            return geneItem.getSpeciesRoot();
        }
        return null;
    }
    
    @Nullable
    @Override
    public IGene getGene(final ItemStack stack, final int chromosome) {
        final GeneArrayItem geneItem = this.getGeneItem(stack);
        if (geneItem != null) {
            return geneItem.getGene(chromosome);
        }
        return null;
    }
    
    @Override
    public GeneArrayItem getGeneItem(final ItemStack itemStack) {
        return new GeneArrayItem(itemStack);
    }
    
    @Override
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            for (final ISpeciesRoot root : AlleleManager.alleleRegistry.getSpeciesRoot().values()) {
                for (final IIndividual template : root.getIndividualTemplates()) {
                    if (template.getGenome().getPrimary().isSecret()) {
                        continue;
                    }
                    final IGeneItem geneItem = new GeneArrayItem();
                    for (final IChromosomeType type : root.getKaryotype()) {
                        final IChromosome chromosome = template.getGenome().getChromosomes()[type.ordinal()];
                        if (chromosome != null) {
                            final IAllele active = chromosome.getActiveAllele();
                            geneItem.addGene(new Gene(active, type, root));
                        }
                    }
                    final ItemStack array = new ItemStack((Item)this);
                    geneItem.writeToItem(array);
                    items.add((Object)array);
                }
            }
        }
    }
    
    @Override
    public String func_77653_i(final ItemStack itemstack) {
        final GeneArrayItem geneItem = this.getGeneItem(itemstack);
        if (geneItem != null) {
            final ISpeciesRoot speciesRoot = geneItem.getSpeciesRoot();
            if (speciesRoot != null) {
                final IBreedingSystem system = Binnie.GENETICS.getSystem(speciesRoot);
                return system.getDescriptor() + ' ' + I18N.localise("genetics.item.gene.serum.array");
            }
        }
        return I18N.localise("genetics.item.gene.serum.array.corrupted");
    }
    
    @Override
    public ItemStack addGene(final ItemStack stack, final IGene gene) {
        final IGeneItem geneItem = this.getGeneItem(stack);
        Preconditions.checkNotNull((Object)geneItem, (Object)"Cannot add gene to itemStack that is not a valid serum array.");
        geneItem.addGene(gene);
        geneItem.writeToItem(stack);
        return stack;
    }
}
