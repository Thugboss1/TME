// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.liquid;

import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.capability.templates.FluidHandlerItemStackSimple;

public class FluidHandlerItemBinnie extends FluidHandlerItemStackSimple
{
    private final FluidContainerType containerType;
    
    FluidHandlerItemBinnie(final ItemStack container, final FluidContainerType containerType) {
        super(container, 1000);
        this.containerType = containerType;
    }
    
    private boolean contentsAllowed(final FluidStack fluidStack) {
        if (fluidStack == null) {
            return false;
        }
        final Fluid fluid = fluidStack.getFluid();
        if (fluid == null) {
            return false;
        }
        if (fluid instanceof BinnieFluid) {
            final BinnieFluid binnieFluid = (BinnieFluid)fluid;
            final FluidType definition = binnieFluid.getType();
            return definition.canPlaceIn(this.containerType);
        }
        return false;
    }
    
    public boolean canFillFluidType(final FluidStack fluid) {
        return this.contentsAllowed(fluid);
    }
    
    public boolean canDrainFluidType(final FluidStack fluid) {
        return this.contentsAllowed(fluid);
    }
    
    protected void setContainerToEmpty() {
        super.setContainerToEmpty();
        this.container.func_77964_b(0);
    }
    
    protected void setFluid(final FluidStack fluid) {
        super.setFluid(fluid);
        this.container.func_77964_b(1);
    }
}
