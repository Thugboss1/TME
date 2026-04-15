// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.handlers;

import java.util.ArrayList;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import java.util.Collection;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.common.MinecraftForge;
import java.util.List;

public class ProcessHandler
{
    private static List<IProcess> processes;
    private static List<IProcess> newProcesses;
    
    public static void init() {
        MinecraftForge.EVENT_BUS.register((Object)new ProcessHandler());
    }
    
    @SubscribeEvent
    public void onServerTick(final TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.START) {
            final Iterator<IProcess> i = ProcessHandler.processes.iterator();
            while (i.hasNext()) {
                final IProcess process = i.next();
                if (process.isDead()) {
                    i.remove();
                }
                else {
                    process.updateProcess();
                }
            }
            if (!ProcessHandler.newProcesses.isEmpty()) {
                ProcessHandler.processes.addAll(ProcessHandler.newProcesses);
                ProcessHandler.newProcesses.clear();
            }
        }
    }
    
    public static void clearHandler() {
        ProcessHandler.processes.clear();
        ProcessHandler.newProcesses.clear();
    }
    
    public static void addProcess(final IProcess process) {
        ProcessHandler.newProcesses.add(process);
    }
    
    static {
        ProcessHandler.processes = new ArrayList<IProcess>();
        ProcessHandler.newProcesses = new ArrayList<IProcess>();
    }
}
