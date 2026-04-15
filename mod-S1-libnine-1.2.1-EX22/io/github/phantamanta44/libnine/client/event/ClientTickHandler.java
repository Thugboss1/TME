// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.client.event;

import java.util.ArrayList;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import java.util.Collection;

public class ClientTickHandler
{
    private static final Collection<Listener> listeners;
    private static long tick;
    
    public static long getTick() {
        return ClientTickHandler.tick;
    }
    
    @SubscribeEvent
    public void onTick(final TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            ++ClientTickHandler.tick;
            for (final Listener listener : ClientTickHandler.listeners) {
                listener.onClientTick(ClientTickHandler.tick);
            }
        }
    }
    
    public void registerListener(final Listener listener) {
        ClientTickHandler.listeners.add(listener);
    }
    
    static {
        listeners = new ArrayList<Listener>();
    }
    
    public interface Listener
    {
        void onClientTick(final long p0);
    }
}
