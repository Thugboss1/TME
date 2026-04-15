// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.integration.jei.distillery;

import net.minecraftforge.fluids.FluidStack;
import java.util.Iterator;
import binnie.extratrees.api.recipes.IDistilleryManager;
import binnie.extratrees.api.recipes.IDistilleryRecipe;
import binnie.extratrees.api.recipes.ExtraTreesRecipeManager;
import java.util.ArrayList;
import java.util.List;

public class DistilleryRecipeMaker
{
    public static List<DistilleryRecipeWrapper> create() {
        final List<DistilleryRecipeWrapper> recipes = new ArrayList<DistilleryRecipeWrapper>();
        final IDistilleryManager distilleryManager = ExtraTreesRecipeManager.distilleryManager;
        if (distilleryManager == null) {
            return recipes;
        }
        for (int level = 0; level < 3; ++level) {
            for (final IDistilleryRecipe recipe : distilleryManager.recipes(level)) {
                final FluidStack input = recipe.getInput();
                final FluidStack output = recipe.getOutput();
                recipes.add(new DistilleryRecipeWrapper(level, input, output));
            }
        }
        return recipes;
    }
}
