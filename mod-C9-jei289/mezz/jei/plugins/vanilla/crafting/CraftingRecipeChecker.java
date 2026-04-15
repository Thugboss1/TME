// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla.crafting;

import net.minecraftforge.oredict.OreIngredient;
import mezz.jei.util.ErrorUtil;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.ItemStack;
import mezz.jei.util.Log;
import mezz.jei.api.recipe.IRecipeWrapperFactory;
import mezz.jei.api.recipe.IRecipeWrapper;
import java.util.Iterator;
import mezz.jei.startup.StackHelper;
import java.util.ArrayList;
import net.minecraft.item.crafting.CraftingManager;
import mezz.jei.Internal;
import net.minecraft.item.crafting.ShapelessRecipes;
import net.minecraftforge.oredict.ShapelessOreRecipe;
import net.minecraft.item.crafting.ShapedRecipes;
import net.minecraftforge.oredict.ShapedOreRecipe;
import net.minecraft.item.crafting.IRecipe;
import java.util.List;
import mezz.jei.api.IJeiHelpers;

public final class CraftingRecipeChecker
{
    private CraftingRecipeChecker() {
    }
    
    public static List<IRecipe> getValidRecipes(final IJeiHelpers jeiHelpers) {
        IRecipe recipe = null;
        final CraftingRecipeValidator<ShapedOreRecipe> shapedOreRecipeValidator = new CraftingRecipeValidator<ShapedOreRecipe>(recipe -> new ShapedOreRecipeWrapper(jeiHelpers, recipe));
        final CraftingRecipeValidator<ShapedRecipes> shapedRecipesValidator = new CraftingRecipeValidator<ShapedRecipes>(recipe -> new ShapedRecipesWrapper(jeiHelpers, recipe));
        final CraftingRecipeValidator<ShapelessOreRecipe> shapelessOreRecipeValidator = new CraftingRecipeValidator<ShapelessOreRecipe>(recipe -> new ShapelessRecipeWrapper<Object>(jeiHelpers, recipe));
        final CraftingRecipeValidator<ShapelessRecipes> shapelessRecipesValidator = new CraftingRecipeValidator<ShapelessRecipes>(recipe -> new ShapelessRecipeWrapper<Object>(jeiHelpers, recipe));
        final StackHelper stackHelper = Internal.getStackHelper();
        final Iterator<IRecipe> recipeIterator = CraftingManager.field_193380_a.iterator();
        final List<IRecipe> validRecipes = new ArrayList<IRecipe>();
        while (recipeIterator.hasNext()) {
            recipe = recipeIterator.next();
            if (recipe instanceof ShapedOreRecipe) {
                if (!shapedOreRecipeValidator.isRecipeValid((ShapedOreRecipe)recipe, stackHelper)) {
                    continue;
                }
                validRecipes.add(recipe);
            }
            else if (recipe instanceof ShapedRecipes) {
                if (!shapedRecipesValidator.isRecipeValid((ShapedRecipes)recipe, stackHelper)) {
                    continue;
                }
                validRecipes.add(recipe);
            }
            else if (recipe instanceof ShapelessOreRecipe) {
                if (!shapelessOreRecipeValidator.isRecipeValid((ShapelessOreRecipe)recipe, stackHelper)) {
                    continue;
                }
                validRecipes.add(recipe);
            }
            else if (recipe instanceof ShapelessRecipes) {
                if (!shapelessRecipesValidator.isRecipeValid((ShapelessRecipes)recipe, stackHelper)) {
                    continue;
                }
                validRecipes.add(recipe);
            }
            else {
                validRecipes.add(recipe);
            }
        }
        return validRecipes;
    }
    
    private static final class CraftingRecipeValidator<T extends IRecipe>
    {
        private static final int INVALID_COUNT = -1;
        private static final int CANT_DISPLAY = -2;
        private final IRecipeWrapperFactory<T> recipeWrapperFactory;
        
        public CraftingRecipeValidator(final IRecipeWrapperFactory<T> recipeWrapperFactory) {
            this.recipeWrapperFactory = recipeWrapperFactory;
        }
        
        public boolean isRecipeValid(final T recipe, final StackHelper stackHelper) {
            final ItemStack recipeOutput = recipe.func_77571_b();
            if (recipeOutput == null || recipeOutput.func_190926_b()) {
                final String recipeInfo = this.getInfo(recipe);
                Log.get().error("Recipe has no output. {}", (Object)recipeInfo);
                return false;
            }
            final List<Ingredient> ingredients = (List<Ingredient>)recipe.func_192400_c();
            if (ingredients == null) {
                final String recipeInfo2 = this.getInfo(recipe);
                Log.get().error("Recipe has no input Ingredients. {}", (Object)recipeInfo2);
                return false;
            }
            final int inputCount = getInputCount(ingredients, stackHelper);
            if (inputCount == -2) {
                final String recipeInfo3 = this.getInfo(recipe);
                Log.get().warn("Recipe contains ingredients that can't be understood or displayed by JEI: {}", (Object)recipeInfo3);
                return false;
            }
            if (inputCount == -1) {
                return false;
            }
            if (inputCount > 9) {
                final String recipeInfo3 = this.getInfo(recipe);
                Log.get().error("Recipe has too many inputs. {}", (Object)recipeInfo3);
                return false;
            }
            if (inputCount == 0) {
                final String recipeInfo3 = this.getInfo(recipe);
                Log.get().error("Recipe has no inputs. {}", (Object)recipeInfo3);
                return false;
            }
            return true;
        }
        
        private String getInfo(final T recipe) {
            final IRecipeWrapper recipeWrapper = this.recipeWrapperFactory.getRecipeWrapper(recipe);
            return ErrorUtil.getInfoFromRecipe(recipe, recipeWrapper);
        }
        
        protected static int getInputCount(final List<Ingredient> ingredientList, final StackHelper stackHelper) {
            int inputCount = 0;
            for (final Ingredient ingredient : ingredientList) {
                final List<ItemStack> input = stackHelper.getMatchingStacks(ingredient);
                if (input == null) {
                    return -1;
                }
                if (ingredient instanceof OreIngredient && input.isEmpty()) {
                    return -1;
                }
                if (!ingredient.isSimple() && input.isEmpty()) {
                    return -2;
                }
                ++inputCount;
            }
            return inputCount;
        }
    }
}
