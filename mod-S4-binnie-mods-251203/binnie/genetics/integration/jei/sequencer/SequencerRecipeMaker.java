// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.integration.jei.sequencer;

import net.minecraft.item.ItemStack;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IChromosomeType;
import java.util.Iterator;
import java.util.Collection;
import binnie.core.api.genetics.IGene;
import binnie.genetics.item.ItemSequence;
import binnie.core.genetics.Gene;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.AlleleManager;
import java.util.ArrayList;
import java.util.List;

public class SequencerRecipeMaker
{
    public static List<SequencerRecipeWrapper> create() {
        final List<SequencerRecipeWrapper> recipes = new ArrayList<SequencerRecipeWrapper>();
        final Collection<ISpeciesRoot> roots = AlleleManager.alleleRegistry.getSpeciesRoot().values();
        for (final ISpeciesRoot root : roots) {
            final IChromosomeType speciesChromosomeType = root.getSpeciesChromosomeType();
            final IAllele[] defaultTemplate = root.getDefaultTemplate();
            final IAllele species = defaultTemplate[speciesChromosomeType.ordinal()];
            ItemStack filledSequence = ItemSequence.create(new Gene(species, speciesChromosomeType, root), false);
            recipes.add(new SequencerRecipeWrapper(filledSequence));
            filledSequence = filledSequence.func_77946_l();
            filledSequence.func_77964_b(0);
            recipes.add(new SequencerRecipeWrapper(filledSequence));
        }
        return recipes;
    }
}
