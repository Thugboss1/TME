// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.world;

import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.event.world.ChunkWatchEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.event.world.ChunkEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.world.ChunkDataEvent;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;
import java.util.HashMap;
import java.util.ArrayList;

public class WorldExtensionManager
{
    private static boolean initialised;
    private static ArrayList<WorldExtensionInstantiator> extensionIntialisers;
    private static HashMap<Integer, WorldExtension[]> worldMap;
    private static final WorldExtension[] empty;
    
    public static void registerWorldExtension(final WorldExtensionInstantiator init) {
        if (!WorldExtensionManager.initialised) {
            init();
        }
        init.instantiatorID = WorldExtensionManager.extensionIntialisers.size();
        WorldExtensionManager.extensionIntialisers.add(init);
    }
    
    private static void init() {
        WorldExtensionManager.initialised = true;
        MinecraftForge.EVENT_BUS.register((Object)new WorldExtensionEventHandler());
    }
    
    private static WorldExtension[] getExtensions(final World world) {
        if (world != null && hasExtensions(world)) {
            return WorldExtensionManager.worldMap.get(world.field_73011_w.getDimension());
        }
        return WorldExtensionManager.empty;
    }
    
    public static WorldExtension getWorldExtension(final World world, final int instantiatorID) {
        return getExtensions(world)[instantiatorID];
    }
    
    private static boolean hasExtensions(final World world) {
        return world == null || WorldExtensionManager.worldMap.containsKey(world.field_73011_w.getDimension());
    }
    
    private static void onWorldLoad(final World world) {
        final WorldExtension[] extensions = new WorldExtension[WorldExtensionManager.extensionIntialisers.size()];
        for (int i = 0; i < extensions.length; ++i) {
            extensions[i] = WorldExtensionManager.extensionIntialisers.get(i).createWorldExtension(world);
        }
        WorldExtensionManager.worldMap.put(world.field_73011_w.getDimension(), extensions);
        for (final WorldExtension extension : extensions) {
            extension.load();
        }
    }
    
    private static void createChunkExtension(final World world, final Chunk chunk) {
        final WorldExtension[] extensions = getExtensions(world);
        for (int i = 0; i < WorldExtensionManager.extensionIntialisers.size(); ++i) {
            if (!extensions[i].containsChunk(chunk)) {
                extensions[i].addChunk(WorldExtensionManager.extensionIntialisers.get(i).createChunkExtension(chunk, extensions[i]));
            }
        }
    }
    
    private static void removeChunk(final World world, final Chunk chunk) {
        for (final WorldExtension extension : getExtensions(world)) {
            extension.remChunk(chunk);
        }
    }
    
    private static void preTick(final World world) {
        for (final WorldExtension extension : getExtensions(world)) {
            extension.preTick();
        }
    }
    
    private static void postTick(final World world) {
        for (final WorldExtension extension : getExtensions(world)) {
            extension.postTick();
        }
    }
    
    static {
        WorldExtensionManager.extensionIntialisers = new ArrayList<WorldExtensionInstantiator>();
        WorldExtensionManager.worldMap = new HashMap<Integer, WorldExtension[]>();
        empty = new WorldExtension[0];
    }
    
    public static class WorldExtensionEventHandler
    {
        @SubscribeEvent
        public void onChunkDataLoad(final ChunkDataEvent.Load event) {
            if (!hasExtensions(event.getWorld())) {
                onWorldLoad(event.getWorld());
            }
            createChunkExtension(event.getWorld(), event.getChunk());
            for (final WorldExtension extension : getExtensions(event.getWorld())) {
                extension.loadChunkData(event.getChunk(), event.getData());
            }
        }
        
        @SubscribeEvent
        public void onChunkDataSave(final ChunkDataEvent.Save event) {
            for (final WorldExtension extension : getExtensions(event.getWorld())) {
                extension.saveChunkData(event.getChunk(), event.getData());
            }
            if (!event.getChunk().func_177410_o()) {
                removeChunk(event.getWorld(), event.getChunk());
            }
        }
        
        @SubscribeEvent
        public void onChunkLoad(final ChunkEvent.Load event) {
            if (!hasExtensions(event.getWorld())) {
                onWorldLoad(event.getWorld());
            }
            createChunkExtension(event.getWorld(), event.getChunk());
            for (final WorldExtension extension : getExtensions(event.getWorld())) {
                extension.loadChunk(event.getChunk());
            }
        }
        
        @SubscribeEvent
        public void onChunkUnLoad(final ChunkEvent.Unload event) {
            if (event.getChunk().func_76621_g()) {
                return;
            }
            for (final WorldExtension extension : getExtensions(event.getWorld())) {
                extension.unloadChunk(event.getChunk());
            }
            if (event.getWorld().field_72995_K) {
                removeChunk(event.getWorld(), event.getChunk());
            }
        }
        
        @SubscribeEvent
        public void onWorldSave(final WorldEvent.Save event) {
            if (hasExtensions(event.getWorld())) {
                for (final WorldExtension extension : getExtensions(event.getWorld())) {
                    extension.save();
                }
            }
        }
        
        @SubscribeEvent
        public void onWorldLoad(final WorldEvent.Load event) {
            if (!hasExtensions(event.getWorld())) {
                onWorldLoad(event.getWorld());
            }
        }
        
        @SubscribeEvent
        public void onWorldUnLoad(final WorldEvent.Unload event) {
            if (hasExtensions(event.getWorld())) {
                for (final WorldExtension extension : WorldExtensionManager.worldMap.remove(event.getWorld().field_73011_w.getDimension())) {
                    extension.unload();
                }
            }
        }
        
        @SubscribeEvent
        public void onChunkWatch(final ChunkWatchEvent.Watch event) {
            final Chunk chunk = event.getPlayer().field_70170_p.func_72964_e(event.getChunk().field_77276_a, event.getChunk().field_77275_b);
            for (final WorldExtension extension : getExtensions(event.getPlayer().field_70170_p)) {
                extension.watchChunk(chunk, event.getPlayer());
            }
        }
        
        @SubscribeEvent
        @SideOnly(Side.CLIENT)
        public void onChunkUnWatch(final ChunkWatchEvent.UnWatch event) {
            final Chunk chunk = event.getPlayer().field_70170_p.func_72964_e(event.getChunk().field_77276_a, event.getChunk().field_77275_b);
            for (final WorldExtension extension : getExtensions(event.getPlayer().field_70170_p)) {
                extension.unwatchChunk(chunk, event.getPlayer());
            }
        }
        
        @SubscribeEvent
        @SideOnly(Side.CLIENT)
        public void clientTick(final TickEvent.ClientTickEvent event) {
            final World world = (World)Minecraft.func_71410_x().field_71441_e;
            if (hasExtensions(world)) {
                if (event.phase == TickEvent.Phase.START) {
                    preTick(world);
                }
                else {
                    postTick(world);
                }
            }
        }
        
        @SubscribeEvent
        public void serverTick(final TickEvent.WorldTickEvent event) {
            if (!hasExtensions(event.world)) {
                onWorldLoad(event.world);
            }
            if (event.phase == TickEvent.Phase.START) {
                preTick(event.world);
            }
            else {
                postTick(event.world);
            }
        }
    }
}
