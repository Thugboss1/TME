// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.zlib.tileentities;

import net.minecraft.nbt.NBTTagCompound;

public interface ITilePacketHandler
{
    void onServerMessageReceived(final NBTTagCompound p0);
    
    void onClientMessageReceived(final NBTTagCompound p0);
}
