// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.interblock;

import com.rwtema.extrautils2.network.XUPacketBuffer;
import net.minecraft.nbt.NBTTagCompound;
import com.rwtema.extrautils2.entity.chunkdata.ChunkDataModuleManager;

public class ProtectionHandler extends ChunkDataModuleManager<ProtectionData>
{
    @Override
    public ProtectionData getCachedBlank() {
        return null;
    }
    
    @Override
    public ProtectionData createBlank() {
        return null;
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound base, final ProtectionData protectionData) {
    }
    
    @Override
    public ProtectionData readFromNBT(final NBTTagCompound tag) {
        return null;
    }
    
    @Override
    public void writeData(final ProtectionData value, final XUPacketBuffer buffer) {
    }
    
    @Override
    public void readData(final ProtectionData value, final XUPacketBuffer buffer) {
    }
    
    public static class ProtectionData
    {
    }
}
