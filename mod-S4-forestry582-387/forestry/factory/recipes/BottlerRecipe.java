// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes;

import net.minecraftforge.fluids.Fluid;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;

public class BottlerRecipe
{
    public final FluidStack fluid;
    public final ItemStack inputStack;
    public final ItemStack outputStack;
    public final boolean fillRecipe;
    
    @Nullable
    public static BottlerRecipe createEmptyingRecipe(final ItemStack filled) {
        final ItemStack empty = filled.func_77946_l();
        empty.func_190920_e(1);
        final IFluidHandlerItem fluidHandler = FluidUtil.getFluidHandler(empty);
        if (fluidHandler == null) {
            return null;
        }
        final FluidStack drained = fluidHandler.drain(Integer.MAX_VALUE, true);
        if (drained != null && drained.amount > 0) {
            return new BottlerRecipe(fluidHandler.getContainer(), drained, filled, false);
        }
        return null;
    }
    
    @Nullable
    public static BottlerRecipe createFillingRecipe(final Fluid res, final ItemStack empty) {
        final ItemStack filled = empty.func_77946_l();
        filled.func_190920_e(1);
        final IFluidHandlerItem fluidHandler = FluidUtil.getFluidHandler(filled);
        if (fluidHandler == null) {
            return null;
        }
        final int fillAmount = fluidHandler.fill(new FluidStack(res, Integer.MAX_VALUE), true);
        if (fillAmount > 0) {
            return new BottlerRecipe(empty, new FluidStack(res, fillAmount), fluidHandler.getContainer(), true);
        }
        return null;
    }
    
    public BottlerRecipe(final ItemStack inputStack, final FluidStack fluid, final ItemStack outputStack, final boolean fillRecipe) {
        this.fluid = fluid;
        this.inputStack = inputStack;
        this.outputStack = outputStack;
        this.fillRecipe = fillRecipe;
    }
    
    public boolean matchEmpty(final ItemStack emptyCan, final FluidStack resource) {
        return !emptyCan.func_190926_b() && emptyCan.func_77969_a(this.inputStack) && resource.isFluidEqual(this.fluid) && this.fillRecipe;
    }
    
    public boolean matchFilled(final ItemStack filledCan) {
        return !this.outputStack.func_190926_b() && !this.fillRecipe && this.outputStack.func_77969_a(filledCan);
    }
}
