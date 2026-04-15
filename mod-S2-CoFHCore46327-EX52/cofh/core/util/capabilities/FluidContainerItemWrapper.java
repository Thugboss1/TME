// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.capabilities;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import cofh.core.util.helpers.FluidHelper;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.FluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import cofh.api.fluid.IFluidContainerItem;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.capabilities.ICapabilityProvider;

public class FluidContainerItemWrapper implements ICapabilityProvider
{
    final ItemStack stack;
    final IFluidContainerItem container;
    final boolean canFill;
    final boolean canDrain;
    
    public FluidContainerItemWrapper(final ItemStack stackIn, final IFluidContainerItem containerIn) {
        this.stack = stackIn;
        this.container = containerIn;
        this.canFill = true;
        this.canDrain = true;
    }
    
    public FluidContainerItemWrapper(final ItemStack stackIn, final IFluidContainerItem containerIn, final boolean canFillIn, final boolean canDrainIn) {
        this.stack = stackIn;
        this.container = containerIn;
        this.canFill = canFillIn;
        this.canDrain = canDrainIn;
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing from) {
        return capability == CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY;
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing from) {
        if (!this.hasCapability(capability, from)) {
            return null;
        }
        return (T)CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY.cast((Object)new IFluidHandlerItem() {
            public IFluidTankProperties[] getTankProperties() {
                return new IFluidTankProperties[] { (IFluidTankProperties)new FluidTankProperties(FluidContainerItemWrapper.this.container.getFluid(FluidContainerItemWrapper.this.stack), FluidContainerItemWrapper.this.container.getCapacity(FluidContainerItemWrapper.this.stack), FluidContainerItemWrapper.this.canFill, FluidContainerItemWrapper.this.canDrain) };
            }
            
            public int fill(final FluidStack resource, final boolean doFill) {
                return FluidContainerItemWrapper.this.container.fill(FluidContainerItemWrapper.this.stack, resource, doFill);
            }
            
            @Nullable
            public FluidStack drain(final FluidStack resource, final boolean doDrain) {
                if (FluidHelper.isFluidEqual(resource, FluidContainerItemWrapper.this.container.getFluid(FluidContainerItemWrapper.this.stack))) {
                    return FluidContainerItemWrapper.this.container.drain(FluidContainerItemWrapper.this.stack, resource.amount, doDrain);
                }
                return null;
            }
            
            @Nullable
            public FluidStack drain(final int maxDrain, final boolean doDrain) {
                return FluidContainerItemWrapper.this.container.drain(FluidContainerItemWrapper.this.stack, maxDrain, doDrain);
            }
            
            @Nonnull
            public ItemStack getContainer() {
                return FluidContainerItemWrapper.this.stack;
            }
        });
    }
}
