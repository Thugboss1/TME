// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes;

import java.util.HashSet;
import forestry.api.recipes.IForestryRecipe;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import forestry.core.utils.ItemStackUtil;
import javax.annotation.Nullable;
import forestry.core.fluids.FluidHelper;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import forestry.core.utils.datastructures.ItemStackMap;
import forestry.api.recipes.ISqueezerRecipe;
import java.util.Set;
import forestry.api.recipes.ISqueezerManager;

public class SqueezerRecipeManager implements ISqueezerManager
{
    private static final Set<ISqueezerRecipe> recipes;
    public static final ItemStackMap<ISqueezerContainerRecipe> containerRecipes;
    
    @Override
    public void addRecipe(final int timePerItem, final NonNullList<ItemStack> resources, final FluidStack liquid, final ItemStack remnants, final int chance) {
        final ISqueezerRecipe recipe = new SqueezerRecipe(timePerItem, resources, liquid, remnants, chance / 100.0f);
        this.addRecipe(recipe);
    }
    
    @Override
    public void addRecipe(final int timePerItem, final ItemStack resources, final FluidStack liquid, final ItemStack remnants, final int chance) {
        final NonNullList<ItemStack> resourcesList = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        resourcesList.add((Object)resources);
        this.addRecipe(timePerItem, resourcesList, liquid, remnants, chance);
    }
    
    @Override
    public void addRecipe(final int timePerItem, final NonNullList<ItemStack> resources, final FluidStack liquid) {
        this.addRecipe(timePerItem, resources, liquid, ItemStack.field_190927_a, 0);
    }
    
    @Override
    public void addRecipe(final int timePerItem, final ItemStack resources, final FluidStack liquid) {
        final NonNullList<ItemStack> resourcesList = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        resourcesList.add((Object)resources);
        this.addRecipe(timePerItem, resourcesList, liquid);
    }
    
    @Override
    public void addContainerRecipe(final int timePerItem, final ItemStack emptyContainer, final ItemStack remnants, final float chance) {
        SqueezerRecipeManager.containerRecipes.put(emptyContainer, new SqueezerContainerRecipe(emptyContainer, timePerItem, remnants, chance));
    }
    
    @Nullable
    public static ISqueezerContainerRecipe findMatchingContainerRecipe(final ItemStack filledContainer) {
        if (!FluidHelper.isDrainableFilledContainer(filledContainer)) {
            return null;
        }
        return SqueezerRecipeManager.containerRecipes.get(new ItemStack(filledContainer.func_77973_b()));
    }
    
    @Nullable
    public static ISqueezerRecipe findMatchingRecipe(final NonNullList<ItemStack> items) {
        for (final ItemStack itemStack : items) {
            final ISqueezerContainerRecipe containerRecipe = findMatchingContainerRecipe(itemStack);
            if (containerRecipe != null) {
                final ISqueezerRecipe recipe = containerRecipe.getSqueezerRecipe(itemStack);
                if (recipe != null) {
                    return recipe;
                }
                continue;
            }
        }
        for (final ISqueezerRecipe recipe2 : SqueezerRecipeManager.recipes) {
            if (ItemStackUtil.containsSets(recipe2.getResources(), items, false, false) > 0) {
                return recipe2;
            }
        }
        return null;
    }
    
    public static boolean canUse(final ItemStack itemStack) {
        for (final ISqueezerRecipe recipe : SqueezerRecipeManager.recipes) {
            for (final ItemStack recipeInput : recipe.getResources()) {
                if (ItemStackUtil.isCraftingEquivalent(recipeInput, itemStack, true, false)) {
                    return true;
                }
            }
        }
        return findMatchingContainerRecipe(itemStack) != null;
    }
    
    @Override
    public boolean addRecipe(final ISqueezerRecipe recipe) {
        return SqueezerRecipeManager.recipes.add(recipe);
    }
    
    @Override
    public boolean removeRecipe(final ISqueezerRecipe recipe) {
        return SqueezerRecipeManager.recipes.remove(recipe);
    }
    
    @Override
    public Set<ISqueezerRecipe> recipes() {
        return Collections.unmodifiableSet((Set<? extends ISqueezerRecipe>)SqueezerRecipeManager.recipes);
    }
    
    static {
        recipes = new HashSet<ISqueezerRecipe>();
        containerRecipes = new ItemStackMap<ISqueezerContainerRecipe>();
    }
}
