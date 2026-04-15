// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.world.data;

import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.common.capabilities.ICapabilityProvider;

public class ChunkDataProvider implements ICapabilityProvider, INBTSerializable<NBTTagCompound>
{
    public final ChunkData data;
    
    public ChunkDataProvider() {
        this.data = new ChunkData();
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return capability == PerChunkDataManager.CHUNK_DATA;
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        return (T)((capability == PerChunkDataManager.CHUNK_DATA) ? this.data : null);
    }
    
    public NBTTagCompound serializeNBT() {
        return this.data.serializeNBT();
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        this.data.deserializeNBT(nbt);
    }
}
