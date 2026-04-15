// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.integration.jei.isolator;

import net.minecraft.item.ItemStack;
import forestry.api.genetics.IIndividual;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IChromosomeType;
import java.util.Iterator;
import java.util.Collection;
import binnie.core.api.genetics.IGene;
import binnie.genetics.item.ItemSequence;
import binnie.core.genetics.Gene;
import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.AlleleManager;
import java.util.ArrayList;
import java.util.List;

public class IsolatorRecipeMaker
{
    public static List<IsolatorRecipeWrapper> create() {
        final List<IsolatorRecipeWrapper> recipes = new ArrayList<IsolatorRecipeWrapper>();
        final Collection<ISpeciesRoot> roots = AlleleManager.alleleRegistry.getSpeciesRoot().values();
        for (final ISpeciesRoot root : roots) {
            final ISpeciesType[] speciesTypes = (ISpeciesType[])root.getIconType().getClass().getEnumConstants();
            final IChromosomeType speciesChromosomeType = root.getSpeciesChromosomeType();
            final IAllele[] defaultTemplate = root.getDefaultTemplate();
            final IIndividual individual = root.templateAsIndividual(defaultTemplate);
            for (final ISpeciesType speciesType : speciesTypes) {
                final ItemStack memberStack = root.getMemberStack(individual, speciesType);
                memberStack.func_77964_b(32767);
                final IAllele species = defaultTemplate[speciesChromosomeType.ordinal()];
                final ItemStack filledSequence = ItemSequence.create(new Gene(species, speciesChromosomeType, root), false);
                final IsolatorRecipeWrapper recipeWrapper = new IsolatorRecipeWrapper(memberStack, filledSequence);
                recipes.add(recipeWrapper);
            }
        }
        return recipes;
    }
}
