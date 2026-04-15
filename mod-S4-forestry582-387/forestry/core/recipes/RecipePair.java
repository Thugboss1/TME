// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.recipes;

import forestry.core.utils.InventoryUtil;
import net.minecraft.util.NonNullList;
import javax.annotation.Nullable;
import forestry.api.recipes.IForestryRecipe;

public class RecipePair<R extends IForestryRecipe>
{
    public static final RecipePair EMPTY;
    @Nullable
    private final R recipe;
    private final NonNullList<String> oreDictEntries;
    
    public RecipePair(final R recipe, final String[][] oreDictEntries) {
        this.recipe = recipe;
        this.oreDictEntries = InventoryUtil.getOreDictAsList(oreDictEntries);
    }
    
    public boolean isEmpty() {
        return this.recipe == null;
    }
    
    public R getRecipe() {
        return this.recipe;
    }
    
    public NonNullList<String> getOreDictEntries() {
        return this.oreDictEntries;
    }
    
    static {
        EMPTY = new RecipePair(null, null);
    }
}
