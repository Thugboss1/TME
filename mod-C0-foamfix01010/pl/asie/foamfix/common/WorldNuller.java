// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.common;

import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.common.DimensionManager;
import net.minecraft.world.WorldServer;
import pl.asie.foamfix.shared.FoamFixShared;
import net.minecraft.world.World;
import java.lang.ref.WeakReference;
import java.util.Collections;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.common.MinecraftForge;
import pl.asie.foamfix.FoamFix;
import com.google.common.collect.Lists;
import java.util.List;

public class WorldNuller
{
    private final List<UnloadEntry> unload_queue_client;
    
    private WorldNuller() {
        this.unload_queue_client = Lists.newArrayList();
    }
    
    public static void init() {
    }
    
    public static void initClient() {
        FoamFix.logger.info("Registered client-side world unload notifier!");
        MinecraftForge.EVENT_BUS.register((Object)new ClientNuller());
    }
    
    @SubscribeEvent
    public void queueWorldNull(final WorldEvent.Unload event) {
        if (event.getWorld().field_72995_K) {
            this.unload_queue_client.add(new UnloadEntry(event.getWorld()));
        }
    }
    
    void tick(final TickEvent event, final boolean server) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        final List<UnloadEntry> unload_queue = server ? Collections.emptyList() : this.unload_queue_client;
        if (unload_queue.isEmpty()) {
            return;
        }
        final long now = System.currentTimeMillis();
        unload_queue.removeIf(e -> e.tick(now));
    }
    
    static class UnloadEntry
    {
        WeakReference<World> worldRef;
        long timeOfUnload;
        String name;
        static boolean spam;
        
        UnloadEntry(final World world) {
            this.worldRef = new WeakReference<World>(world);
            this.timeOfUnload = System.currentTimeMillis();
            this.name = "<" + world.toString() + " " + world.field_73011_w.getDimension() + " " + world.func_72863_F().func_73148_d() + ">";
        }
        
        static void log(final String msg) {
            FoamFix.logger.info(msg);
        }
        
        boolean tick(final long now) {
            final long passedTime = now - this.timeOfUnload;
            final int delay = FoamFixShared.config.gbWorldUnloadTime * 1000;
            if (passedTime < delay) {
                return false;
            }
            World world = this.worldRef.get();
            if (world != null && FoamFixShared.config.gbForgeGCNonUnloaded) {
                world = null;
                log("Unloaded world " + this.name + " was not garbage collected, forcing GC as requested...");
                System.gc();
                world = this.worldRef.get();
            }
            final int secs = delay / 1000;
            if (world == null) {
                log("Unloaded world " + this.name + " was garbage collected.");
                return true;
            }
            if (world instanceof WorldServer) {
                if (DimensionManager.getWorld(world.field_73011_w.getDimension()) == world) {
                    return true;
                }
                final MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
                if (server != null && server.field_71305_c != null) {
                    for (final WorldServer w : server.field_71305_c) {
                        if (world == w) {
                            return true;
                        }
                    }
                }
            }
            log("Unloaded world " + this.name + " is still hanging around after " + secs + " seconds.");
            if (UnloadEntry.spam) {
                log("This may be due to a world leak, or there is little memory pressure.");
                log("Use the relevant FoamFix options to adjust the wait time.");
                UnloadEntry.spam = false;
            }
            return true;
        }
        
        static {
            UnloadEntry.spam = true;
        }
    }
    
    public static class ServerNuller extends WorldNuller
    {
        public ServerNuller() {
            super(null);
        }
        
        @SubscribeEvent
        public void serverTick(final TickEvent.ServerTickEvent event) {
            this.tick((TickEvent)event, true);
        }
    }
    
    public static class ClientNuller extends WorldNuller
    {
        public ClientNuller() {
            super(null);
        }
        
        @SubscribeEvent
        public void clientTick(final TickEvent.ClientTickEvent event) {
            this.tick((TickEvent)event, false);
        }
    }
}
