// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.integration.jei.genepool;

import net.minecraft.item.ItemStack;
import forestry.api.genetics.IIndividual;
import forestry.api.genetics.IAllele;
import java.util.Iterator;
import java.util.Collection;
import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.AlleleManager;
import java.util.ArrayList;
import java.util.List;

public class GenepoolRecipeMaker
{
    public static List<GenepoolRecipeWrapper> create() {
        final List<GenepoolRecipeWrapper> recipes = new ArrayList<GenepoolRecipeWrapper>();
        final Collection<ISpeciesRoot> roots = AlleleManager.alleleRegistry.getSpeciesRoot().values();
        for (final ISpeciesRoot root : roots) {
            final ISpeciesType[] speciesTypes = (ISpeciesType[])root.getIconType().getClass().getEnumConstants();
            final IAllele[] defaultTemplate = root.getDefaultTemplate();
            final IIndividual individual = root.templateAsIndividual(defaultTemplate);
            for (final ISpeciesType speciesType : speciesTypes) {
                final ItemStack memberStack = root.getMemberStack(individual, speciesType);
                memberStack.func_77964_b(32767);
                final GenepoolRecipeWrapper recipeWrapper = new GenepoolRecipeWrapper(memberStack);
                recipes.add(recipeWrapper);
            }
        }
        return recipes;
    }
}
