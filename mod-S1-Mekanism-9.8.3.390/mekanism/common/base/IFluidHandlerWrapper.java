// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.base;

import net.minecraftforge.fluids.FluidTankInfo;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.EnumFacing;

public interface IFluidHandlerWrapper
{
    default int fill(final EnumFacing from, @Nonnull final FluidStack resource, final boolean doFill) {
        return 0;
    }
    
    @Nullable
    default FluidStack drain(final EnumFacing from, @Nonnull final FluidStack resource, final boolean doDrain) {
        return this.drain(from, resource.amount, doDrain);
    }
    
    @Nullable
    default FluidStack drain(final EnumFacing from, final int maxDrain, final boolean doDrain) {
        return null;
    }
    
    default boolean canFill(final EnumFacing from, @Nonnull final FluidStack fluid) {
        return false;
    }
    
    default boolean canDrain(final EnumFacing from, @Nullable final FluidStack fluid) {
        return false;
    }
    
    FluidTankInfo[] getTankInfo(final EnumFacing p0);
    
    FluidTankInfo[] getAllTanks();
}
