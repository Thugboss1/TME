// 
// Decompiled by Procyon v0.6.0
// 

package org.rhino.vkfeed.event;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.rhino.vkfeed.content.Feed;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ConnectEventHandler
{
    @SubscribeEvent
    public void onClientConnectedToServerEvent(final FMLNetworkEvent.ClientConnectedToServerEvent event) {
        Feed.show("http://ex-server.ru/mods/vkfeed/configuration.xml");
    }
    
    @SubscribeEvent
    public void onClientDisconnectionFromServerEvent(final FMLNetworkEvent.ClientDisconnectionFromServerEvent event) {
        Feed.destroy();
    }
}
