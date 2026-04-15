// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.flight;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.function.Supplier;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.nbt.NBTBase;
import me.paulf.wings.util.NBTSerializer;
import net.minecraft.util.ResourceLocation;
import me.paulf.wings.WingsMod;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import java.util.function.Predicate;
import java.util.function.BiConsumer;
import net.minecraft.entity.Entity;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.player.EntityPlayer;
import me.paulf.wings.util.CapabilityHolder;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "wings")
public final class Flights
{
    private static final CapabilityHolder<EntityPlayer, Flight, CapabilityHolder.State<EntityPlayer, Flight>> HOLDER;
    
    private Flights() {
    }
    
    public static boolean has(final EntityPlayer player) {
        return Flights.HOLDER.state().has(player, null);
    }
    
    @Nullable
    public static Flight get(final EntityPlayer player) {
        return Flights.HOLDER.state().get(player, null);
    }
    
    @CapabilityInject(Flight.class)
    static void inject(final Capability<Flight> capability) {
        Flights.HOLDER.inject(capability);
    }
    
    public static void ifPlayer(final Entity entity, final BiConsumer<EntityPlayer, Flight> action) {
        ifPlayer(entity, e -> true, action);
    }
    
    public static void ifPlayer(final Entity entity, final Predicate<EntityPlayer> condition, final BiConsumer<EntityPlayer, Flight> action) {
        final EntityPlayer player;
        final Flight flight;
        if (entity instanceof EntityPlayer && (flight = get(player = (EntityPlayer)entity)) != null && condition.test(player)) {
            action.accept(player, flight);
        }
    }
    
    @SubscribeEvent
    public static void onAttachCapabilities(final AttachCapabilitiesEvent<Entity> event) {
        final Entity entity = (Entity)event.getObject();
        if (entity instanceof EntityPlayer) {
            final Supplier<FlightDefault> factory = () -> {
                final FlightDefault flight2 = new FlightDefault();
                WingsMod.instance().addFlightListeners((EntityPlayer)entity, flight2);
                return flight2;
            };
            final FlightDefault flight = factory.get();
            event.addCapability(new ResourceLocation("wings", "flight"), Flights.HOLDER.state().providerBuilder(flight).serializedBy((NBTSerializer<FlightDefault, NBTBase>)new FlightDefault.Serializer(factory)).build());
            MinecraftForge.EVENT_BUS.post((Event)AttachFlightCapabilityEvent.create(event, flight));
        }
    }
    
    @SubscribeEvent
    public static void onPlayerClone(final PlayerEvent.Clone event) {
        final Flight oldInstance = get(event.getOriginal());
        final Flight newInstance;
        if (oldInstance != null && (newInstance = get(event.getEntityPlayer())) != null) {
            oldInstance.clone(newInstance);
        }
    }
    
    @SubscribeEvent
    public static void onPlayerRespawn(final net.minecraftforge.fml.common.gameevent.PlayerEvent.PlayerRespawnEvent event) {
        final Flight flight = get(event.player);
        if (flight != null) {
            flight.sync(Flight.PlayerSet.ofSelf());
        }
    }
    
    @SubscribeEvent
    public static void onPlayerChangedDimension(final net.minecraftforge.fml.common.gameevent.PlayerEvent.PlayerChangedDimensionEvent event) {
        final Flight flight = get(event.player);
        if (flight != null) {
            flight.sync(Flight.PlayerSet.ofSelf());
        }
    }
    
    @SubscribeEvent
    public static void onPlayerLoggedIn(final net.minecraftforge.fml.common.gameevent.PlayerEvent.PlayerLoggedInEvent event) {
        final Flight flight = get(event.player);
        if (flight != null) {
            flight.sync(Flight.PlayerSet.ofSelf());
        }
    }
    
    @SubscribeEvent
    public static void onPlayerStartTracking(final PlayerEvent.StartTracking event) {
        ifPlayer(event.getTarget(), (player, flight) -> flight.sync(Flight.PlayerSet.ofPlayer((EntityPlayerMP)event.getEntityPlayer())));
    }
    
    static {
        HOLDER = CapabilityHolder.create();
    }
}
