// 
// Decompiled by Procyon v0.6.0
// 

package cofh.redstoneflux.util;

import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.energy.IEnergyStorage;
import cofh.redstoneflux.api.IEnergyContainerItem;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.capabilities.ICapabilityProvider;

public class EnergyContainerItemWrapper implements ICapabilityProvider
{
    final ItemStack stack;
    final IEnergyContainerItem container;
    final boolean canExtract;
    final boolean canReceive;
    final IEnergyStorage energyCap;
    
    public EnergyContainerItemWrapper(final ItemStack stackIn, final IEnergyContainerItem containerIn, final boolean extractIn, final boolean receiveIn) {
        this.stack = stackIn;
        this.container = containerIn;
        this.canExtract = extractIn;
        this.canReceive = receiveIn;
        this.energyCap = (IEnergyStorage)new IEnergyStorage() {
            public int receiveEnergy(final int maxReceive, final boolean simulate) {
                return EnergyContainerItemWrapper.this.container.receiveEnergy(EnergyContainerItemWrapper.this.stack, maxReceive, simulate);
            }
            
            public int extractEnergy(final int maxExtract, final boolean simulate) {
                return EnergyContainerItemWrapper.this.container.extractEnergy(EnergyContainerItemWrapper.this.stack, maxExtract, simulate);
            }
            
            public int getEnergyStored() {
                return EnergyContainerItemWrapper.this.container.getEnergyStored(EnergyContainerItemWrapper.this.stack);
            }
            
            public int getMaxEnergyStored() {
                return EnergyContainerItemWrapper.this.container.getMaxEnergyStored(EnergyContainerItemWrapper.this.stack);
            }
            
            public boolean canExtract() {
                return EnergyContainerItemWrapper.this.canExtract;
            }
            
            public boolean canReceive() {
                return EnergyContainerItemWrapper.this.canReceive;
            }
        };
    }
    
    public EnergyContainerItemWrapper(final ItemStack stackIn, final IEnergyContainerItem containerIn) {
        this(stackIn, containerIn, true, true);
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing from) {
        return capability == CapabilityEnergy.ENERGY;
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing from) {
        if (!this.hasCapability(capability, from)) {
            return null;
        }
        return (T)CapabilityEnergy.ENERGY.cast((Object)this.energyCap);
    }
}
