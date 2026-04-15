// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util;

import net.minecraftforge.fluids.capability.FluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.FluidStack;
import blusunrize.immersiveengineering.common.items.IEItemInterfaces;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.capability.templates.FluidHandlerItemStack;

public class IEItemFluidHandler extends FluidHandlerItemStack
{
    public IEItemFluidHandler(final ItemStack container, final int capacity) {
        super(container, capacity);
    }
    
    public int getCapacity() {
        if (this.container.func_77973_b() instanceof IEItemInterfaces.IAdvancedFluidItem) {
            return ((IEItemInterfaces.IAdvancedFluidItem)this.container.func_77973_b()).getCapacity(this.container, this.capacity);
        }
        return this.capacity;
    }
    
    public boolean canFillFluidType(final FluidStack fluid) {
        return !(this.container.func_77973_b() instanceof IEItemInterfaces.IAdvancedFluidItem) || ((IEItemInterfaces.IAdvancedFluidItem)this.container.func_77973_b()).allowFluid(this.container, fluid);
    }
    
    public IFluidTankProperties[] getTankProperties() {
        return (IFluidTankProperties[])new FluidTankProperties[] { new FluidTankProperties(this.getFluid(), this.getCapacity()) };
    }
    
    public int fill(final FluidStack resource, final boolean doFill) {
        if (this.container.func_190916_E() != 1 || resource == null || resource.amount <= 0 || !this.canFillFluidType(resource)) {
            return 0;
        }
        final FluidStack contained = this.getFluid();
        if (contained == null) {
            final int fillAmount = Math.min(this.getCapacity(), resource.amount);
            if (doFill) {
                final FluidStack filled = resource.copy();
                filled.amount = fillAmount;
                this.setFluid(filled);
            }
            return fillAmount;
        }
        if (contained.isFluidEqual(resource)) {
            final int fillAmount = Math.min(this.getCapacity() - contained.amount, resource.amount);
            if (doFill && fillAmount > 0) {
                final FluidStack fluidStack = contained;
                fluidStack.amount += fillAmount;
                this.setFluid(contained);
            }
            return fillAmount;
        }
        return 0;
    }
}
