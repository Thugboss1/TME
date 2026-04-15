// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.recipes;

import crafttweaker.api.item.IItemStack;
import crafttweaker.api.recipes.UnknownRecipe;
import net.minecraftforge.oredict.ShapelessOreRecipe;
import net.minecraftforge.oredict.ShapedOreRecipe;
import net.minecraft.item.crafting.ShapedRecipes;
import crafttweaker.api.recipes.IRecipeAction;
import crafttweaker.api.recipes.IRecipeFunction;
import net.minecraft.item.crafting.ShapelessRecipes;
import crafttweaker.api.recipes.ICraftingRecipe;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import crafttweaker.api.recipes.ShapedRecipe;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.util.NonNullList;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.ResourceLocation;
import crafttweaker.api.recipes.ShapelessRecipe;
import net.minecraft.item.ItemStack;
import crafttweaker.api.item.IIngredient;

@Deprecated
public class RecipeConverter
{
    public static final int TYPE_ADVANCED = 0;
    public static final int TYPE_ORE = 1;
    public static final int TYPE_BASIC = 2;
    
    private RecipeConverter() {
    }
    
    private static int getIngredientType(final IIngredient pattern) {
        final Object internal = pattern.getInternal();
        if (internal == null) {
            return 0;
        }
        if (internal instanceof ItemStack) {
            return 2;
        }
        return 1;
    }
    
    private static int getRecipeType(final IIngredient[] ingredients) {
        int type = 2;
        for (final IIngredient ingredient : ingredients) {
            type = Math.min(type, getIngredientType(ingredient));
        }
        return type;
    }
    
    public static IRecipe convert(final ShapelessRecipe recipe, final ResourceLocation name) {
        final IIngredient[] ingredients = recipe.getIngredients();
        final int type = getRecipeType(ingredients);
        if (type == 2) {
            final NonNullList<Ingredient> items = (NonNullList<Ingredient>)NonNullList.func_191197_a(ingredients.length, (Object)Ingredient.field_193370_a);
            for (int i = 0; i < ingredients.length; ++i) {
                items.set(i, (Object)Ingredient.func_193369_a(new ItemStack[] { CraftTweakerMC.getItemStack(ingredients[i]) }));
            }
            return (IRecipe)new ShapelessRecipeBasic(recipe.getName(), items, recipe);
        }
        if (type == 1) {
            final Object[] items2 = new Object[ingredients.length];
            for (int i = 0; i < ingredients.length; ++i) {
                items2[i] = ingredients[i].getInternal();
            }
            return (IRecipe)new ShapelessRecipeOre(name, items2, recipe);
        }
        return (IRecipe)new ShapelessRecipeAdvanced(recipe);
    }
    
    public static IRecipe convert(final ShapedRecipe recipe, final ResourceLocation name) {
        final IIngredient[] ingredients = recipe.getIngredients();
        final byte[] posx = recipe.getIngredientsX();
        final byte[] posy = recipe.getIngredientsY();
        final int type = getRecipeType(ingredients);
        if (type == 2) {
            final NonNullList<Ingredient> basicIngredients = (NonNullList<Ingredient>)NonNullList.func_191197_a(recipe.getHeight() * recipe.getWidth(), (Object)Ingredient.field_193370_a);
            for (int i = 0; i < ingredients.length; ++i) {
                basicIngredients.set(posx[i] + posy[i] * recipe.getWidth(), (Object)Ingredient.func_193369_a(new ItemStack[] { CraftTweakerMC.getItemStack(ingredients[i]) }));
            }
            return (IRecipe)new ShapedRecipeBasic(recipe.getName(), basicIngredients, recipe);
        }
        if (type == 1) {
            final Object[] converted = new Object[recipe.getHeight() * recipe.getWidth()];
            for (int i = 0; i < ingredients.length; ++i) {
                converted[posx[i] + posy[i] * recipe.getWidth()] = ingredients[i].getInternal();
            }
            int counter = 0;
            final String[] parts = new String[recipe.getHeight()];
            final ArrayList<Object> rarguments = new ArrayList<Object>();
            for (int j = 0; j < recipe.getHeight(); ++j) {
                final char[] pattern = new char[recipe.getWidth()];
                for (int k = 0; k < recipe.getWidth(); ++k) {
                    final int off = j * recipe.getWidth() + k;
                    if (converted[off] == null) {
                        pattern[k] = ' ';
                    }
                    else {
                        pattern[k] = (char)(65 + counter);
                        rarguments.add(pattern[k]);
                        rarguments.add(converted[off]);
                        ++counter;
                    }
                }
                parts[j] = new String(pattern);
            }
            rarguments.addAll(0, Arrays.asList(parts));
            return (IRecipe)new ShapedRecipeOre(name, rarguments.toArray(), recipe);
        }
        return (IRecipe)new ShapedRecipeAdvanced(recipe);
    }
    
    public static ICraftingRecipe toCraftingRecipe(final IRecipe recipe) {
        final IItemStack output = CraftTweakerMC.getIItemStack(recipe.func_77571_b());
        if (recipe instanceof ShapelessRecipes) {
            final ShapelessRecipes shapeless = (ShapelessRecipes)recipe;
            final IIngredient[] ingredients = new IIngredient[shapeless.field_77579_b.size()];
            for (int i = 0; i < ingredients.length; ++i) {
                ingredients[i] = CraftTweakerMC.getIIngredient(shapeless.field_77579_b.get(i));
            }
            return new ShapelessRecipe(recipe.func_193358_e(), output, ingredients, null, null);
        }
        if (recipe instanceof ShapedRecipes) {
            final ShapedRecipes shaped = (ShapedRecipes)recipe;
            final IIngredient[][] ingredients2 = new IIngredient[shaped.field_77577_c][shaped.field_77576_b];
            for (int i = 0; i < shaped.field_77577_c; ++i) {
                for (int j = 0; j < shaped.field_77576_b; ++j) {
                    ItemStack stack = null;
                    for (final ItemStack itemStack : ((Ingredient)shaped.field_77574_d.get(i * shaped.field_77576_b + j)).func_193365_a()) {
                        if (stack == null && itemStack != null && !itemStack.func_190926_b()) {
                            stack = itemStack;
                        }
                    }
                    ingredients2[i][j] = CraftTweakerMC.getIItemStack(stack);
                }
            }
            return new ShapedRecipe(recipe.func_193358_e(), output, ingredients2, null, null, false);
        }
        if (recipe instanceof ShapedOreRecipe) {
            final ShapedOreRecipe shaped2 = (ShapedOreRecipe)recipe;
            final int width = ((ShapedOreRecipe)recipe).getRecipeWidth();
            final int height = ((ShapedOreRecipe)recipe).getRecipeHeight();
            final IIngredient[][] recipeIngredients = new IIngredient[height][width];
            for (int k = 0; k < height; ++k) {
                for (int l = 0; l < width; ++l) {
                    recipeIngredients[k][l] = CraftTweakerMC.getIIngredient(shaped2.func_192400_c().get(k * width + l));
                }
            }
            return new ShapedRecipe(recipe.getRegistryName().func_110623_a(), output, recipeIngredients, null, null, false);
        }
        if (recipe instanceof ShapelessOreRecipe) {
            final ShapelessOreRecipe shapeless2 = (ShapelessOreRecipe)recipe;
            final IIngredient[] ingredients = new IIngredient[shapeless2.func_192400_c().size()];
            for (int i = 0; i < ingredients.length; ++i) {
                ingredients[i] = CraftTweakerMC.getIIngredient(shapeless2.func_192400_c().get(i));
            }
            return new ShapelessRecipe(recipe.getRegistryName().func_110623_a(), output, ingredients, null, null);
        }
        return new UnknownRecipe(output);
    }
}
