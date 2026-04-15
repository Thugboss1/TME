// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.util;

import javax.annotation.Nullable;
import java.util.Collections;
import java.util.List;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.ingredients.IIngredientHelper;

public final class LegacyUtil
{
    private LegacyUtil() {
    }
    
    public static <T> T getIngredientCopy(final T value, final IIngredientHelper<T> ingredientHelper) {
        try {
            return ingredientHelper.copyIngredient(value);
        }
        catch (final AbstractMethodError ignored) {
            return value;
        }
    }
    
    public static List<String> getTooltipStrings(final IRecipeCategory<?> recipeCategory, final int recipeMouseX, final int recipeMouseY) {
        try {
            return recipeCategory.getTooltipStrings(recipeMouseX, recipeMouseY);
        }
        catch (final AbstractMethodError ignored) {
            return Collections.emptyList();
        }
    }
    
    public static <T> String getResourceId(final T ingredient, final IIngredientHelper<T> ingredientHelper) {
        try {
            return ingredientHelper.getResourceId(ingredient);
        }
        catch (final AbstractMethodError ignored) {
            return ingredientHelper.getUniqueId(ingredient);
        }
    }
    
    @Nullable
    public static String getModName(final IRecipeCategory recipeCategory) {
        try {
            return recipeCategory.getModName();
        }
        catch (final AbstractMethodError ignored) {
            return null;
        }
    }
}
