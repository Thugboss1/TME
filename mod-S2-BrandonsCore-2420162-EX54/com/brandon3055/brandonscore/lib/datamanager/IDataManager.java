// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib.datamanager;

import net.minecraft.nbt.NBTTagCompound;
import codechicken.lib.data.MCDataInput;
import codechicken.lib.packet.PacketCustom;

public interface IDataManager
{
    void detectAndSendChanges();
    
    PacketCustom createSyncPacket();
    
    void receiveSyncData(final MCDataInput p0);
    
    IManagedData getDataByName(final String p0);
    
    IManagedData getDataByIndex(final int p0);
    
    void writeToNBT(final NBTTagCompound p0);
    
    void readFromNBT(final NBTTagCompound p0);
}
