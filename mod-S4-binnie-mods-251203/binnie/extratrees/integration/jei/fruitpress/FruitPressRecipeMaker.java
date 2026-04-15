// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.integration.jei.fruitpress;

import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import java.util.Collection;
import binnie.extratrees.api.recipes.IFruitPressRecipe;
import binnie.extratrees.api.recipes.ExtraTreesRecipeManager;
import java.util.ArrayList;
import java.util.List;

public class FruitPressRecipeMaker
{
    public static List<FruitPressRecipeWrapper> create() {
        final List<FruitPressRecipeWrapper> recipes = new ArrayList<FruitPressRecipeWrapper>();
        if (ExtraTreesRecipeManager.fruitPressManager == null) {
            return recipes;
        }
        final Collection<IFruitPressRecipe> fruitPressRecipes = ExtraTreesRecipeManager.fruitPressManager.recipes();
        for (final IFruitPressRecipe recipe : fruitPressRecipes) {
            final ItemStack fruit = recipe.getInput();
            final FluidStack juice = recipe.getOutput();
            recipes.add(new FruitPressRecipeWrapper(fruit, juice));
        }
        return recipes;
    }
}
