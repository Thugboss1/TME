// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.items;

import forestry.core.config.Config;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.capability.templates.FluidHandlerItemStackSimple;

public class FluidHandlerItemForestry extends FluidHandlerItemStackSimple.Consumable
{
    private final EnumContainerType containerType;
    
    public FluidHandlerItemForestry(final ItemStack container, final EnumContainerType containerType) {
        super(container, 1000);
        this.containerType = containerType;
    }
    
    private boolean contentsAllowed(final FluidStack fluidStack) {
        final Fluid fluid = fluidStack.getFluid();
        if (fluid == null) {
            return false;
        }
        switch (this.containerType) {
            case CAPSULE: {
                return fluid.getTemperature(fluidStack) < 310.15;
            }
            default: {
                return true;
            }
        }
    }
    
    public boolean canFillFluidType(final FluidStack fluid) {
        return this.contentsAllowed(fluid);
    }
    
    public boolean canDrainFluidType(final FluidStack fluid) {
        return this.contentsAllowed(fluid);
    }
    
    protected void setFluid(final FluidStack fluid) {
        super.setFluid(fluid);
        this.container.func_77964_b(1);
    }
    
    protected void setContainerToEmpty() {
        if (Config.nonConsumableCapsules) {
            this.container.func_77978_p().func_82580_o("Fluid");
        }
        else {
            super.setContainerToEmpty();
        }
    }
}
