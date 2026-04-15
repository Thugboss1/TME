// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

import com.rwtema.extrautils2.network.XUPacketBuffer;

public interface IPacketSerializable
{
    void writeToPacket(final XUPacketBuffer p0);
    
    void readFromPacket(final XUPacketBuffer p0);
}
