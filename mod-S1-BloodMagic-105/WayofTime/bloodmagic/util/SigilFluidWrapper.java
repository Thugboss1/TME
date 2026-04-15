// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.util;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.FluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import WayofTime.bloodmagic.item.sigil.ItemSigilFluidBase;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.capabilities.ICapabilityProvider;

public class SigilFluidWrapper implements ICapabilityProvider
{
    final ItemStack stack;
    final ItemSigilFluidBase sigil;
    final boolean canFill;
    final boolean canDrain;
    
    public SigilFluidWrapper(final ItemStack stackIn, final ItemSigilFluidBase fluidSigil) {
        this.stack = stackIn;
        this.sigil = fluidSigil;
        this.canFill = true;
        this.canDrain = true;
    }
    
    public SigilFluidWrapper(final ItemStack stackIn, final ItemSigilFluidBase fluidSigil, final boolean canFillIn, final boolean canDrainIn) {
        this.stack = stackIn;
        this.sigil = fluidSigil;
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
                return new IFluidTankProperties[] { (IFluidTankProperties)new FluidTankProperties(SigilFluidWrapper.this.sigil.getFluid(SigilFluidWrapper.this.stack), SigilFluidWrapper.this.sigil.getCapacity(SigilFluidWrapper.this.stack), SigilFluidWrapper.this.canFill, SigilFluidWrapper.this.canDrain) };
            }
            
            public int fill(final FluidStack resource, final boolean doFill) {
                return 0;
            }
            
            @Nullable
            public FluidStack drain(final FluidStack resource, final boolean doDrain) {
                return SigilFluidWrapper.this.sigil.drain(SigilFluidWrapper.this.stack, resource.amount, doDrain);
            }
            
            @Nullable
            public FluidStack drain(final int maxDrain, final boolean doDrain) {
                return SigilFluidWrapper.this.sigil.drain(SigilFluidWrapper.this.stack, maxDrain, doDrain);
            }
            
            @Nonnull
            public ItemStack getContainer() {
                return SigilFluidWrapper.this.stack;
            }
        });
    }
}
