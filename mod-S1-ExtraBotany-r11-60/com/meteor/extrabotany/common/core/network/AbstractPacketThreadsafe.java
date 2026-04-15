// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.core.network;

import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.network.INetHandler;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraft.client.network.NetHandlerPlayClient;

public abstract class AbstractPacketThreadsafe extends AbstractPacket
{
    @Override
    public final IMessage handleClient(final NetHandlerPlayClient netHandler) {
        FMLCommonHandler.instance().getWorldThread((INetHandler)netHandler).func_152344_a((Runnable)new Runnable() {
            @Override
            public void run() {
                AbstractPacketThreadsafe.this.handleClientSafe(netHandler);
            }
        });
        return null;
    }
    
    @Override
    public final IMessage handleServer(final NetHandlerPlayServer netHandler) {
        FMLCommonHandler.instance().getWorldThread((INetHandler)netHandler).func_152344_a((Runnable)new Runnable() {
            @Override
            public void run() {
                AbstractPacketThreadsafe.this.handleServerSafe(netHandler);
            }
        });
        return null;
    }
    
    public abstract void handleClientSafe(final NetHandlerPlayClient p0);
    
    public abstract void handleServerSafe(final NetHandlerPlayServer p0);
}
