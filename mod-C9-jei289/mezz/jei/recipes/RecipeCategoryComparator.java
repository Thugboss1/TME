// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.recipes;

import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import mezz.jei.api.recipe.IRecipeCategory;
import java.util.List;
import com.google.common.collect.ImmutableList;
import java.util.Comparator;

public class RecipeCategoryComparator implements Comparator<String>
{
    private final ImmutableList<String> recipeCategories;
    
    public RecipeCategoryComparator(final List<IRecipeCategory> recipeCategories) {
        final List<String> recipeCategoryUids = new ArrayList<String>();
        for (final IRecipeCategory recipeCategory : recipeCategories) {
            recipeCategoryUids.add(recipeCategory.getUid());
        }
        this.recipeCategories = (ImmutableList<String>)ImmutableList.copyOf((Collection)recipeCategoryUids);
    }
    
    @Override
    public int compare(final String recipeCategory1, final String recipeCategory2) {
        final Integer index1 = this.recipeCategories.indexOf((Object)recipeCategory1);
        final Integer index2 = this.recipeCategories.indexOf((Object)recipeCategory2);
        return index1.compareTo(index2);
    }
}
