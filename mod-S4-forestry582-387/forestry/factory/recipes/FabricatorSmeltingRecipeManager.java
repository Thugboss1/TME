// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes;

import java.util.HashSet;
import forestry.api.recipes.IForestryRecipe;
import java.util.Collections;
import java.util.Collection;
import net.minecraftforge.fluids.FluidStack;
import javax.annotation.Nullable;
import java.util.Iterator;
import forestry.core.utils.ItemStackUtil;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.Fluid;
import forestry.api.recipes.IFabricatorSmeltingRecipe;
import java.util.Set;
import forestry.api.recipes.IFabricatorSmeltingManager;

public class FabricatorSmeltingRecipeManager implements IFabricatorSmeltingManager
{
    public static final Set<IFabricatorSmeltingRecipe> recipes;
    private static final Set<Fluid> recipeFluids;
    
    @Nullable
    public static IFabricatorSmeltingRecipe findMatchingSmelting(final ItemStack resource) {
        if (resource.func_190926_b()) {
            return null;
        }
        for (final IFabricatorSmeltingRecipe smelting : FabricatorSmeltingRecipeManager.recipes) {
            if (ItemStackUtil.isCraftingEquivalent(smelting.getResource(), resource)) {
                return smelting;
            }
        }
        return null;
    }
    
    @Override
    public void addSmelting(final ItemStack resource, final FluidStack molten, final int meltingPoint) {
        this.addRecipe((IFabricatorSmeltingRecipe)new FabricatorSmeltingRecipe(resource, molten, meltingPoint));
    }
    
    @Override
    public boolean addRecipe(final IFabricatorSmeltingRecipe recipe) {
        return FabricatorSmeltingRecipeManager.recipes.add(recipe);
    }
    
    @Override
    public boolean removeRecipe(final IFabricatorSmeltingRecipe recipe) {
        return FabricatorSmeltingRecipeManager.recipes.remove(recipe);
    }
    
    @Override
    public Collection<IFabricatorSmeltingRecipe> recipes() {
        return (Collection<IFabricatorSmeltingRecipe>)Collections.unmodifiableSet((Set<?>)FabricatorSmeltingRecipeManager.recipes);
    }
    
    public static Set<Fluid> getRecipeFluids() {
        if (FabricatorSmeltingRecipeManager.recipeFluids.isEmpty()) {
            for (final IFabricatorSmeltingRecipe recipe : FabricatorSmeltingRecipeManager.recipes) {
                final FluidStack fluidStack = recipe.getProduct();
                if (fluidStack != null) {
                    FabricatorSmeltingRecipeManager.recipeFluids.add(fluidStack.getFluid());
                }
            }
        }
        return Collections.unmodifiableSet((Set<? extends Fluid>)FabricatorSmeltingRecipeManager.recipeFluids);
    }
    
    static {
        recipes = new HashSet<IFabricatorSmeltingRecipe>();
        recipeFluids = new HashSet<Fluid>();
    }
}
