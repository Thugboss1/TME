// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.ArrayList;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import java.util.Collection;
import com.brandon3055.brandonscore.utils.BCProfiler;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.common.MinecraftForge;
import java.util.Queue;
import com.brandon3055.brandonscore.handlers.IProcess;
import java.util.List;

public class ProcessHandlerClient
{
    private static List<IProcess> processes;
    private static List<IProcess> newProcesses;
    private static List<IProcess> persistentProcesses;
    private static List<IProcess> newPersistentProcesses;
    private static final Queue<Runnable> syncTasks;
    
    public static void init() {
        MinecraftForge.EVENT_BUS.register((Object)new ProcessHandlerClient());
    }
    
    @SubscribeEvent
    public void onClientTick(final TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.START) {
            BCProfiler.TICK.start("process_handler");
            while (!ProcessHandlerClient.syncTasks.isEmpty()) {
                ProcessHandlerClient.syncTasks.poll().run();
            }
            Iterator<IProcess> i = ProcessHandlerClient.processes.iterator();
            while (i.hasNext()) {
                final IProcess process = i.next();
                if (process.isDead()) {
                    i.remove();
                }
                else {
                    process.updateProcess();
                }
            }
            if (!ProcessHandlerClient.newProcesses.isEmpty()) {
                ProcessHandlerClient.processes.addAll(ProcessHandlerClient.newProcesses);
                ProcessHandlerClient.newProcesses.clear();
            }
            i = ProcessHandlerClient.persistentProcesses.iterator();
            while (i.hasNext()) {
                final IProcess process = i.next();
                if (process.isDead()) {
                    i.remove();
                }
                else {
                    process.updateProcess();
                }
            }
            if (!ProcessHandlerClient.newPersistentProcesses.isEmpty()) {
                ProcessHandlerClient.persistentProcesses.addAll(ProcessHandlerClient.newPersistentProcesses);
                ProcessHandlerClient.newPersistentProcesses.clear();
            }
            BCProfiler.TICK.stop();
        }
    }
    
    @SubscribeEvent
    public void onWorldClose(final WorldEvent.Unload event) {
        ProcessHandlerClient.processes.clear();
        ProcessHandlerClient.newProcesses.clear();
    }
    
    public static void addProcess(final IProcess process) {
        ProcessHandlerClient.newProcesses.add(process);
    }
    
    public static void addPersistentProcess(final IProcess process) {
        ProcessHandlerClient.newPersistentProcesses.add(process);
    }
    
    public static void syncTask(final Runnable task) {
        ProcessHandlerClient.syncTasks.add(task);
    }
    
    static {
        ProcessHandlerClient.processes = new ArrayList<IProcess>();
        ProcessHandlerClient.newProcesses = new ArrayList<IProcess>();
        ProcessHandlerClient.persistentProcesses = new ArrayList<IProcess>();
        ProcessHandlerClient.newPersistentProcesses = new ArrayList<IProcess>();
        syncTasks = new ConcurrentLinkedQueue<Runnable>();
    }
}
