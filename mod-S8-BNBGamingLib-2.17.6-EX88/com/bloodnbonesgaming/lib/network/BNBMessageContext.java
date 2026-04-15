// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.network;

import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.network.INetHandler;

public class BNBMessageContext
{
    public final INetHandler netHandler;
    public final Side side;
    
    public BNBMessageContext(final INetHandler netHandler, final Side side) {
        this.netHandler = netHandler;
        this.side = side;
    }
    
    public NetHandlerPlayServer getServerHandler() {
        return (NetHandlerPlayServer)this.netHandler;
    }
    
    public NetHandlerPlayClient getClientHandler() {
        return (NetHandlerPlayClient)this.netHandler;
    }
}
