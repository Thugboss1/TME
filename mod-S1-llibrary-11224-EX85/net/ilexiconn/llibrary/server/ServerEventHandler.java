// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server;

import net.ilexiconn.llibrary.server.world.WorldDataHandler;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraft.world.WorldServer;
import java.util.function.Consumer;
import net.minecraftforge.common.DimensionManager;
import java.util.Map;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.ilexiconn.llibrary.server.network.PropertiesMessage;
import net.ilexiconn.llibrary.server.entity.PropertiesTracker;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.ilexiconn.llibrary.LLibrary;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.event.entity.player.PlayerEvent;
import java.lang.reflect.Constructor;
import java.util.Iterator;
import net.ilexiconn.llibrary.server.entity.EntityProperties;
import net.ilexiconn.llibrary.server.entity.EntityPropertiesHandler;
import net.ilexiconn.llibrary.server.capability.EntityDataHandler;
import net.ilexiconn.llibrary.server.capability.IEntityDataCapability;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.List;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.ilexiconn.llibrary.server.capability.EntityDataCapabilityImplementation;
import net.minecraftforge.fml.common.eventhandler.Event;
import java.util.Collection;
import net.ilexiconn.llibrary.server.event.CollectEntityDataEvent;
import net.minecraftforge.common.MinecraftForge;
import net.ilexiconn.llibrary.server.capability.IEntityData;
import java.util.ArrayList;
import net.minecraft.entity.Entity;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraft.util.ResourceLocation;

public enum ServerEventHandler
{
    INSTANCE;
    
    private static final ResourceLocation EXTENDED_DATA_ID;
    private int updateTimer;
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onAttachCapabilities(final AttachCapabilitiesEvent<Entity> event) {
        final List<IEntityData> collectedData = new ArrayList<IEntityData>();
        MinecraftForge.EVENT_BUS.post((Event)new CollectEntityDataEvent((Entity)event.getObject(), collectedData));
        event.addCapability(ServerEventHandler.EXTENDED_DATA_ID, (ICapabilityProvider)new EntityDataCapabilityImplementation(collectedData));
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onFinishAttachCapabilities(final AttachCapabilitiesEvent<Entity> event) {
        final ICapabilityProvider extendedData = event.getCapabilities().get(ServerEventHandler.EXTENDED_DATA_ID);
        if (extendedData instanceof IEntityDataCapability) {
            EntityDataHandler.INSTANCE.putQueuedData((Entity)event.getObject(), (IEntityDataCapability)extendedData);
        }
        else {
            EntityDataHandler.INSTANCE.releaseQueuedData((Entity)event.getObject());
        }
    }
    
    @SubscribeEvent
    public void onCollectEntityData(final CollectEntityDataEvent event) {
        final Entity entity = event.getEntity();
        final boolean cached = EntityPropertiesHandler.INSTANCE.hasEntityInCache(entity.getClass());
        final List<String> entityPropertiesIDCache = cached ? null : new ArrayList<String>();
        EntityPropertiesHandler.INSTANCE.getRegisteredProperties().filter(propEntry -> propEntry.getKey().isAssignableFrom(entity.getClass())).forEach(propEntry -> {
            propEntry.getValue().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Class<? extends EntityProperties> propClass = iterator.next();
                try {
                    final Constructor<? extends EntityProperties> constructor = propClass.getConstructor((Class<?>[])new Class[0]);
                    final EntityProperties prop = (EntityProperties)constructor.newInstance(new Object[0]);
                    final String propID = prop.getID();
                    event.registerData((IEntityData<Entity>)prop);
                    if (!cached) {
                        entityPropertiesIDCache.add(propID);
                    }
                    else {
                        continue;
                    }
                }
                catch (final Exception ex) {
                    ex.printStackTrace();
                }
            }
            return;
        });
        if (!cached) {
            EntityPropertiesHandler.INSTANCE.addEntityToCache(entity.getClass(), entityPropertiesIDCache);
        }
    }
    
    @SubscribeEvent
    public void onPlayerClone(final PlayerEvent.Clone event) {
        final NBTTagCompound compound = new NBTTagCompound();
        final IEntityDataCapability originalCap = (IEntityDataCapability)event.getOriginal().getCapability((Capability)LLibrary.ENTITY_DATA_CAPABILITY, (EnumFacing)null);
        final IEntityDataCapability newCap = (IEntityDataCapability)event.getEntityPlayer().getCapability((Capability)LLibrary.ENTITY_DATA_CAPABILITY, (EnumFacing)null);
        if (originalCap != null && newCap != null) {
            originalCap.saveToNBT(compound);
            newCap.loadFromNBT(compound);
        }
    }
    
    @SubscribeEvent
    public void onEntityUpdate(final LivingEvent.LivingUpdateEvent event) {
        if (event.getEntity().field_70170_p.field_72995_K || !(event.getEntity() instanceof EntityPlayerMP)) {
            return;
        }
        final EntityPlayerMP player = (EntityPlayerMP)event.getEntity();
        final List<PropertiesTracker<?>> trackers = EntityPropertiesHandler.INSTANCE.getEntityTrackers(player);
        if (trackers != null && trackers.size() > 0) {
            boolean hasPlayer = false;
            for (final PropertiesTracker<?> tracker : trackers) {
                if (hasPlayer = (tracker.getEntity() == player)) {
                    break;
                }
            }
            if (!hasPlayer) {
                EntityPropertiesHandler.INSTANCE.addTracker(player, player);
            }
            for (final PropertiesTracker<?> tracker : trackers) {
                tracker.updateTracker();
                if (tracker.isTrackerReady()) {
                    tracker.onSync();
                    final PropertiesMessage message = new PropertiesMessage(tracker, (Entity)tracker.getEntity());
                    LLibrary.NETWORK_WRAPPER.sendTo((IMessage)message, player);
                    tracker.reset();
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onJoinWorld(final EntityJoinWorldEvent event) {
        if (!event.getWorld().field_72995_K && event.getEntity() instanceof EntityPlayerMP) {
            final EntityPlayerMP player = (EntityPlayerMP)event.getEntity();
            EntityPropertiesHandler.INSTANCE.addTracker(player, player);
        }
    }
    
    @SubscribeEvent
    public void onEntityStartTracking(final PlayerEvent.StartTracking event) {
        if (event.getEntityPlayer() instanceof EntityPlayerMP) {
            EntityPropertiesHandler.INSTANCE.addTracker((EntityPlayerMP)event.getEntityPlayer(), event.getTarget());
        }
    }
    
    @SubscribeEvent
    public void onEntityStopTracking(final PlayerEvent.StopTracking event) {
        if (event.getEntityPlayer() instanceof EntityPlayerMP) {
            EntityPropertiesHandler.INSTANCE.removeTracker((EntityPlayerMP)event.getEntityPlayer(), event.getTarget());
        }
    }
    
    @SubscribeEvent
    public void onServerTickEvent(final TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            ++this.updateTimer;
            if (this.updateTimer > 20) {
                this.updateTimer = 0;
                final Iterator<Map.Entry<EntityPlayerMP, List<PropertiesTracker<?>>>> iterator = EntityPropertiesHandler.INSTANCE.getTrackerIterator();
                while (iterator.hasNext()) {
                    final Map.Entry<EntityPlayerMP, List<PropertiesTracker<?>>> trackerEntry = iterator.next();
                    final EntityPlayerMP player = trackerEntry.getKey();
                    final WorldServer playerWorld = DimensionManager.getWorld(player.field_71093_bK);
                    if (player == null || player.field_70128_L || playerWorld == null || !playerWorld.field_72996_f.contains(player)) {
                        trackerEntry.getValue().forEach(PropertiesTracker::removeTracker);
                        iterator.remove();
                    }
                    else {
                        final Iterator<PropertiesTracker<?>> it = trackerEntry.getValue().iterator();
                        while (it.hasNext()) {
                            final PropertiesTracker tracker = it.next();
                            final Entity entity = tracker.getEntity();
                            final WorldServer entityWorld = DimensionManager.getWorld(entity.field_71093_bK);
                            if (entity == null || entity.field_70128_L || entityWorld == null || !entityWorld.field_72996_f.contains(entity)) {
                                it.remove();
                                tracker.removeTracker();
                            }
                        }
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onWorldLoad(final WorldEvent.Load event) {
        if (!event.getWorld().field_72995_K) {
            WorldDataHandler.INSTANCE.loadWorldData(event.getWorld().func_72860_G(), event.getWorld());
        }
    }
    
    @SubscribeEvent
    public void onWorldSave(final WorldEvent.Save event) {
        if (!event.getWorld().field_72995_K) {
            WorldDataHandler.INSTANCE.saveWorldData(event.getWorld().func_72860_G(), event.getWorld());
        }
    }
    
    static {
        EXTENDED_DATA_ID = new ResourceLocation("llibrary", "ExtendedEntityDataCapability");
    }
}
