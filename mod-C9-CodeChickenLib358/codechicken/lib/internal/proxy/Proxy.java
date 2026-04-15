// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.internal.proxy;

import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import codechicken.lib.packet.IHandshakeHandler;
import codechicken.lib.packet.PacketCustom;
import codechicken.lib.internal.network.ServerHandshakeHandler;
import codechicken.lib.internal.network.PacketDispatcher;

public class Proxy
{
    public void preInit() {
        PacketCustom.assignHandshakeHandler(PacketDispatcher.NET_CHANNEL, new ServerHandshakeHandler());
    }
    
    public void init() {
    }
    
    public void postInit() {
    }
    
    public void loadConfig() {
    }
    
    public void serverStarting(final FMLServerStartingEvent event) {
    }
    
    public boolean isClient() {
        return false;
    }
}
