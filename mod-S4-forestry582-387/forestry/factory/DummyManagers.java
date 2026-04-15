// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory;

import forestry.api.recipes.IStillManager;
import forestry.api.recipes.IStillRecipe;
import net.minecraft.util.NonNullList;
import forestry.api.recipes.ISqueezerManager;
import forestry.api.recipes.ISqueezerRecipe;
import forestry.api.recipes.IMoistenerManager;
import forestry.api.recipes.IMoistenerRecipe;
import forestry.api.recipes.IFermenterManager;
import forestry.api.recipes.IFermenterRecipe;
import forestry.api.recipes.IFabricatorSmeltingManager;
import forestry.api.recipes.IFabricatorSmeltingRecipe;
import forestry.api.recipes.IFabricatorManager;
import forestry.api.recipes.IFabricatorRecipe;
import java.util.Map;
import forestry.api.recipes.ICentrifugeManager;
import forestry.api.recipes.ICentrifugeRecipe;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import forestry.api.recipes.ICarpenterManager;
import forestry.api.recipes.ICarpenterRecipe;
import java.util.Collection;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import forestry.api.recipes.ICraftingProvider;
import forestry.api.recipes.IForestryRecipe;

public class DummyManagers
{
    public abstract static class DummyCraftingProvider<T extends IForestryRecipe> implements ICraftingProvider<T>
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
    
    public static class DummyCarpenterManager extends DummyCraftingProvider<ICarpenterRecipe> implements ICarpenterManager
    {
        @Override
        public void addRecipe(final ItemStack box, final ItemStack product, final Object... materials) {
        }
        
        @Override
        public void addRecipe(final int packagingTime, final ItemStack box, final ItemStack product, final Object... materials) {
        }
        
        @Override
        public void addRecipe(final int packagingTime, @Nullable final FluidStack liquid, final ItemStack box, final ItemStack product, final Object... materials) {
        }
    }
    
    public static class DummyCentrifugeManager extends DummyCraftingProvider<ICentrifugeRecipe> implements ICentrifugeManager
    {
        @Override
        public void addRecipe(final int timePerItem, final ItemStack resource, final Map<ItemStack, Float> products) {
        }
    }
    
    public static class DummyFabricatorManager extends DummyCraftingProvider<IFabricatorRecipe> implements IFabricatorManager
    {
        @Override
        public void addRecipe(final ItemStack plan, final FluidStack molten, final ItemStack result, final Object[] pattern) {
        }
    }
    
    public static class DummyFabricatorSmeltingManager extends DummyCraftingProvider<IFabricatorSmeltingRecipe> implements IFabricatorSmeltingManager
    {
        @Override
        public void addSmelting(final ItemStack resource, final FluidStack molten, final int meltingPoint) {
        }
    }
    
    public static class DummyFermenterManager extends DummyCraftingProvider<IFermenterRecipe> implements IFermenterManager
    {
        @Override
        public void addRecipe(final ItemStack resource, final int fermentationValue, final float modifier, final FluidStack output, final FluidStack liquid) {
        }
        
        @Override
        public void addRecipe(final ItemStack resource, final int fermentationValue, final float modifier, final FluidStack output) {
        }
        
        @Override
        public void addRecipe(final String resource, final int fermentationValue, final float modifier, final FluidStack output, final FluidStack liquid) {
        }
        
        @Override
        public void addRecipe(final String resource, final int fermentationValue, final float modifier, final FluidStack output) {
        }
    }
    
    public static class DummyMoistenerManager extends DummyCraftingProvider<IMoistenerRecipe> implements IMoistenerManager
    {
        @Override
        public void addRecipe(final ItemStack resource, final ItemStack product, final int timePerItem) {
        }
    }
    
    public static class DummySqueezerManager extends DummyCraftingProvider<ISqueezerRecipe> implements ISqueezerManager
    {
        @Override
        public void addRecipe(final int timePerItem, final NonNullList<ItemStack> resources, final FluidStack liquid, final ItemStack remnants, final int chance) {
        }
        
        @Override
        public void addRecipe(final int timePerItem, final ItemStack resources, final FluidStack liquid, final ItemStack remnants, final int chance) {
        }
        
        @Override
        public void addRecipe(final int timePerItem, final NonNullList<ItemStack> resources, final FluidStack liquid) {
        }
        
        @Override
        public void addRecipe(final int timePerItem, final ItemStack resources, final FluidStack liquid) {
        }
        
        @Override
        public void addContainerRecipe(final int timePerItem, final ItemStack emptyContainer, @Nullable final ItemStack remnants, final float chance) {
        }
    }
    
    public static class DummyStillManager extends DummyCraftingProvider<IStillRecipe> implements IStillManager
    {
        @Override
        public void addRecipe(final int cyclesPerUnit, final FluidStack input, final FluidStack output) {
        }
    }
}
