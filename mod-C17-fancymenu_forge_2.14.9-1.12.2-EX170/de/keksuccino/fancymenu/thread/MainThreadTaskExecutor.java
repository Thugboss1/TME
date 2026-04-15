// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.thread;

import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;

public class MainThreadTaskExecutor
{
    private static final List<Runnable> QUEUED_TASKS_PRE_CLIENT_TICK;
    private static final List<Runnable> QUEUED_TASKS_POST_CLIENT_TICK;
    
    public static void executeInMainThread(final Runnable task, final ExecuteTiming when) {
        if (when == ExecuteTiming.PRE_CLIENT_TICK) {
            MainThreadTaskExecutor.QUEUED_TASKS_PRE_CLIENT_TICK.add(task);
        }
        else {
            MainThreadTaskExecutor.QUEUED_TASKS_POST_CLIENT_TICK.add(task);
        }
    }
    
    public static List<Runnable> getAndClearQueue(final ExecuteTiming executeTiming) {
        final List<Runnable> l = new ArrayList<Runnable>((executeTiming == ExecuteTiming.PRE_CLIENT_TICK) ? MainThreadTaskExecutor.QUEUED_TASKS_PRE_CLIENT_TICK : MainThreadTaskExecutor.QUEUED_TASKS_POST_CLIENT_TICK);
        if (executeTiming == ExecuteTiming.PRE_CLIENT_TICK) {
            MainThreadTaskExecutor.QUEUED_TASKS_PRE_CLIENT_TICK.clear();
        }
        else {
            MainThreadTaskExecutor.QUEUED_TASKS_POST_CLIENT_TICK.clear();
        }
        return l;
    }
    
    static {
        QUEUED_TASKS_PRE_CLIENT_TICK = Collections.synchronizedList(new ArrayList<Runnable>());
        QUEUED_TASKS_POST_CLIENT_TICK = Collections.synchronizedList(new ArrayList<Runnable>());
    }
    
    public enum ExecuteTiming
    {
        PRE_CLIENT_TICK, 
        POST_CLIENT_TICK;
    }
}
