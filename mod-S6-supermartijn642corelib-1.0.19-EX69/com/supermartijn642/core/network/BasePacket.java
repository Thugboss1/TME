// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.core.network;

import net.minecraft.network.PacketBuffer;

public interface BasePacket
{
    void write(final PacketBuffer p0);
    
    void read(final PacketBuffer p0);
    
    default boolean verify(final PacketContext context) {
        return true;
    }
    
    void handle(final PacketContext p0);
}
