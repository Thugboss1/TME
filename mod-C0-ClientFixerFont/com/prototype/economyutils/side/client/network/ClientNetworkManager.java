// 
// Decompiled by Procyon v0.6.0
// 

package com.prototype.economyutils.side.client.network;

import com.prototype.economyutils.side.client.proxy.ClientHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import com.prototype.economyutils.common.network.packet.PacketRequest;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.prototype.economyutils.common.network.NetworkManager;

@SideOnly(Side.CLIENT)
public final class ClientNetworkManager extends NetworkManager
{
    @Override
    public IMessage handleRequest(final PacketRequest message, final MessageContext ctx) {
        ClientHandler.post(message.getClasses(), message.getTimeout());
        return super.handleRequest(message, ctx);
    }
}
