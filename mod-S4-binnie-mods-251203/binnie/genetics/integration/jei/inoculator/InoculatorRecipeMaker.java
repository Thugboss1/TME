// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.integration.jei.inoculator;

import net.minecraft.item.ItemStack;
import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.IIndividual;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IChromosomeType;
import forestry.api.genetics.ISpeciesRoot;
import java.util.Iterator;
import binnie.genetics.genetics.Engineering;
import binnie.genetics.item.ItemSerumArray;
import binnie.core.api.genetics.IGene;
import binnie.genetics.item.ItemSerum;
import binnie.core.genetics.Gene;
import binnie.core.api.genetics.IBreedingSystem;
import binnie.core.Binnie;
import java.util.ArrayList;
import java.util.List;

public class InoculatorRecipeMaker
{
    public static List<InoculatorRecipeWrapper> create() {
        final List<InoculatorRecipeWrapper> recipes = new ArrayList<InoculatorRecipeWrapper>();
        for (final IBreedingSystem system : Binnie.GENETICS.getActiveSystems()) {
            final ISpeciesRoot root = system.getSpeciesRoot();
            final IChromosomeType speciesChromosomeType = root.getSpeciesChromosomeType();
            final IAllele[] defaultTemplate = root.getDefaultTemplate();
            final IIndividual individual = root.templateAsIndividual(defaultTemplate);
            for (final ISpeciesType speciesType : system.getActiveTypes()) {
                if (system.isDNAManipulable(speciesType)) {
                    final ItemStack memberStack = root.getMemberStack(individual, speciesType);
                    memberStack.func_77964_b(32767);
                    final IAllele species = defaultTemplate[speciesChromosomeType.ordinal()];
                    final ItemStack serum = ItemSerum.create(new Gene(species, speciesChromosomeType, root));
                    serum.func_77964_b(0);
                    recipes.add(new InoculatorRecipeWrapper(serum, memberStack));
                    recipes.add(new SplicerRecipeWrapper(serum, memberStack));
                    final ItemStack serumArray = ItemSerumArray.create(new Gene(species, speciesChromosomeType, root));
                    serumArray.func_77964_b(0);
                    for (final IChromosomeType chromosomeType : root.getKaryotype()) {
                        if (chromosomeType != speciesChromosomeType) {
                            final IAllele allele = defaultTemplate[chromosomeType.ordinal()];
                            Engineering.addGene(serumArray, new Gene(allele, chromosomeType, root));
                        }
                    }
                    recipes.add(new InoculatorRecipeWrapper(serumArray, memberStack));
                    recipes.add(new SplicerRecipeWrapper(serumArray, memberStack));
                }
            }
        }
        return recipes;
    }
}
