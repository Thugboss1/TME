// 
// Decompiled by Procyon v0.6.0
// 

package com.artemis.artemislib.compatibilities.sizeCap;

import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;

public class SizeCapPro implements ICapabilitySerializable<NBTTagCompound>
{
    private ISizeCap capabilitySize;
    @CapabilityInject(ISizeCap.class)
    public static final Capability<ISizeCap> sizeCapability;
    
    public SizeCapPro() {
        this.capabilitySize = null;
        this.capabilitySize = new SizeDefaultCap();
    }
    
    public SizeCapPro(final ISizeCap capability) {
        this.capabilitySize = null;
        this.capabilitySize = capability;
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return capability == SizeCapPro.sizeCapability;
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (SizeCapPro.sizeCapability != null && capability == SizeCapPro.sizeCapability) {
            return (T)this.capabilitySize;
        }
        return null;
    }
    
    public NBTTagCompound serializeNBT() {
        return this.capabilitySize.saveNBT();
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        this.capabilitySize.loadNBT(nbt);
    }
    
    static {
        sizeCapability = null;
    }
}
