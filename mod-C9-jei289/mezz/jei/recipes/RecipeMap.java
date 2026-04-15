// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.recipes;

import java.util.ArrayList;
import mezz.jei.api.recipe.IIngredientType;
import java.util.Map;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.Set;
import mezz.jei.api.ingredients.IIngredientHelper;
import mezz.jei.ingredients.IngredientInformation;
import java.util.HashSet;
import java.util.Comparator;
import mezz.jei.api.ingredients.IIngredientRegistry;
import com.google.common.collect.Ordering;
import mezz.jei.collect.ListMultiMap;
import mezz.jei.api.recipe.IRecipeWrapper;
import java.util.List;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.collect.Table;

public class RecipeMap
{
    private final Table<IRecipeCategory, String, List<IRecipeWrapper>> recipeWrapperTable;
    private final ListMultiMap<String, String> categoryUidMap;
    private final Ordering<String> recipeCategoryOrdering;
    private final IIngredientRegistry ingredientRegistry;
    
    public RecipeMap(final RecipeCategoryComparator recipeCategoryComparator, final IIngredientRegistry ingredientRegistry) {
        this.recipeWrapperTable = (Table<IRecipeCategory, String, List<IRecipeWrapper>>)Table.hashBasedTable();
        this.categoryUidMap = new ListMultiMap<String, String>();
        this.recipeCategoryOrdering = (Ordering<String>)Ordering.from((Comparator)recipeCategoryComparator);
        this.ingredientRegistry = ingredientRegistry;
    }
    
    public <V> List<String> getRecipeCategories(final V ingredient) {
        final IIngredientHelper<V> ingredientHelper = this.ingredientRegistry.getIngredientHelper(ingredient);
        final Set<String> recipeCategories = new HashSet<String>();
        for (final String key : IngredientInformation.getUniqueIdsWithWildcard(ingredientHelper, ingredient)) {
            recipeCategories.addAll(this.categoryUidMap.get(key));
        }
        return (List<String>)this.recipeCategoryOrdering.immutableSortedCopy((Iterable)recipeCategories);
    }
    
    public <V> void addRecipeCategory(final IRecipeCategory recipeCategory, final V ingredient, final IIngredientHelper<V> ingredientHelper) {
        final String key = ingredientHelper.getUniqueId(ingredient);
        final List<String> recipeCategories = this.categoryUidMap.get(key);
        final String recipeCategoryUid = recipeCategory.getUid();
        if (!recipeCategories.contains(recipeCategoryUid)) {
            recipeCategories.add(recipeCategoryUid);
        }
    }
    
    public <T extends IRecipeWrapper, V> ImmutableList<T> getRecipeWrappers(final IRecipeCategory<T> recipeCategory, final V ingredient) {
        final IIngredientHelper<V> ingredientHelper = this.ingredientRegistry.getIngredientHelper(ingredient);
        final Map<String, List<IRecipeWrapper>> recipesForType = this.recipeWrapperTable.getRow(recipeCategory);
        final ImmutableList.Builder<T> listBuilder = (ImmutableList.Builder<T>)ImmutableList.builder();
        for (final String key : IngredientInformation.getUniqueIdsWithWildcard(ingredientHelper, ingredient)) {
            final List<T> recipes = (List<T>)recipesForType.get(key);
            if (recipes != null) {
                listBuilder.addAll((Iterable)recipes);
            }
        }
        return (ImmutableList<T>)listBuilder.build();
    }
    
    public <T extends IRecipeWrapper> void addRecipe(final T recipeWrapper, final IRecipeCategory<T> recipeCategory, final Map<IIngredientType, List> ingredientsByType) {
        for (final Map.Entry<IIngredientType, List> entry : ingredientsByType.entrySet()) {
            if (entry != null) {
                this.addRecipe(recipeWrapper, recipeCategory, entry.getKey(), entry.getValue());
            }
        }
    }
    
    private <T extends IRecipeWrapper, V> void addRecipe(final T recipeWrapper, final IRecipeCategory<T> recipeCategory, final IIngredientType<V> ingredientType, final List<V> ingredients) {
        final IIngredientHelper<V> ingredientHelper = this.ingredientRegistry.getIngredientHelper(ingredientType);
        final Map<String, List<IRecipeWrapper>> recipesWrappersForType = this.recipeWrapperTable.getRow(recipeCategory);
        final Set<String> uniqueIds = new HashSet<String>();
        final List<V> expandedIngredients = ingredientHelper.expandSubtypes(ingredients);
        for (final V ingredient : expandedIngredients) {
            if (ingredient == null) {
                continue;
            }
            final String key = ingredientHelper.getUniqueId(ingredient);
            if (uniqueIds.contains(key)) {
                continue;
            }
            uniqueIds.add(key);
            final List<T> recipeWrappers = (List<T>)recipesWrappersForType.computeIfAbsent(key, k -> new ArrayList());
            recipeWrappers.add(recipeWrapper);
            this.addRecipeCategory(recipeCategory, ingredient, ingredientHelper);
        }
    }
}
