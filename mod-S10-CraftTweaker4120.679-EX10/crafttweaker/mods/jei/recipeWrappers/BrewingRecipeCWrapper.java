// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mods.jei.recipeWrappers;

import java.util.Collection;
import crafttweaker.mods.jei.JEIAddonPlugin;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraftforge.common.brewing.BrewingRecipeRegistry;
import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.ingredients.IIngredients;
import java.util.Arrays;
import crafttweaker.mc1120.brewing.MultiBrewingRecipe;
import java.util.List;
import net.minecraft.item.ItemStack;
import mezz.jei.plugins.vanilla.brewing.BrewingRecipeWrapper;

public class BrewingRecipeCWrapper extends BrewingRecipeWrapper
{
    public final ItemStack output;
    public final List<List<ItemStack>> ingredientList;
    public final List<ItemStack> inputs;
    
    public BrewingRecipeCWrapper(final MultiBrewingRecipe recipe) {
        super((List)recipe.getIngredients(), (ItemStack)recipe.getInputs().get(0), recipe.getOutput());
        this.inputs = recipe.getInputs();
        this.ingredientList = (List<List<ItemStack>>)Arrays.asList(recipe.getInputs(), recipe.getInputs(), recipe.getInputs(), recipe.getIngredients());
        this.output = recipe.getOutput();
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputLists(VanillaTypes.ITEM, (List)this.ingredientList);
        ingredients.setOutput(VanillaTypes.ITEM, (Object)this.output);
    }
    
    public List<?> getInputs() {
        return this.inputs;
    }
    
    public static List<IRecipeWrapper> createBrewingRecipes() {
        return (List)BrewingRecipeRegistry.getRecipes().stream().filter(MultiBrewingRecipe.class::isInstance).map(MultiBrewingRecipe.class::cast).filter(MultiBrewingRecipe::isVisible).map(BrewingRecipeCWrapper::new).collect(Collectors.toList());
    }
    
    public static void registerBrewingRecipe() {
        final List<IRecipeWrapper> recipes = createBrewingRecipes();
        if (recipes.isEmpty()) {
            return;
        }
        JEIAddonPlugin.modRegistry.addRecipes((Collection)recipes, "minecraft.brewing");
    }
}
