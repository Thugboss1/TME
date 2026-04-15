// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings;

import me.paulf.wings.util.CapabilityProviders;
import java.util.function.Consumer;
import net.minecraft.entity.Entity;
import me.paulf.wings.server.net.clientbound.MessageSyncFlight;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.eventhandler.Event;
import me.paulf.wings.server.flight.ConstructWingsAccessorEvent;
import me.paulf.wings.util.ModConfigSaver;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.network.Packet;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import me.paulf.wings.server.net.clientbound.MessageSetWingSettings;
import me.paulf.wings.server.config.WingsItemsConfig;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import net.minecraftforge.common.MinecraftForge;
import me.paulf.wings.server.fix.WingsFixes;
import me.paulf.wings.server.dreamcatcher.Playable;
import me.paulf.wings.server.dreamcatcher.InSomniable;
import me.paulf.wings.server.apparatus.SimpleFlightApparatus;
import me.paulf.wings.server.apparatus.FlightApparatus;
import java.util.concurrent.Callable;
import net.minecraftforge.common.capabilities.Capability;
import me.paulf.wings.server.flight.FlightDefault;
import me.paulf.wings.util.SimpleStorage;
import me.paulf.wings.server.flight.Flight;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraft.entity.EntityLivingBase;
import me.paulf.wings.util.ItemAccessor;
import me.paulf.wings.server.net.Network;

public abstract class Proxy
{
    protected final Network network;
    private ItemAccessor<EntityLivingBase> wingsAccessor;
    
    public Proxy() {
        this.network = new Network();
        this.wingsAccessor = ItemAccessor.none();
    }
    
    public void preinit() {
        CapabilityManager.INSTANCE.register((Class)Flight.class, (Capability.IStorage)SimpleStorage.ofVoid(), (Callable)FlightDefault::new);
        CapabilityManager.INSTANCE.register((Class)FlightApparatus.class, (Capability.IStorage)SimpleStorage.ofVoid(), (Callable)SimpleFlightApparatus.builder()::build);
        CapabilityManager.INSTANCE.register((Class)InSomniable.class, (Capability.IStorage)SimpleStorage.ofVoid(), (Callable)InSomniable::new);
        CapabilityManager.INSTANCE.register((Class)Playable.class, (Capability.IStorage)SimpleStorage.ofVoid(), (Callable)Playable::new);
        WingsFixes.register();
        MinecraftForge.EVENT_BUS.register((Object)new Object() {
            @SubscribeEvent
            public void onClientConnectedEvent(final FMLNetworkEvent.ServerConnectionFromClientEvent event) {
                ((NetHandlerPlayServer)event.getHandler()).func_147359_a((Packet)Proxy.this.network.createPacket((IMessage)new MessageSetWingSettings(WingsItemsConfig.createWingAttributes())));
            }
        });
        MinecraftForge.EVENT_BUS.register((Object)ModConfigSaver.create("wings"));
    }
    
    protected void init() {
        final ConstructWingsAccessorEvent event = new ConstructWingsAccessorEvent();
        MinecraftForge.EVENT_BUS.post((Event)event);
        this.wingsAccessor = event.build();
    }
    
    public void addFlightListeners(final EntityPlayer player, final Flight instance) {
        if (player instanceof EntityPlayerMP) {
            instance.registerFlyingListener(isFlying -> player.field_71075_bZ.field_75101_c = isFlying);
            instance.registerFlyingListener(isFlying -> {
                if (isFlying) {
                    player.func_184210_p();
                }
                return;
            });
            final Flight.Notifier notifier = Flight.Notifier.of(() -> this.network.sendToPlayer((IMessage)new MessageSyncFlight(player, instance), (EntityPlayerMP)player), p -> this.network.sendToPlayer((IMessage)new MessageSyncFlight(player, instance), p), () -> this.network.sendToAllTracking((IMessage)new MessageSyncFlight(player, instance), (Entity)player));
            instance.registerSyncListener(players -> players.notify(notifier));
        }
    }
    
    public final ItemAccessor<EntityLivingBase> getWingsAccessor() {
        return this.wingsAccessor;
    }
    
    public abstract Consumer<CapabilityProviders.CompositeBuilder> createAvianWings(final String p0);
    
    public abstract Consumer<CapabilityProviders.CompositeBuilder> createInsectoidWings(final String p0);
}
