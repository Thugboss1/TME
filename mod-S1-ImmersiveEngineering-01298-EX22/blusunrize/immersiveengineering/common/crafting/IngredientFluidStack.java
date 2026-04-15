// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.crafting;

import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.crafting.Ingredient;

public class IngredientFluidStack extends Ingredient
{
    private final FluidStack fluid;
    ItemStack[] cachedStacks;
    
    public IngredientFluidStack(final FluidStack fluid) {
        super(0);
        this.fluid = fluid;
    }
    
    public IngredientFluidStack(final Fluid fluid, final int amount) {
        this(new FluidStack(fluid, amount));
    }
    
    public FluidStack getFluid() {
        return this.fluid;
    }
    
    public ItemStack[] func_193365_a() {
        if (this.cachedStacks == null) {
            this.cachedStacks = new ItemStack[] { FluidUtil.getFilledBucket(this.fluid) };
        }
        return this.cachedStacks;
    }
    
    public boolean apply(@Nullable final ItemStack stack) {
        if (stack == null) {
            return false;
        }
        final FluidStack fs = FluidUtil.getFluidContained(stack);
        return (fs == null && this.fluid == null) || (fs != null && fs.containsFluid(this.fluid));
    }
}
