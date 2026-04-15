// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.internal.opts;

import com.zeitheron.hammercore.proxy.RenderProxy_Client;
import com.zeitheron.hammercore.net.PacketContext;
import com.zeitheron.hammercore.net.IPacket;

public class PacketReqOpts implements IPacket
{
    @Override
    public void executeOnClient2(final PacketContext net) {
        RenderProxy_Client.needsClConfigSync = true;
    }
    
    static {
        IPacket.handle(PacketReqOpts.class, PacketReqOpts::new);
    }
}
