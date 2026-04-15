// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.smeltery.tileentity;

import slimeknights.tconstruct.library.smeltery.SmelteryTank;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import slimeknights.tconstruct.library.smeltery.ISmelteryTankHandler;
import java.lang.ref.WeakReference;
import slimeknights.tconstruct.library.fluid.FluidHandlerExtractOnlyWrapper;

public class TileDrain extends TileSmelteryComponent
{
    private FluidHandlerExtractOnlyWrapper drainFluidHandler;
    private WeakReference<ISmelteryTankHandler> oldSmelteryTank;
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            final ISmelteryTankHandler te = this.getSmelteryTankHandler();
            return te != null && te.getTank() != null;
        }
        return super.hasCapability((Capability)capability, facing);
    }
    
    public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability != CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)super.getCapability((Capability)capability, facing);
        }
        final ISmelteryTankHandler te = this.getSmelteryTankHandler();
        if (te == null) {
            return (T)super.getCapability((Capability)capability, facing);
        }
        final SmelteryTank tank = te.getTank();
        if (tank == null) {
            return (T)super.getCapability((Capability)capability, facing);
        }
        if (facing == null) {
            if (this.drainFluidHandler == null || this.oldSmelteryTank.get() == null || this.oldSmelteryTank == null || !this.drainFluidHandler.hasParent() || !te.equals(this.oldSmelteryTank.get())) {
                this.drainFluidHandler = new FluidHandlerExtractOnlyWrapper((IFluidHandler)tank);
                this.oldSmelteryTank = new WeakReference<ISmelteryTankHandler>(te);
            }
            return (T)this.drainFluidHandler;
        }
        return (T)tank;
    }
}
