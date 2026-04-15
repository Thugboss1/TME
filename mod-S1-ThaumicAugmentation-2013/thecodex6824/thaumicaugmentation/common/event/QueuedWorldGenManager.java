// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.event;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import thecodex6824.thaumicaugmentation.common.world.WorldDataCache;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import java.util.ArrayDeque;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "thaumicaugmentation")
public final class QueuedWorldGenManager
{
    private static final ArrayDeque<Runnable> QUEUE;
    
    private QueuedWorldGenManager() {
    }
    
    public static void enqueueGeneration(final Runnable generator) {
        QueuedWorldGenManager.QUEUE.add(generator);
    }
    
    @SubscribeEvent
    public static void onServerTick(final TickEvent.ServerTickEvent event) {
        if (event.side == Side.SERVER && event.phase == TickEvent.Phase.START && WorldDataCache.isInitialized() && !QueuedWorldGenManager.QUEUE.isEmpty()) {
            QueuedWorldGenManager.QUEUE.pop().run();
        }
    }
    
    static {
        QUEUE = new ArrayDeque<Runnable>();
    }
}
