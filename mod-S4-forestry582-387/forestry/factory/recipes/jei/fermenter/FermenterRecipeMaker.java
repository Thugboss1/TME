// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes.jei.fermenter;

import forestry.api.recipes.IVariableFermentable;
import net.minecraft.util.NonNullList;
import java.util.Iterator;
import forestry.core.utils.Log;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;
import forestry.api.recipes.IFermenterRecipe;
import forestry.api.recipes.RecipeManagers;
import java.util.ArrayList;
import java.util.List;
import mezz.jei.api.recipe.IStackHelper;

public class FermenterRecipeMaker
{
    private FermenterRecipeMaker() {
    }
    
    public static List<FermenterRecipeWrapper> getFermenterRecipes(final IStackHelper stackHelper) {
        final List<FermenterRecipeWrapper> recipes = new ArrayList<FermenterRecipeWrapper>();
        for (final IFermenterRecipe recipe : RecipeManagers.fermenterManager.recipes()) {
            if (!recipe.getResource().func_190926_b()) {
                addWrapperToList(stackHelper, recipe, recipe.getResource(), recipes);
            }
            else if (recipe.getResourceOreName() != null) {
                final NonNullList<ItemStack> itemStacks = (NonNullList<ItemStack>)OreDictionary.getOres(recipe.getResourceOreName());
                if (itemStacks.isEmpty()) {
                    continue;
                }
                for (final ItemStack resource : itemStacks) {
                    addWrapperToList(stackHelper, recipe, resource, recipes);
                }
            }
            else {
                Log.error("Empty resource for recipe", new Object[0]);
            }
        }
        return recipes;
    }
    
    private static void addWrapperToList(final IStackHelper stackHelper, final IFermenterRecipe recipe, final ItemStack resource, final List<FermenterRecipeWrapper> recipes) {
        if (resource.func_77973_b() instanceof IVariableFermentable) {
            for (final ItemStack stack : stackHelper.getSubtypes(resource)) {
                recipes.add(new FermenterRecipeWrapper(recipe, stack));
            }
        }
        else {
            recipes.add(new FermenterRecipeWrapper(recipe, resource));
        }
    }
}
