// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.util;

import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import cofh.core.util.helpers.ServerHelper;
import cofh.thermaldynamics.multiblock.ISingleTick;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;
import net.minecraft.world.World;
import java.util.WeakHashMap;

public class TickHandler
{
    public static final TickHandler INSTANCE;
    public static final WeakHashMap<World, WorldGridList> HANDLERS;
    public static final LinkedHashSet<WeakReference<ISingleTick>> MULTI_BLOCKS_TO_CALCULATE;
    
    public static void addMultiBlockToCalculate(final ISingleTick multiBlock) {
        if (multiBlock.world() != null) {
            if (ServerHelper.isServerWorld(multiBlock.world())) {
                getTickHandler(multiBlock.world()).tickingBlocks.add(multiBlock);
            }
        }
        else {
            addMultiBlockToNextTickBatch(multiBlock);
        }
    }
    
    public static void addMultiBlockToNextTickBatch(final ISingleTick multiBlock) {
        synchronized (TickHandler.MULTI_BLOCKS_TO_CALCULATE) {
            TickHandler.MULTI_BLOCKS_TO_CALCULATE.add(new WeakReference<ISingleTick>(multiBlock));
        }
    }
    
    public static WorldGridList getTickHandler(final World world) {
        if (ServerHelper.isClientWorld(world)) {
            throw new IllegalStateException("World Grid called Client-side");
        }
        synchronized (TickHandler.HANDLERS) {
            WorldGridList worldGridList = TickHandler.HANDLERS.get(world);
            if (worldGridList != null) {
                return worldGridList;
            }
            worldGridList = new WorldGridList(world);
            TickHandler.HANDLERS.put(world, worldGridList);
            return worldGridList;
        }
    }
    
    @SubscribeEvent
    public void onServerTick(final TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        synchronized (TickHandler.MULTI_BLOCKS_TO_CALCULATE) {
            if (!TickHandler.MULTI_BLOCKS_TO_CALCULATE.isEmpty()) {
                final Iterator<WeakReference<ISingleTick>> iterator = TickHandler.MULTI_BLOCKS_TO_CALCULATE.iterator();
                while (iterator.hasNext()) {
                    final ISingleTick multiBlock = iterator.next().get();
                    if (multiBlock == null) {
                        iterator.remove();
                    }
                    else {
                        if (multiBlock.world() == null) {
                            continue;
                        }
                        if (ServerHelper.isServerWorld(multiBlock.world())) {
                            getTickHandler(multiBlock.world()).tickingBlocks.add(multiBlock);
                        }
                        iterator.remove();
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public void tick(final TickEvent.WorldTickEvent event) {
        synchronized (TickHandler.HANDLERS) {
            final WorldGridList worldGridList = TickHandler.HANDLERS.get(event.world);
            if (worldGridList == null) {
                return;
            }
            if (event.phase == TickEvent.Phase.START) {
                worldGridList.tickStart();
            }
            else {
                worldGridList.tickEnd();
            }
        }
    }
    
    @SubscribeEvent
    public void worldUnload(final WorldEvent.Unload event) {
        final World world = event.getWorld();
        if (world.field_72995_K) {
            return;
        }
        synchronized (TickHandler.HANDLERS) {
            TickHandler.HANDLERS.remove(world);
            TickHandler.HANDLERS.isEmpty();
        }
        synchronized (TickHandler.MULTI_BLOCKS_TO_CALCULATE) {
            if (!TickHandler.MULTI_BLOCKS_TO_CALCULATE.isEmpty()) {
                final Iterator<WeakReference<ISingleTick>> iterator = TickHandler.MULTI_BLOCKS_TO_CALCULATE.iterator();
                while (iterator.hasNext()) {
                    final ISingleTick multiBlock = iterator.next().get();
                    if (multiBlock == null || multiBlock.world() == world) {
                        iterator.remove();
                    }
                }
            }
        }
    }
    
    static {
        INSTANCE = new TickHandler();
        HANDLERS = new WeakHashMap<World, WorldGridList>();
        MULTI_BLOCKS_TO_CALCULATE = new LinkedHashSet<WeakReference<ISingleTick>>();
    }
}
