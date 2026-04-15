// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes;

import java.util.HashSet;
import forestry.api.recipes.IForestryRecipe;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Collection;
import java.util.Collections;
import javax.annotation.Nullable;
import java.util.Iterator;
import forestry.core.utils.ItemStackUtil;
import forestry.core.recipes.RecipeUtil;
import forestry.core.recipes.RecipePair;
import net.minecraft.inventory.IInventory;
import net.minecraft.util.NonNullList;
import forestry.core.recipes.ShapedRecipeCustom;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import forestry.api.recipes.IFabricatorRecipe;
import java.util.Set;
import forestry.api.recipes.IFabricatorManager;

public class FabricatorRecipeManager implements IFabricatorManager
{
    private static final Set<IFabricatorRecipe> recipes;
    
    @Override
    public void addRecipe(final ItemStack plan, final FluidStack molten, final ItemStack result, final Object[] pattern) {
        final ShapedRecipeCustom patternRecipe = new ShapedRecipeCustom(result, pattern);
        final NonNullList<NonNullList<ItemStack>> ingredients = patternRecipe.getRawIngredients();
        final IFabricatorRecipe recipe = new FabricatorRecipe(plan, molten, result, ingredients, patternRecipe.getOreDicts(), patternRecipe.getWidth(), patternRecipe.getHeight());
        this.addRecipe(recipe);
    }
    
    @Nullable
    public static RecipePair<IFabricatorRecipe> findMatchingRecipe(final ItemStack plan, final IInventory resources) {
        final ItemStack[][] gridResources = RecipeUtil.getResources(resources);
        for (final IFabricatorRecipe recipe : FabricatorRecipeManager.recipes) {
            if (!recipe.getPlan().func_190926_b() && !ItemStackUtil.isCraftingEquivalent(recipe.getPlan(), plan)) {
                continue;
            }
            final String[][] oreDicts = RecipeUtil.matches(recipe.getIngredients(), recipe.getOreDicts(), recipe.getWidth(), recipe.getHeight(), gridResources);
            if (oreDicts != null) {
                return new RecipePair<IFabricatorRecipe>(recipe, oreDicts);
            }
        }
        return RecipePair.EMPTY;
    }
    
    public static boolean isPlan(final ItemStack plan) {
        for (final IFabricatorRecipe recipe : FabricatorRecipeManager.recipes) {
            if (ItemStackUtil.isIdenticalItem(recipe.getPlan(), plan)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean addRecipe(final IFabricatorRecipe recipe) {
        return FabricatorRecipeManager.recipes.add(recipe);
    }
    
    @Override
    public boolean removeRecipe(final IFabricatorRecipe recipe) {
        return FabricatorRecipeManager.recipes.remove(recipe);
    }
    
    @Override
    public Set<IFabricatorRecipe> recipes() {
        return Collections.unmodifiableSet((Set<? extends IFabricatorRecipe>)FabricatorRecipeManager.recipes);
    }
    
    public static Collection<IFabricatorRecipe> getRecipes(final ItemStack itemStack) {
        if (itemStack.func_190926_b()) {
            return (Collection<IFabricatorRecipe>)Collections.emptyList();
        }
        return FabricatorRecipeManager.recipes.stream().filter(recipe -> {
            final ItemStack output = recipe.getRecipeOutput();
            return ItemStackUtil.isIdenticalItem(itemStack, output);
        }).collect((Collector<? super Object, ?, Collection<IFabricatorRecipe>>)Collectors.toList());
    }
    
    static {
        recipes = new HashSet<IFabricatorRecipe>();
    }
}
