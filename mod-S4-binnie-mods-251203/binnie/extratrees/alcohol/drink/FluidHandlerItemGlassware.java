// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.alcohol.drink;

import net.minecraftforge.fluids.Fluid;
import binnie.core.liquid.DrinkManager;
import net.minecraftforge.fluids.FluidStack;
import binnie.extratrees.alcohol.GlasswareType;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.capability.templates.FluidHandlerItemStackSimple;

public class FluidHandlerItemGlassware extends FluidHandlerItemStackSimple
{
    public FluidHandlerItemGlassware(final ItemStack container, final GlasswareType glasswareType) {
        super(container, glasswareType.getCapacity());
    }
    
    private boolean contentsAllowed(final FluidStack fluidStack) {
        final Fluid fluid = fluidStack.getFluid();
        return fluid != null && DrinkManager.getLiquid(fluidStack) != null;
    }
    
    public boolean canFillFluidType(final FluidStack fluid) {
        return this.contentsAllowed(fluid);
    }
    
    public boolean canDrainFluidType(final FluidStack fluid) {
        return this.contentsAllowed(fluid);
    }
}
