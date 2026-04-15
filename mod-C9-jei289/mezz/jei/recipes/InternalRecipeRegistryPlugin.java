// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.recipes;

import java.util.Collections;
import java.util.Iterator;
import mezz.jei.api.ingredients.IIngredientHelper;
import java.util.ArrayList;
import java.util.Collection;
import com.google.common.collect.ImmutableSet;
import mezz.jei.ingredients.IngredientInformation;
import com.google.common.collect.UnmodifiableIterator;
import java.util.Map;
import com.google.common.collect.ImmutableList;
import mezz.jei.gui.Focus;
import java.util.List;
import mezz.jei.api.recipe.IFocus;
import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.collect.ListMultiMap;
import mezz.jei.api.recipe.IRecipeCategory;
import com.google.common.collect.ImmutableMap;
import mezz.jei.api.ingredients.IIngredientRegistry;
import com.google.common.collect.ImmutableMultimap;
import mezz.jei.api.recipe.IRecipeRegistryPlugin;

public class InternalRecipeRegistryPlugin implements IRecipeRegistryPlugin
{
    private final RecipeRegistry recipeRegistry;
    private final ImmutableMultimap<String, String> categoriesForRecipeCatalystKeys;
    private final IIngredientRegistry ingredientRegistry;
    private final ImmutableMap<String, IRecipeCategory> recipeCategoriesMap;
    private final RecipeMap recipeInputMap;
    private final RecipeMap recipeOutputMap;
    private final ListMultiMap<IRecipeCategory, IRecipeWrapper> recipeWrappersForCategories;
    
    public InternalRecipeRegistryPlugin(final RecipeRegistry recipeRegistry, final ImmutableMultimap<String, String> categoriesForRecipeCatalystKeys, final IIngredientRegistry ingredientRegistry, final ImmutableMap<String, IRecipeCategory> recipeCategoriesMap, final RecipeMap recipeInputMap, final RecipeMap recipeOutputMap, final ListMultiMap<IRecipeCategory, IRecipeWrapper> recipeWrappersForCategories) {
        this.recipeRegistry = recipeRegistry;
        this.categoriesForRecipeCatalystKeys = categoriesForRecipeCatalystKeys;
        this.ingredientRegistry = ingredientRegistry;
        this.recipeCategoriesMap = recipeCategoriesMap;
        this.recipeInputMap = recipeInputMap;
        this.recipeOutputMap = recipeOutputMap;
        this.recipeWrappersForCategories = recipeWrappersForCategories;
    }
    
    @Override
    public <V> List<String> getRecipeCategoryUids(IFocus<V> focus) {
        focus = Focus.check(focus);
        final V ingredient = focus.getValue();
        switch (focus.getMode()) {
            case INPUT: {
                return this.recipeInputMap.getRecipeCategories(ingredient);
            }
            case OUTPUT: {
                return this.recipeOutputMap.getRecipeCategories(ingredient);
            }
            default: {
                return (List<String>)this.getRecipeCategories();
            }
        }
    }
    
    private ImmutableList<String> getRecipeCategories() {
        final ImmutableList.Builder<String> builder = (ImmutableList.Builder<String>)ImmutableList.builder();
        for (final Map.Entry<String, IRecipeCategory> entry : this.recipeCategoriesMap.entrySet()) {
            final IRecipeCategory<?> recipeCategory = entry.getValue();
            if (!this.recipeRegistry.getRecipeWrappers(recipeCategory).isEmpty()) {
                builder.add((Object)entry.getKey());
            }
        }
        return (ImmutableList<String>)builder.build();
    }
    
    @Override
    public <T extends IRecipeWrapper, V> List<T> getRecipeWrappers(final IRecipeCategory<T> recipeCategory, IFocus<V> focus) {
        focus = Focus.check(focus);
        final V ingredient = focus.getValue();
        final IIngredientHelper<V> ingredientHelper = this.ingredientRegistry.getIngredientHelper(ingredient);
        if (focus.getMode() == IFocus.Mode.INPUT) {
            final ImmutableList<T> recipes = this.recipeInputMap.getRecipeWrappers(recipeCategory, ingredient);
            final String recipeCategoryUid = recipeCategory.getUid();
            for (final String inputKey : IngredientInformation.getUniqueIdsWithWildcard(ingredientHelper, ingredient)) {
                if (this.categoriesForRecipeCatalystKeys.get((Object)inputKey).contains((Object)recipeCategoryUid)) {
                    final ImmutableSet<T> specificRecipes = (ImmutableSet<T>)ImmutableSet.copyOf((Collection)recipes);
                    final List<T> recipesForCategory = (List<T>)this.recipeWrappersForCategories.get((IRecipeCategory<V>)recipeCategory);
                    final List<T> allRecipes = new ArrayList<T>((Collection<? extends T>)recipes);
                    for (final T recipe : recipesForCategory) {
                        if (!specificRecipes.contains((Object)recipe)) {
                            allRecipes.add(recipe);
                        }
                    }
                    return allRecipes;
                }
            }
            return (List<T>)recipes;
        }
        return (List<T>)this.recipeOutputMap.getRecipeWrappers(recipeCategory, ingredient);
    }
    
    @Override
    public <T extends IRecipeWrapper> List<T> getRecipeWrappers(final IRecipeCategory<T> recipeCategory) {
        final List<T> recipeWrappers = (List<T>)this.recipeWrappersForCategories.get((IRecipeCategory<V>)recipeCategory);
        return Collections.unmodifiableList((List<? extends T>)recipeWrappers);
    }
}
