// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.fluids;

import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidHandler;

public class DrainOnlyFluidHandlerWrapper implements IFluidHandler
{
    private final IFluidHandler internalFluidHandler;
    
    public DrainOnlyFluidHandlerWrapper(final IFluidHandler internalFluidHandler) {
        this.internalFluidHandler = internalFluidHandler;
    }
    
    public IFluidTankProperties[] getTankProperties() {
        final IFluidTankProperties[] internalTankProperties = this.internalFluidHandler.getTankProperties();
        final IFluidTankProperties[] tankProperties = new IFluidTankProperties[internalTankProperties.length];
        for (int i = 0; i < internalTankProperties.length; ++i) {
            final IFluidTankProperties fluidTankProperties = internalTankProperties[i];
            tankProperties[i] = (IFluidTankProperties)new DrainOnlyFluidPropertiesWrapper(fluidTankProperties);
        }
        return tankProperties;
    }
    
    public int fill(final FluidStack resource, final boolean doFill) {
        return 0;
    }
    
    @Nullable
    public FluidStack drain(final FluidStack resource, final boolean doDrain) {
        return this.internalFluidHandler.drain(resource, doDrain);
    }
    
    @Nullable
    public FluidStack drain(final int maxDrain, final boolean doDrain) {
        return this.internalFluidHandler.drain(maxDrain, doDrain);
    }
    
    private static class DrainOnlyFluidPropertiesWrapper implements IFluidTankProperties
    {
        private final IFluidTankProperties internalTankProperties;
        
        public DrainOnlyFluidPropertiesWrapper(final IFluidTankProperties internalTankProperties) {
            this.internalTankProperties = internalTankProperties;
        }
        
        @Nullable
        public FluidStack getContents() {
            return this.internalTankProperties.getContents();
        }
        
        public int getCapacity() {
            return this.internalTankProperties.getCapacity();
        }
        
        public boolean canFill() {
            return false;
        }
        
        public boolean canDrain() {
            return this.internalTankProperties.canDrain();
        }
        
        public boolean canFillFluidType(final FluidStack fluidStack) {
            return false;
        }
        
        public boolean canDrainFluidType(final FluidStack fluidStack) {
            return this.internalTankProperties.canDrainFluidType(fluidStack);
        }
    }
}
