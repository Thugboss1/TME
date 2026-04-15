// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.machines.brewery.recipes;

import binnie.core.util.FluidStackUtil;
import com.google.common.base.MoreObjects;
import java.util.List;
import java.util.Collections;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import javax.annotation.Nullable;
import binnie.extratrees.api.recipes.IBreweryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import binnie.extratrees.api.recipes.IBreweryRecipe;

public class BreweryRecipe implements IBreweryRecipe
{
    private final FluidStack input;
    private final FluidStack output;
    private final ItemStack yeast;
    
    public BreweryRecipe(final FluidStack input, final FluidStack output, final ItemStack specificYeast) {
        this.input = input;
        this.output = output;
        this.yeast = specificYeast;
    }
    
    @Nullable
    @Override
    public FluidStack getOutput(final IBreweryCrafting crafting) {
        if (!this.yeast.func_77969_a(crafting.getYeast())) {
            return null;
        }
        if (!crafting.hasInputGrainsEmpty()) {
            return null;
        }
        if (!crafting.getIngredient().func_190926_b()) {
            return null;
        }
        if (this.input.isFluidEqual(crafting.getInputFluid())) {
            return this.output.copy();
        }
        return null;
    }
    
    @Override
    public Collection<Object> getInputs() {
        return (Collection<Object>)ImmutableList.of((Object)this.input, (Object)this.yeast);
    }
    
    @Override
    public Collection<Object> getOutputs() {
        return (Collection<Object>)Collections.singleton(this.output);
    }
    
    @Override
    public FluidStack getInput() {
        return this.input;
    }
    
    @Override
    public FluidStack getOutput() {
        return this.output;
    }
    
    @Override
    public boolean isGrain(final ItemStack itemStack) {
        return false;
    }
    
    @Override
    public List<ItemStack> getGrains() {
        return Collections.emptyList();
    }
    
    @Override
    public boolean isIngredient(final ItemStack itemStack) {
        return false;
    }
    
    @Override
    public List<ItemStack> getIngredients() {
        return Collections.emptyList();
    }
    
    @Override
    public ItemStack getYeast() {
        return this.yeast;
    }
    
    @Override
    public String toString() {
        return MoreObjects.toStringHelper((Object)this).add("input", (Object)FluidStackUtil.toString(this.input)).add("output", (Object)FluidStackUtil.toString(this.output)).add("yeast", (Object)this.yeast).toString();
    }
}
