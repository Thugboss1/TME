// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.p2p;

import com.zeitheron.hammercore.net.PacketContext;
import net.minecraft.nbt.NBTTagCompound;

public interface ITask
{
    void writeToNBT(final NBTTagCompound p0);
    
    void readFromNBT(final NBTTagCompound p0);
    
    void execute(final PacketContext p0);
}
