// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.machines.brewery.recipes;

import binnie.core.Binnie;
import binnie.core.util.FluidStackUtil;
import com.google.common.base.MoreObjects;
import java.util.List;
import binnie.core.util.OreDictionaryUtil;
import java.util.Collections;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import binnie.extratrees.api.recipes.IBreweryCrafting;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import binnie.extratrees.api.recipes.IBreweryRecipe;

public class BrewedGrainRecipe implements IBreweryRecipe
{
    public static final FluidStack WATER;
    private final FluidStack output;
    private final String grainOreName;
    @Nullable
    private final String ingredientOreName;
    private final ItemStack yeast;
    
    public BrewedGrainRecipe(final FluidStack output, final String grainOreName, @Nullable final String ingredientOreName, final ItemStack specificYeast) {
        this.output = output;
        this.grainOreName = grainOreName;
        this.ingredientOreName = ingredientOreName;
        this.yeast = specificYeast;
    }
    
    @Nullable
    @Override
    public FluidStack getOutput(final IBreweryCrafting crafting) {
        if (BrewedGrainRecipe.WATER.isFluidEqual(crafting.getInputFluid()) && this.isIngredient(crafting.getIngredient()) && this.yeast.func_77969_a(crafting.getYeast())) {
            int grainCount = 0;
            for (final ItemStack stack : crafting.getInputGrains()) {
                if (stack == null) {
                    return null;
                }
                if (this.isGrain(stack)) {
                    ++grainCount;
                }
            }
            if (grainCount >= 2) {
                return this.output.copy();
            }
        }
        return null;
    }
    
    @Override
    public FluidStack getInput() {
        return BrewedGrainRecipe.WATER;
    }
    
    @Override
    public FluidStack getOutput() {
        return this.output;
    }
    
    @Override
    public Collection<Object> getInputs() {
        if (this.ingredientOreName == null) {
            return (Collection<Object>)ImmutableList.of((Object)this.grainOreName, (Object)this.yeast);
        }
        return (Collection<Object>)ImmutableList.of((Object)this.grainOreName, (Object)this.yeast, (Object)this.ingredientOreName);
    }
    
    @Override
    public Collection<Object> getOutputs() {
        return (Collection<Object>)Collections.singleton(this.output);
    }
    
    @Override
    public boolean isIngredient(final ItemStack itemStack) {
        if (itemStack.func_190926_b()) {
            return this.ingredientOreName == null;
        }
        return this.ingredientOreName != null && OreDictionaryUtil.hasOreName(itemStack, this.ingredientOreName);
    }
    
    @Override
    public List<ItemStack> getIngredients() {
        if (this.ingredientOreName == null) {
            return Collections.emptyList();
        }
        return (List<ItemStack>)OreDictionaryUtil.getOres(this.ingredientOreName);
    }
    
    @Override
    public boolean isGrain(final ItemStack itemStack) {
        return !itemStack.func_190926_b() && OreDictionaryUtil.hasOreName(itemStack, this.grainOreName);
    }
    
    @Override
    public List<ItemStack> getGrains() {
        return (List<ItemStack>)OreDictionaryUtil.getOres(this.grainOreName);
    }
    
    @Override
    public ItemStack getYeast() {
        return this.yeast;
    }
    
    @Override
    public String toString() {
        return MoreObjects.toStringHelper((Object)this).add("grainOreName", (Object)this.grainOreName).add("output", (Object)FluidStackUtil.toString(this.output)).add("ingredientOreName", (Object)this.ingredientOreName).add("yeast", (Object)this.yeast).toString();
    }
    
    static {
        WATER = Binnie.LIQUID.getFluidStack("water", 1000);
    }
}
