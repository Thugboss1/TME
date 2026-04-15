// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.machine;

import hellfirepvp.modularmachinery.common.util.IEnergyHandler;
import hellfirepvp.modularmachinery.common.util.HybridTank;
import hellfirepvp.modularmachinery.common.lib.ComponentTypesMM;
import hellfirepvp.modularmachinery.common.util.IOInventory;
import hellfirepvp.modularmachinery.common.crafting.ComponentType;

public abstract class MachineComponent<T>
{
    private final IOType ioType;
    
    public MachineComponent(final IOType ioType) {
        this.ioType = ioType;
    }
    
    public final IOType getIOType() {
        return this.ioType;
    }
    
    public abstract ComponentType getComponentType();
    
    public abstract T getContainerProvider();
    
    public abstract static class ItemBus extends MachineComponent<IOInventory>
    {
        public ItemBus(final IOType ioType) {
            super(ioType);
        }
        
        @Override
        public ComponentType getComponentType() {
            return ComponentTypesMM.COMPONENT_ITEM;
        }
    }
    
    public abstract static class FluidHatch extends MachineComponent<HybridTank>
    {
        public FluidHatch(final IOType ioType) {
            super(ioType);
        }
        
        @Override
        public ComponentType getComponentType() {
            return ComponentTypesMM.COMPONENT_FLUID;
        }
    }
    
    public abstract static class EnergyHatch extends MachineComponent<IEnergyHandler>
    {
        public EnergyHatch(final IOType ioType) {
            super(ioType);
        }
        
        @Override
        public ComponentType getComponentType() {
            return ComponentTypesMM.COMPONENT_ENERGY;
        }
    }
}
