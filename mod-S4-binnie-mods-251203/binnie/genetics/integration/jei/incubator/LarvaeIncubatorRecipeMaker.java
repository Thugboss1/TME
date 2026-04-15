// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.integration.jei.incubator;

import forestry.api.apiculture.IBee;
import java.util.Iterator;
import binnie.genetics.machine.incubator.IIncubatorRecipe;
import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.IIndividual;
import forestry.api.apiculture.EnumBeeType;
import forestry.api.apiculture.BeeManager;
import binnie.genetics.machine.incubator.IncubatorRecipe;
import net.minecraft.item.ItemStack;
import binnie.genetics.integration.jei.GeneticsJeiPlugin;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import binnie.genetics.machine.incubator.IncubatorRecipeLarvae;

public class LarvaeIncubatorRecipeMaker
{
    public static List<LarvaeIncubatorRecipeWrapper> create(@Nullable final IncubatorRecipeLarvae recipeLarvae) {
        if (recipeLarvae == null) {
            return Collections.emptyList();
        }
        final List<LarvaeIncubatorRecipeWrapper> recipes = new ArrayList<LarvaeIncubatorRecipeWrapper>();
        final ItemStack inputStack = recipeLarvae.getInputStack();
        final List<ItemStack> subtypes = GeneticsJeiPlugin.jeiHelpers.getStackHelper().getSubtypes(inputStack);
        for (final ItemStack larvae : subtypes) {
            final IncubatorRecipe recipe = new IncubatorRecipe(larvae, recipeLarvae.getInput(), recipeLarvae.getOutput(), recipeLarvae.getLossChance(), recipeLarvae.getChance());
            final IBee bee = BeeManager.beeRoot.getMember(larvae);
            if (bee != null) {
                final ItemStack drone = BeeManager.beeRoot.getMemberStack((IIndividual)bee, (ISpeciesType)EnumBeeType.DRONE);
                recipe.setOutputStack(drone);
                recipes.add(new LarvaeIncubatorRecipeWrapper(recipe));
            }
        }
        return recipes;
    }
}
