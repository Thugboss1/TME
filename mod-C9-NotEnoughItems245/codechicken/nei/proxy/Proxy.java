// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.proxy;

import net.minecraftforge.fml.common.event.FMLLoadCompleteEvent;
import codechicken.nei.handler.MagnetModeHandler;
import codechicken.nei.widget.action.NEIActions;
import codechicken.nei.ServerHandler;
import codechicken.lib.packet.ICustomPacketHandler;
import codechicken.lib.packet.PacketCustom;
import codechicken.nei.network.NEIServerPacketHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import codechicken.nei.handler.NEIServerEventHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

public class Proxy
{
    public void preInit(final FMLPreInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register((Object)new NEIServerEventHandler());
    }
    
    public void init(final FMLInitializationEvent event) {
        PacketCustom.assignHandler((Object)"NEI", (ICustomPacketHandler)new NEIServerPacketHandler());
        MinecraftForge.EVENT_BUS.register((Object)ServerHandler.INSTANCE);
        NEIActions.init();
        MinecraftForge.EVENT_BUS.register((Object)MagnetModeHandler.INSTANCE);
    }
    
    public RuntimeException throwCME(final String message) {
        throw new RuntimeException(message);
    }
    
    public void loadComplete(final FMLLoadCompleteEvent event) {
    }
}
