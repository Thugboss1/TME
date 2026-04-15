// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.item;

import com.google.common.base.Preconditions;
import binnie.core.api.genetics.IBreedingSystem;
import binnie.core.util.I18N;
import javax.annotation.Nullable;
import binnie.genetics.genetics.IGeneItem;
import java.util.Iterator;
import binnie.core.genetics.Gene;
import forestry.api.genetics.IAllele;
import java.util.List;
import forestry.api.genetics.IChromosomeType;
import java.util.Map;
import binnie.core.Binnie;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.AlleleManager;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import binnie.genetics.genetics.GeneItem;
import net.minecraft.item.Item;
import binnie.genetics.modules.ModuleCore;
import net.minecraft.item.ItemStack;
import binnie.core.api.genetics.IGene;
import binnie.genetics.api.IItemSerum;

public class ItemSerum extends ItemGene implements IItemSerum
{
    public ItemSerum() {
        super("serum");
        this.func_77656_e(16);
    }
    
    public static ItemStack create(final IGene gene) {
        final ItemStack item = new ItemStack((Item)ModuleCore.itemSerum);
        item.func_77964_b(item.func_77958_k());
        final GeneItem seq = new GeneItem(gene);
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
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            for (final ISpeciesRoot root : AlleleManager.alleleRegistry.getSpeciesRoot().values()) {
                final Map<IChromosomeType, List<IAllele>> chromosomeMap = Binnie.GENETICS.getChromosomeMap(root);
                if (chromosomeMap != null) {
                    for (final Map.Entry<IChromosomeType, List<IAllele>> entry : chromosomeMap.entrySet()) {
                        final IChromosomeType chromosome = entry.getKey();
                        for (final IAllele allele : entry.getValue()) {
                            final Gene gene = Gene.create(allele, chromosome, root);
                            final IGeneItem geneItem = new GeneItem(gene);
                            final ItemStack stack = new ItemStack((Item)this);
                            geneItem.writeToItem(stack);
                            items.add((Object)stack);
                        }
                    }
                }
            }
        }
    }
    
    @Override
    public IGene[] getGenes(final ItemStack stack) {
        final GeneItem geneItem = this.getGeneItem(stack);
        if (geneItem == null) {
            return new IGene[0];
        }
        return new IGene[] { geneItem.getGene() };
    }
    
    public ISpeciesRoot getSpeciesRoot(final ItemStack stack) {
        final GeneItem geneItem = this.getGeneItem(stack);
        if (geneItem == null) {
            return null;
        }
        return geneItem.getSpeciesRoot();
    }
    
    @Override
    public IGene getGene(final ItemStack stack, final int chromosome) {
        final GeneItem geneItem = this.getGeneItem(stack);
        if (geneItem == null) {
            return null;
        }
        return geneItem.getGene();
    }
    
    @Nullable
    @Override
    public GeneItem getGeneItem(final ItemStack itemStack) {
        return GeneItem.create(itemStack);
    }
    
    @Override
    public String func_77653_i(final ItemStack itemstack) {
        final GeneItem gene = this.getGeneItem(itemstack);
        if (gene != null && gene.getSpeciesRoot() != null) {
            final IBreedingSystem system = Binnie.GENETICS.getSystem(gene.getSpeciesRoot());
            return system.getDescriptor() + ' ' + I18N.localise("genetics.item.gene.serum");
        }
        return I18N.localise("genetics.item.gene.serum.corrupted");
    }
    
    @Override
    public ItemStack addGene(final ItemStack stack, final IGene gene) {
        final IGeneItem geneI = this.getGeneItem(stack);
        Preconditions.checkNotNull((Object)geneI, (Object)"Cannot add gene to itemStack that is not a valid serum.");
        geneI.addGene(gene);
        geneI.writeToItem(stack);
        return stack;
    }
}
