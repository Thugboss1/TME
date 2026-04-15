// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.client;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import java.util.HashMap;
import java.util.Map;

public class ClientScheduler
{
    private static long clientTick;
    private static final Object lock;
    private boolean inTick;
    private Map<Runnable, Counter> queuedRunnables;
    private Map<Runnable, Integer> waitingRunnables;
    
    public ClientScheduler() {
        this.inTick = false;
        this.queuedRunnables = new HashMap<Runnable, Counter>();
        this.waitingRunnables = new HashMap<Runnable, Integer>();
    }
    
    @SubscribeEvent
    public void tick(final TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            return;
        }
        ++ClientScheduler.clientTick;
        ClientProxy.renderHelper.tick();
        this.inTick = true;
        synchronized (ClientScheduler.lock) {
            this.inTick = true;
            final Iterator<Runnable> iterator = this.queuedRunnables.keySet().iterator();
            while (iterator.hasNext()) {
                final Runnable r = iterator.next();
                final Counter delay = this.queuedRunnables.get(r);
                delay.decrement();
                if (delay.value <= 0) {
                    r.run();
                    iterator.remove();
                }
            }
            this.inTick = false;
            for (final Map.Entry<Runnable, Integer> waiting : this.waitingRunnables.entrySet()) {
                this.queuedRunnables.put(waiting.getKey(), new Counter(waiting.getValue()));
            }
        }
        this.waitingRunnables.clear();
    }
    
    public static long getClientTick() {
        return ClientScheduler.clientTick;
    }
    
    public void addRunnable(final Runnable r, final int tickDelay) {
        synchronized (ClientScheduler.lock) {
            if (this.inTick) {
                this.waitingRunnables.put(r, tickDelay);
            }
            else {
                this.queuedRunnables.put(r, new Counter(tickDelay));
            }
        }
    }
    
    static {
        ClientScheduler.clientTick = 0L;
        lock = new Object();
    }
    
    public static class Counter
    {
        public int value;
        
        public Counter(final int value) {
            this.value = value;
        }
        
        public void decrement() {
            --this.value;
        }
        
        public void increment() {
            ++this.value;
        }
    }
}
