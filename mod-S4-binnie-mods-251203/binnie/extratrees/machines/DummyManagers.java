// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.machines;

import binnie.extratrees.api.recipes.IDistilleryManager;
import binnie.extratrees.api.recipes.IDistilleryRecipe;
import binnie.extratrees.api.recipes.IFruitPressManager;
import binnie.extratrees.api.recipes.IFruitPressRecipe;
import binnie.extratrees.api.recipes.ILumbermillManager;
import binnie.extratrees.api.recipes.ILumbermillRecipe;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import binnie.extratrees.api.recipes.IBreweryManager;
import binnie.extratrees.api.recipes.IBreweryRecipe;
import java.util.Collection;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import binnie.core.api.ICraftingManager;
import binnie.core.api.IBinnieRecipe;

public class DummyManagers
{
    public abstract static class DummyCraftingManager<T extends IBinnieRecipe> implements ICraftingManager<T>
    {
        @Override
        public boolean addRecipe(final T recipe) {
            return false;
        }
        
        @Override
        public boolean removeRecipe(final T recipe) {
            return false;
        }
        
        @Override
        public Set<T> recipes() {
            return (Set<T>)ImmutableSet.of();
        }
    }
    
    public static class DummyBreweryManager extends DummyCraftingManager<IBreweryRecipe> implements IBreweryManager
    {
        @Override
        public void addRecipe(final FluidStack input, final FluidStack output) {
        }
        
        @Override
        public void addRecipe(final FluidStack input, final FluidStack output, final ItemStack yeast) {
        }
        
        @Override
        public void addGrainRecipe(final String grainOreName, final FluidStack output) {
        }
        
        @Override
        public void addGrainRecipe(final String grainOreName, final FluidStack output, final String ingredientOreName) {
        }
        
        @Override
        public void addGrainRecipe(final String grainOreName, final FluidStack output, @Nullable final String ingredientOreName, final ItemStack yeast) {
        }
    }
    
    public static class DummyLumbermillManager extends DummyCraftingManager<ILumbermillRecipe> implements ILumbermillManager
    {
        @Override
        public void addRecipe(final ItemStack input, final ItemStack output) {
        }
    }
    
    public static class DummyFruitPressManager extends DummyCraftingManager<IFruitPressRecipe> implements IFruitPressManager
    {
        @Override
        public void addRecipe(final ItemStack input, final FluidStack output) {
        }
    }
    
    public static class DummyDistilleryManager extends DummyCraftingManager<IDistilleryRecipe> implements IDistilleryManager
    {
        @Override
        public void addRecipe(final FluidStack input, final FluidStack output, final int level) {
        }
        
        @Override
        public Set<IDistilleryRecipe> recipes(final int level) {
            return (Set<IDistilleryRecipe>)ImmutableSet.of();
        }
    }
}
