// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes;

import java.util.HashSet;
import forestry.api.recipes.IForestryRecipe;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Collections;
import java.util.Collection;
import forestry.api.recipes.IDescriptiveRecipe;
import forestry.core.recipes.RecipeUtil;
import forestry.core.utils.ItemStackUtil;
import java.util.Iterator;
import forestry.core.recipes.RecipePair;
import net.minecraft.inventory.IInventory;
import forestry.core.recipes.ShapedRecipeCustom;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.Fluid;
import forestry.api.recipes.ICarpenterRecipe;
import java.util.Set;
import forestry.api.recipes.ICarpenterManager;

public class CarpenterRecipeManager implements ICarpenterManager
{
    private static final Set<ICarpenterRecipe> recipes;
    private static final Set<Fluid> recipeFluids;
    
    @Override
    public void addRecipe(final ItemStack box, final ItemStack product, final Object[] materials) {
        this.addRecipe(5, null, box, product, materials);
    }
    
    @Override
    public void addRecipe(final int packagingTime, final ItemStack box, final ItemStack product, final Object[] materials) {
        this.addRecipe(packagingTime, null, box, product, materials);
    }
    
    @Override
    public void addRecipe(final int packagingTime, @Nullable final FluidStack liquid, final ItemStack box, final ItemStack product, final Object[] materials) {
        final ICarpenterRecipe recipe = new CarpenterRecipe(packagingTime, liquid, box, ShapedRecipeCustom.createShapedRecipe(product, materials));
        this.addRecipe(recipe);
    }
    
    @Nullable
    public static RecipePair<ICarpenterRecipe> findMatchingRecipe(@Nullable final FluidStack liquid, final ItemStack item, final IInventory inventorycrafting) {
        for (final ICarpenterRecipe recipe : CarpenterRecipeManager.recipes) {
            final String[][] resourceDicts = matches(recipe, liquid, item, inventorycrafting);
            if (resourceDicts != null) {
                return new RecipePair<ICarpenterRecipe>(recipe, resourceDicts);
            }
        }
        return RecipePair.EMPTY;
    }
    
    public static String[][] matches(@Nullable final ICarpenterRecipe recipe, @Nullable final FluidStack resource, final ItemStack item, final IInventory inventoryCrafting) {
        if (recipe == null) {
            return null;
        }
        final FluidStack liquid = recipe.getFluidResource();
        if (liquid != null && (resource == null || !resource.containsFluid(liquid))) {
            return null;
        }
        final ItemStack box = recipe.getBox();
        if (!box.func_190926_b() && !ItemStackUtil.isCraftingEquivalent(box, item)) {
            return null;
        }
        final IDescriptiveRecipe internal = recipe.getCraftingGridRecipe();
        return RecipeUtil.matches(internal, inventoryCrafting);
    }
    
    public static boolean isBox(final ItemStack resource) {
        if (resource.func_190926_b()) {
            return false;
        }
        for (final ICarpenterRecipe recipe : CarpenterRecipeManager.recipes) {
            final ItemStack box = recipe.getBox();
            if (ItemStackUtil.isIdenticalItem(box, resource)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean addRecipe(final ICarpenterRecipe recipe) {
        return CarpenterRecipeManager.recipes.add(recipe);
    }
    
    @Override
    public boolean removeRecipe(final ICarpenterRecipe recipe) {
        final boolean removed = CarpenterRecipeManager.recipes.remove(recipe);
        if (removed) {
            CarpenterRecipeManager.recipeFluids.clear();
        }
        return removed;
    }
    
    public static Collection<ICarpenterRecipe> getRecipes(final ItemStack itemStack) {
        if (itemStack.func_190926_b()) {
            return (Collection<ICarpenterRecipe>)Collections.emptyList();
        }
        return CarpenterRecipeManager.recipes.stream().filter(recipe -> {
            final ItemStack output = recipe.getCraftingGridRecipe().getOutput();
            return ItemStackUtil.isIdenticalItem(itemStack, output);
        }).collect((Collector<? super Object, ?, Collection<ICarpenterRecipe>>)Collectors.toList());
    }
    
    public static Set<Fluid> getRecipeFluids() {
        if (CarpenterRecipeManager.recipeFluids.isEmpty()) {
            for (final ICarpenterRecipe recipe : CarpenterRecipeManager.recipes) {
                final FluidStack fluidStack = recipe.getFluidResource();
                if (fluidStack != null) {
                    CarpenterRecipeManager.recipeFluids.add(fluidStack.getFluid());
                }
            }
        }
        return Collections.unmodifiableSet((Set<? extends Fluid>)CarpenterRecipeManager.recipeFluids);
    }
    
    @Override
    public Set<ICarpenterRecipe> recipes() {
        return Collections.unmodifiableSet((Set<? extends ICarpenterRecipe>)CarpenterRecipeManager.recipes);
    }
    
    static {
        recipes = new HashSet<ICarpenterRecipe>();
        recipeFluids = new HashSet<Fluid>();
    }
}
