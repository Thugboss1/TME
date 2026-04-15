// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.item;

import forestry.api.lepidopterology.ButterflyManager;
import forestry.api.lepidopterology.EnumButterflyChromosome;
import forestry.api.lepidopterology.IAlleleButterflySpecies;
import forestry.api.arboriculture.TreeManager;
import forestry.api.arboriculture.EnumTreeChromosome;
import forestry.api.arboriculture.IAlleleTreeSpecies;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.IChromosomeType;
import forestry.api.genetics.IAllele;
import binnie.core.genetics.Gene;
import forestry.api.apiculture.BeeManager;
import forestry.api.apiculture.EnumBeeChromosome;
import com.google.common.base.Preconditions;
import forestry.api.genetics.AlleleManager;
import forestry.api.apiculture.IAlleleBeeSpecies;
import forestry.api.core.ForestryAPI;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.ModId;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import binnie.core.util.I18N;
import binnie.genetics.genetics.GeneItem;
import binnie.genetics.genetics.SequencerItem;
import net.minecraft.item.Item;
import binnie.genetics.modules.ModuleCore;
import net.minecraft.item.ItemStack;
import binnie.core.api.genetics.IGene;
import binnie.genetics.CreativeTabGenetics;
import binnie.genetics.api.IItemChargeable;
import binnie.core.api.genetics.IItemAnalysable;
import binnie.core.item.ItemCore;

public class ItemSequence extends ItemCore implements IItemAnalysable, IItemChargeable
{
    public ItemSequence() {
        super("sequence");
        this.func_77625_d(1);
        this.func_77656_e(5);
        this.func_77637_a(CreativeTabGenetics.INSTANCE);
    }
    
    public static ItemStack create(final IGene gene) {
        return create(gene, false);
    }
    
    public static ItemStack create(final IGene gene, final boolean sequenced) {
        final ItemStack item = new ItemStack((Item)ModuleCore.itemSequencer);
        item.func_77964_b(sequenced ? 0 : item.func_77958_k());
        final SequencerItem seq = new SequencerItem(gene);
        seq.writeToItem(item);
        return item;
    }
    
    public String func_77653_i(final ItemStack itemstack) {
        final GeneItem gene = GeneItem.create(itemstack);
        if (gene == null) {
            return I18N.localise("genetics.item.sequence.corrupted.name");
        }
        return gene.getBreedingSystem().getDescriptor() + ' ' + I18N.localise("genetics.item.sequence.name");
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack itemStack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        tooltip.add(I18N.localise("genetics.item.sequence." + (5 - itemStack.func_77952_i() % 6)));
        final SequencerItem gene = SequencerItem.create(itemStack);
        if (gene != null) {
            if (gene.isAnalysed()) {
                gene.getInfo(tooltip);
            }
            else {
                tooltip.add('<' + I18N.localise(ModId.GENETICS, "item.sequence.unknown", new Object[0]) + '>');
            }
            final int seq = gene.getSequenced();
            if (seq == 0) {
                tooltip.add(I18N.localise(ModId.GENETICS, "item.sequence.unsequenced", new Object[0]));
            }
            else if (seq < 100) {
                tooltip.add(I18N.localise(ModId.GENETICS, "item.sequence.partially", I18N.getPercentFormat().format(seq / 100.0)));
            }
            else {
                tooltip.add(I18N.localise(ModId.GENETICS, "item.sequence.sequenced", new Object[0]));
            }
        }
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            if (ForestryAPI.moduleManager.isModuleEnabled("forestry", "apiculture")) {
                final IAlleleBeeSpecies species = (IAlleleBeeSpecies)AlleleManager.alleleRegistry.getAllele("forestry.speciesMeadows");
                Preconditions.checkNotNull((Object)species);
                items.add((Object)create(new Gene((IAllele)species, (IChromosomeType)EnumBeeChromosome.SPECIES, (ISpeciesRoot)BeeManager.beeRoot), false));
            }
            else if (ForestryAPI.moduleManager.isModuleEnabled("forestry", "arboriculture")) {
                final IAlleleTreeSpecies species2 = (IAlleleTreeSpecies)AlleleManager.alleleRegistry.getAllele("forestry.treeOak");
                Preconditions.checkNotNull((Object)species2);
                items.add((Object)create(new Gene((IAllele)species2, (IChromosomeType)EnumTreeChromosome.SPECIES, (ISpeciesRoot)TreeManager.treeRoot), false));
            }
            else if (ForestryAPI.moduleManager.isModuleEnabled("forestry", "lepidopterology")) {
                final IAlleleButterflySpecies species3 = (IAlleleButterflySpecies)AlleleManager.alleleRegistry.getAllele("forestry.lepiAurora");
                Preconditions.checkNotNull((Object)species3);
                items.add((Object)create(new Gene((IAllele)species3, (IChromosomeType)EnumButterflyChromosome.SPECIES, (ISpeciesRoot)ButterflyManager.butterflyRoot), false));
            }
        }
    }
    
    @Override
    public boolean isAnalysed(final ItemStack stack) {
        final SequencerItem seq = SequencerItem.create(stack);
        return seq != null && seq.isAnalysed();
    }
    
    @Override
    public ItemStack analyse(final ItemStack stack) {
        final SequencerItem seq = SequencerItem.create(stack);
        if (seq == null) {
            return stack;
        }
        seq.setAnalysed(true);
        seq.writeToItem(stack);
        return stack;
    }
    
    @Override
    public float getAnalyseTimeMult(final ItemStack stack) {
        return 1.0f;
    }
    
    @Override
    public int getCharges(final ItemStack stack) {
        return stack.func_77958_k() - stack.func_77952_i();
    }
    
    @Override
    public int getMaxCharges(final ItemStack stack) {
        return stack.func_77958_k();
    }
    
    @Override
    public ISpeciesRoot getSpeciesRoot(final ItemStack stack) {
        final SequencerItem seq = SequencerItem.create(stack);
        if (seq == null) {
            return null;
        }
        return seq.getSpeciesRoot();
    }
}
