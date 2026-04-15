// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.sync.network;

import net.minecraft.entity.player.EntityPlayerMP;
import appeng.core.sync.AppEngPacket;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.network.ThreadQuickExitException;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.FMLEventChannel;

public class NetworkHandler
{
    private static NetworkHandler instance;
    private final FMLEventChannel ec;
    private final String myChannelName;
    private final IPacketHandler clientHandler;
    private final IPacketHandler serveHandler;
    
    public NetworkHandler(final String channelName) {
        FMLCommonHandler.instance().bus().register((Object)this);
        final NetworkRegistry instance = NetworkRegistry.INSTANCE;
        this.myChannelName = channelName;
        (this.ec = instance.newEventDrivenChannel(channelName)).register((Object)this);
        this.clientHandler = this.createClientSide();
        this.serveHandler = this.createServerSide();
    }
    
    public static void init(final String channelName) {
        NetworkHandler.instance = new NetworkHandler(channelName);
    }
    
    public static NetworkHandler instance() {
        return NetworkHandler.instance;
    }
    
    private IPacketHandler createClientSide() {
        try {
            return new AppEngClientPacketHandler();
        }
        catch (final Throwable t) {
            return null;
        }
    }
    
    private IPacketHandler createServerSide() {
        try {
            return new AppEngServerPacketHandler();
        }
        catch (final Throwable t) {
            return null;
        }
    }
    
    @SubscribeEvent
    public void serverPacket(final FMLNetworkEvent.ServerCustomPacketEvent ev) {
        final NetHandlerPlayServer srv = (NetHandlerPlayServer)ev.getPacket().handler();
        if (this.serveHandler != null) {
            try {
                this.serveHandler.onPacketData(null, ev.getHandler(), ev.getPacket(), (EntityPlayer)srv.field_147369_b);
            }
            catch (final ThreadQuickExitException ex) {}
        }
    }
    
    @SubscribeEvent
    public void clientPacket(final FMLNetworkEvent.ClientCustomPacketEvent ev) {
        if (this.clientHandler != null) {
            try {
                this.clientHandler.onPacketData(null, ev.getHandler(), ev.getPacket(), null);
            }
            catch (final ThreadQuickExitException ex) {}
        }
    }
    
    public String getChannel() {
        return this.myChannelName;
    }
    
    public void sendToAll(final AppEngPacket message) {
        this.ec.sendToAll(message.getProxy());
    }
    
    public void sendTo(final AppEngPacket message, final EntityPlayerMP player) {
        this.ec.sendTo(message.getProxy(), player);
    }
    
    public void sendToAllAround(final AppEngPacket message, final NetworkRegistry.TargetPoint point) {
        this.ec.sendToAllAround(message.getProxy(), point);
    }
    
    public void sendToDimension(final AppEngPacket message, final int dimensionId) {
        this.ec.sendToDimension(message.getProxy(), dimensionId);
    }
    
    public void sendToServer(final AppEngPacket message) {
        this.ec.sendToServer(message.getProxy());
    }
}
