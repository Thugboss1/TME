// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes;

import java.util.HashSet;
import forestry.api.recipes.IForestryRecipe;
import java.util.Collection;
import java.util.Collections;
import javax.annotation.Nullable;
import java.util.Iterator;
import forestry.core.utils.ItemStackUtil;
import java.util.Map;
import net.minecraft.item.ItemStack;
import forestry.api.recipes.ICentrifugeRecipe;
import java.util.Set;
import forestry.api.recipes.ICentrifugeManager;

public class CentrifugeRecipeManager implements ICentrifugeManager
{
    private static final Set<ICentrifugeRecipe> recipes;
    
    @Override
    public void addRecipe(final int timePerItem, final ItemStack resource, final Map<ItemStack, Float> products) {
        final ICentrifugeRecipe recipe = new CentrifugeRecipe(timePerItem, resource, products);
        this.addRecipe(recipe);
    }
    
    @Nullable
    public static ICentrifugeRecipe findMatchingRecipe(final ItemStack itemStack) {
        if (itemStack.func_190926_b()) {
            return null;
        }
        for (final ICentrifugeRecipe recipe : CentrifugeRecipeManager.recipes) {
            final ItemStack recipeInput = recipe.getInput();
            if (ItemStackUtil.isCraftingEquivalent(recipeInput, itemStack)) {
                return recipe;
            }
        }
        return null;
    }
    
    @Override
    public boolean addRecipe(final ICentrifugeRecipe recipe) {
        return CentrifugeRecipeManager.recipes.add(recipe);
    }
    
    @Override
    public boolean removeRecipe(final ICentrifugeRecipe recipe) {
        return CentrifugeRecipeManager.recipes.remove(recipe);
    }
    
    @Override
    public Set<ICentrifugeRecipe> recipes() {
        return Collections.unmodifiableSet((Set<? extends ICentrifugeRecipe>)CentrifugeRecipeManager.recipes);
    }
    
    static {
        recipes = new HashSet<ICentrifugeRecipe>();
    }
}
