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
import net.minecraft.item.ItemStack;
import forestry.api.recipes.IMoistenerRecipe;
import java.util.Set;
import forestry.api.recipes.IMoistenerManager;

public class MoistenerRecipeManager implements IMoistenerManager
{
    private static final Set<IMoistenerRecipe> recipes;
    
    @Override
    public void addRecipe(final ItemStack resource, final ItemStack product, final int timePerItem) {
        final IMoistenerRecipe recipe = new MoistenerRecipe(resource, product, timePerItem);
        this.addRecipe(recipe);
    }
    
    public static boolean isResource(final ItemStack resource) {
        if (resource.func_190926_b()) {
            return false;
        }
        for (final IMoistenerRecipe rec : MoistenerRecipeManager.recipes) {
            if (ItemStackUtil.isIdenticalItem(resource, rec.getResource())) {
                return true;
            }
        }
        return false;
    }
    
    @Nullable
    public static IMoistenerRecipe findMatchingRecipe(final ItemStack item) {
        for (final IMoistenerRecipe recipe : MoistenerRecipeManager.recipes) {
            if (ItemStackUtil.isCraftingEquivalent(recipe.getResource(), item)) {
                return recipe;
            }
        }
        return null;
    }
    
    @Override
    public boolean addRecipe(final IMoistenerRecipe recipe) {
        return MoistenerRecipeManager.recipes.add(recipe);
    }
    
    @Override
    public boolean removeRecipe(final IMoistenerRecipe recipe) {
        return MoistenerRecipeManager.recipes.remove(recipe);
    }
    
    @Override
    public Set<IMoistenerRecipe> recipes() {
        return Collections.unmodifiableSet((Set<? extends IMoistenerRecipe>)MoistenerRecipeManager.recipes);
    }
    
    static {
        recipes = new HashSet<IMoistenerRecipe>();
    }
}
