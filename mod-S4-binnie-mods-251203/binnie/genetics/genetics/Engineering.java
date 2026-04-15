// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.genetics;

import binnie.genetics.api.IItemChargeable;
import binnie.genetics.item.ItemSerumArray;
import javax.annotation.Nullable;
import binnie.genetics.item.ItemSerum;
import binnie.core.api.genetics.IGene;
import net.minecraft.item.Item;
import binnie.genetics.item.GeneticsItems;
import binnie.genetics.modules.ModuleCore;
import binnie.genetics.api.IItemSerum;
import net.minecraft.item.ItemStack;

public class Engineering
{
    public static boolean isGeneAcceptor(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return false;
        }
        final Item item = stack.func_77973_b();
        if (item instanceof IItemSerum) {
            return ((IItemSerum)item).getCharges(stack) == 0;
        }
        final int metadata = stack.func_77960_j();
        return item == ModuleCore.itemGenetics && (metadata == GeneticsItems.EMPTY_SERUM.ordinal() || metadata == GeneticsItems.EMPTY_GENOME.ordinal());
    }
    
    public static boolean canAcceptGene(final ItemStack stack, final IGene gene) {
        final Item item = stack.func_77973_b();
        if (item instanceof ItemSerum) {
            return true;
        }
        if (item instanceof IItemSerum) {
            return ((IItemSerum)item).getSpeciesRoot(stack) == gene.getSpeciesRoot();
        }
        return isGeneAcceptor(stack);
    }
    
    @Nullable
    public static IGene getGene(final ItemStack stack, final int chromosome) {
        final Item item = stack.func_77973_b();
        if (item instanceof IItemSerum) {
            return ((IItemSerum)item).getGene(stack, chromosome);
        }
        return null;
    }
    
    public static ItemStack addGene(final ItemStack stack, final IGene gene) {
        final Item item = stack.func_77973_b();
        final int metadata = stack.func_77960_j();
        if (item instanceof IItemSerum) {
            ((IItemSerum)item).addGene(stack, gene);
        }
        if (item == ModuleCore.itemGenetics) {
            if (metadata == GeneticsItems.EMPTY_SERUM.ordinal()) {
                return ItemSerum.create(gene);
            }
            if (metadata == GeneticsItems.EMPTY_GENOME.ordinal()) {
                return ItemSerumArray.create(gene);
            }
        }
        return stack;
    }
    
    public static IGene[] getGenes(final ItemStack serum) {
        if (!serum.func_190926_b()) {
            final Item item = serum.func_77973_b();
            if (item instanceof IItemSerum) {
                return ((IItemSerum)item).getGenes(serum);
            }
            if (item == ModuleCore.itemSequencer) {
                final SequencerItem sequencerItem = SequencerItem.create(serum);
                if (sequencerItem != null) {
                    return new IGene[] { sequencerItem.getGene() };
                }
            }
        }
        return new IGene[0];
    }
    
    public static int getCharges(final ItemStack serum) {
        return ((IItemChargeable)serum.func_77973_b()).getCharges(serum);
    }
}
