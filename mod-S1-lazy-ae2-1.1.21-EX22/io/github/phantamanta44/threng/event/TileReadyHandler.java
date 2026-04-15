// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.event;

import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import appeng.util.Platform;
import java.util.ArrayDeque;
import io.github.phantamanta44.threng.tile.base.IReadyable;
import java.util.Deque;

public class TileReadyHandler
{
    private final Deque<IReadyable> readyQueue;
    
    public TileReadyHandler() {
        this.readyQueue = new ArrayDeque<IReadyable>();
    }
    
    public void enqueue(final IReadyable tile) {
        if (Platform.isServer()) {
            this.readyQueue.offer(tile);
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onServerTick(final TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            while (!this.readyQueue.isEmpty()) {
                this.readyQueue.pop().onReady();
            }
        }
    }
}
