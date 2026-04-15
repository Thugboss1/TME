// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.internal;

import net.minecraftforge.fml.common.eventhandler.Event;
import com.zeitheron.hammercore.event.PlayerLoadReadyEvent;
import net.minecraftforge.common.MinecraftForge;
import com.zeitheron.hammercore.net.PacketContext;
import com.zeitheron.hammercore.net.MainThreaded;
import com.zeitheron.hammercore.net.IPacket;

@MainThreaded
public class PacketPlayerReady implements IPacket
{
    @Override
    public void executeOnServer2(final PacketContext net) {
        MinecraftForge.EVENT_BUS.post((Event)new PlayerLoadReadyEvent(net.getSender()));
    }
    
    static {
        IPacket.handle(PacketPlayerReady.class, PacketPlayerReady::new);
    }
}
