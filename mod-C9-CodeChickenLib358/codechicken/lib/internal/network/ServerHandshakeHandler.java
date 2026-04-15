// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.internal.network;

import codechicken.lib.configuration.ConfigSyncManager;
import net.minecraft.network.NetHandlerPlayServer;
import codechicken.lib.packet.IHandshakeHandler;

public class ServerHandshakeHandler implements IHandshakeHandler
{
    @Override
    public void handshakeReceived(final NetHandlerPlayServer netHandler) {
        ConfigSyncManager.handshakeReceived(netHandler);
    }
}
