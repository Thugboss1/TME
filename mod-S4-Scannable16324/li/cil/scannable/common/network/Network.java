// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.common.network;

import li.cil.scannable.common.config.ServerSettings;
import li.cil.scannable.common.config.Settings;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.common.MinecraftForge;
import li.cil.scannable.common.network.message.MessageStructureResponse;
import li.cil.scannable.client.network.handler.MessageHandlerStructureResponse;
import li.cil.scannable.common.network.message.MessageStructureRequest;
import li.cil.scannable.common.network.handler.MessageHandlerStructureRequest;
import net.minecraftforge.fml.relauncher.Side;
import li.cil.scannable.common.network.message.MessageConfig;
import li.cil.scannable.client.network.handler.MessageHandlerConfig;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;

public enum Network
{
    INSTANCE;
    
    private SimpleNetworkWrapper wrapper;
    
    public void init() {
        (this.wrapper = NetworkRegistry.INSTANCE.newSimpleChannel("scannable")).registerMessage((Class)MessageHandlerConfig.class, (Class)MessageConfig.class, Messages.Config.ordinal(), Side.CLIENT);
        this.wrapper.registerMessage((Class)MessageHandlerStructureRequest.class, (Class)MessageStructureRequest.class, Messages.StructureRequest.ordinal(), Side.SERVER);
        this.wrapper.registerMessage((Class)MessageHandlerStructureResponse.class, (Class)MessageStructureResponse.class, Messages.StructureResponse.ordinal(), Side.CLIENT);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    public SimpleNetworkWrapper getWrapper() {
        return this.wrapper;
    }
    
    @SubscribeEvent
    public void onPlayerLoggedIn(final PlayerEvent.PlayerLoggedInEvent event) {
        if (event.player instanceof EntityPlayerMP) {
            this.getWrapper().sendTo((IMessage)new MessageConfig(), (EntityPlayerMP)event.player);
        }
    }
    
    @SubscribeEvent
    public void onClientDisconnectionFromServer(final FMLNetworkEvent.ClientDisconnectionFromServerEvent event) {
        Settings.setServerSettings(null);
    }
    
    private enum Messages
    {
        Config, 
        StructureRequest, 
        StructureResponse;
    }
}
