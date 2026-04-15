// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.commands.client;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.common.MinecraftForge;
import java.util.List;

public class ClientExecutor
{
    protected static List<Runnable> commandQueue;
    
    public static void init() {
        MinecraftForge.EVENT_BUS.register((Object)ClientExecutor.class);
    }
    
    @SubscribeEvent
    public static void onClientTick(final TickEvent.ClientTickEvent e) {
        final List<Runnable> queue = new ArrayList<Runnable>();
        queue.addAll(ClientExecutor.commandQueue);
        for (final Runnable r : queue) {
            r.run();
            ClientExecutor.commandQueue.remove(r);
        }
    }
    
    public static void execute(final Runnable command) {
        ClientExecutor.commandQueue.add(command);
    }
    
    static {
        ClientExecutor.commandQueue = new ArrayList<Runnable>();
    }
}
