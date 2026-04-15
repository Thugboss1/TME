// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mods.jei.recipeWrappers;

import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import java.util.Arrays;
import net.minecraft.item.crafting.Ingredient;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.ingredients.IIngredients;
import java.util.Collection;
import crafttweaker.mods.jei.JEIAddonPlugin;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import crafttweaker.mc1120.recipes.MCRecipeBase;
import java.util.function.Predicate;
import java.util.function.Function;
import crafttweaker.mc1120.recipes.MCRecipeManager;
import java.util.List;
import crafttweaker.mc1120.recipes.MCRecipeShapeless;
import mezz.jei.api.recipe.wrapper.ICraftingRecipeWrapper;

public class CraftingRecipeWrapperShapeless implements ICraftingRecipeWrapper
{
    private final MCRecipeShapeless recipe;
    
    public CraftingRecipeWrapperShapeless(final MCRecipeShapeless recipe) {
        this.recipe = recipe;
    }
    
    public static void registerCraftingRecipes() {
        final List<CraftingRecipeWrapperShapeless> wrappers = MCRecipeManager.recipesToAdd.stream().map((Function<? super Object, ?>)MCRecipeManager.ActionBaseAddRecipe::getRecipe).filter(MCRecipeShapeless.class::isInstance).filter(MCRecipeBase::isVisible).map((Function<? super Object, ?>)MCRecipeShapeless.class::cast).map((Function<? super Object, ?>)MCRecipeShapeless::update).map((Function<? super Object, ?>)CraftingRecipeWrapperShapeless::new).collect((Collector<? super Object, ?, List<CraftingRecipeWrapperShapeless>>)Collectors.toList());
        JEIAddonPlugin.modRegistry.addRecipes((Collection)wrappers, "minecraft.crafting");
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setOutput(VanillaTypes.ITEM, (Object)this.recipe.func_77571_b());
        ingredients.setInputLists(VanillaTypes.ITEM, (List)this.recipe.func_192400_c().stream().map(Ingredient::func_193365_a).map((Function<? super Object, ?>)Arrays::asList).collect((Collector<? super Object, ?, List<Object>>)Collectors.toList()));
    }
    
    @Nullable
    public ResourceLocation getRegistryName() {
        return this.recipe.getRegistryName();
    }
}
