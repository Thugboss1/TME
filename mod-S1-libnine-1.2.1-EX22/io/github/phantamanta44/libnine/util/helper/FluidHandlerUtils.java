// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.helper;

import net.minecraftforge.fluids.capability.FluidTankProperties;
import net.minecraftforge.fluids.FluidTankInfo;
import java.util.Arrays;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraftforge.fluids.capability.IFluidHandler;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;

public class FluidHandlerUtils
{
    public static boolean canFluidsStack(@Nullable final FluidStack a, @Nullable final FluidStack b) {
        if (a == null || a.amount <= 0) {
            return b == null || b.amount <= 0;
        }
        return b != null && b.amount > 0 && a.getFluid().getName().equals(b.getFluid().getName()) && Objects.equals(a.tag, b.tag);
    }
    
    @Nullable
    public static FluidStack copyStackWithAmount(@Nullable final FluidStack base, final int amount) {
        if (base == null || amount <= 0) {
            return null;
        }
        final FluidStack newStack = base.copy();
        newStack.amount = amount;
        return newStack;
    }
    
    public static IFluidHandler restrict(final IFluidHandler fluidHandler, final boolean allowInsert, final boolean allowExtract) {
        return (IFluidHandler)new RestrictedFluidHandler(fluidHandler, allowInsert, allowExtract);
    }
    
    @Deprecated
    public static IFluidHandler insertOnly(final IFluidHandler fluidHandler) {
        return restrict(fluidHandler, true, false);
    }
    
    @Deprecated
    public static IFluidHandler extractOnly(final IFluidHandler fluidHandler) {
        return restrict(fluidHandler, false, true);
    }
    
    public static IFluidTank restrict(final IFluidTank tank, final boolean allowInsert, final boolean allowExtract) {
        return (IFluidTank)new RestrictedFluidTank(tank, allowInsert, allowExtract);
    }
    
    @Deprecated
    public static IFluidTank insertOnly(final IFluidTank tank) {
        return restrict(tank, true, false);
    }
    
    @Deprecated
    public static IFluidTank extractOnly(final IFluidTank tank) {
        return restrict(tank, false, true);
    }
    
    public static IFluidHandler asFluidHandler(final IFluidTank tank, final boolean canFill, final boolean canDrain) {
        return (IFluidHandler)new TankFluidHandler(tank, canFill, canDrain);
    }
    
    public static IFluidHandler asFluidHandler(final IFluidTank tank) {
        return (IFluidHandler)new TankFluidHandler(tank, true, true);
    }
    
    private static class RestrictedFluidHandler implements IFluidHandler
    {
        private final IFluidHandler delegate;
        private final boolean allowInsert;
        private final boolean allowExtract;
        
        private RestrictedFluidHandler(final IFluidHandler delegate, final boolean allowInsert, final boolean allowExtract) {
            this.delegate = delegate;
            this.allowInsert = allowInsert;
            this.allowExtract = allowExtract;
        }
        
        public IFluidTankProperties[] getTankProperties() {
            return Arrays.stream(this.delegate.getTankProperties()).map(x$0 -> new TankPropertiesWrapper(x$0)).toArray(IFluidTankProperties[]::new);
        }
        
        public int fill(final FluidStack fluid, final boolean simulate) {
            return this.allowInsert ? this.delegate.fill(fluid, simulate) : 0;
        }
        
        @Nullable
        public FluidStack drain(final FluidStack fluid, final boolean simulate) {
            return this.allowExtract ? this.delegate.drain(fluid, simulate) : null;
        }
        
        @Nullable
        public FluidStack drain(final int maxDrain, final boolean simulate) {
            return this.allowExtract ? this.delegate.drain(maxDrain, simulate) : null;
        }
        
        private class TankPropertiesWrapper implements IFluidTankProperties
        {
            private final IFluidTankProperties delegateProps;
            
            private TankPropertiesWrapper(final IFluidTankProperties delegateProps) {
                this.delegateProps = delegateProps;
            }
            
            @Nullable
            public FluidStack getContents() {
                return this.delegateProps.getContents();
            }
            
            public int getCapacity() {
                return this.delegateProps.getCapacity();
            }
            
            public boolean canFill() {
                return RestrictedFluidHandler.this.allowInsert && this.delegateProps.canFill();
            }
            
            public boolean canDrain() {
                return RestrictedFluidHandler.this.allowExtract && this.delegateProps.canDrain();
            }
            
            public boolean canFillFluidType(final FluidStack fluidStack) {
                return RestrictedFluidHandler.this.allowInsert && this.delegateProps.canFillFluidType(fluidStack);
            }
            
            public boolean canDrainFluidType(final FluidStack fluidStack) {
                return RestrictedFluidHandler.this.allowExtract && this.delegateProps.canDrainFluidType(fluidStack);
            }
        }
    }
    
    private static class RestrictedFluidTank implements IFluidTank
    {
        private final IFluidTank delegate;
        private final boolean allowInsert;
        private final boolean allowExtract;
        
        private RestrictedFluidTank(final IFluidTank delegate, final boolean allowInsert, final boolean allowExtract) {
            this.delegate = delegate;
            this.allowInsert = allowInsert;
            this.allowExtract = allowExtract;
        }
        
        @Nullable
        public FluidStack getFluid() {
            return this.delegate.getFluid();
        }
        
        public int getFluidAmount() {
            return this.delegate.getFluidAmount();
        }
        
        public int getCapacity() {
            return this.delegate.getCapacity();
        }
        
        public FluidTankInfo getInfo() {
            return this.delegate.getInfo();
        }
        
        public int fill(final FluidStack fluid, final boolean simulate) {
            return this.allowInsert ? this.delegate.fill(fluid, simulate) : 0;
        }
        
        @Nullable
        public FluidStack drain(final int maxDrain, final boolean simulate) {
            return this.allowExtract ? this.delegate.drain(maxDrain, simulate) : null;
        }
    }
    
    private static class TankFluidHandler implements IFluidHandler
    {
        private final IFluidTank tank;
        private final boolean canFill;
        private final boolean canDrain;
        
        public TankFluidHandler(final IFluidTank tank, final boolean canFill, final boolean canDrain) {
            this.tank = tank;
            this.canFill = canFill;
            this.canDrain = canDrain;
        }
        
        public IFluidTankProperties[] getTankProperties() {
            return new IFluidTankProperties[] { (IFluidTankProperties)new FluidTankProperties(this.tank.getFluid(), this.tank.getCapacity(), this.canFill, this.canDrain) };
        }
        
        public int fill(final FluidStack resource, final boolean doFill) {
            return this.canFill ? this.tank.fill(resource, doFill) : 0;
        }
        
        @Nullable
        public FluidStack drain(final FluidStack resource, final boolean doDrain) {
            if (!this.canDrain || resource.amount <= 0 || !FluidHandlerUtils.canFluidsStack(resource, this.tank.getFluid())) {
                return null;
            }
            return this.tank.drain(resource.amount, doDrain);
        }
        
        @Nullable
        public FluidStack drain(final int maxDrain, final boolean doDrain) {
            return this.canDrain ? this.tank.drain(maxDrain, doDrain) : null;
        }
    }
}
