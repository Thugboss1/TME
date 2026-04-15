// 
// Decompiled by Procyon v0.6.0
// 

package com.prototype.economyutils.common.network.packet;

import com.prototype.economyutils.common.network.NetworkManager;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public abstract class AbstractPacket implements IMessage
{
    public abstract static class PacketHandler<T extends AbstractPacket> implements IMessageHandler<T, IMessage>
    {
        private final NetworkManager networkManager;
        
        public PacketHandler() {
            this.networkManager = null;
        }
        
        public PacketHandler(final NetworkManager networkManager) {
            this.networkManager = networkManager;
        }
        
        public NetworkManager getNetworkManager() {
            return this.networkManager;
        }
    }
}
