// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.io.socket.thread;

import java.util.logging.Level;
import java.util.concurrent.Executors;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.logging.Logger;

public class EventThread extends Thread
{
    private static final Logger logger;
    private static final ThreadFactory THREAD_FACTORY;
    private static EventThread thread;
    private static ExecutorService service;
    private static int counter;
    
    private EventThread(final Runnable runnable) {
        super(runnable);
    }
    
    public static boolean isCurrent() {
        return currentThread() == EventThread.thread;
    }
    
    public static void exec(final Runnable task) {
        if (isCurrent()) {
            task.run();
        }
        else {
            nextTick(task);
        }
    }
    
    public static void nextTick(final Runnable task) {
        final ExecutorService executor;
        synchronized (EventThread.class) {
            ++EventThread.counter;
            if (EventThread.service == null) {
                EventThread.service = Executors.newSingleThreadExecutor(EventThread.THREAD_FACTORY);
            }
            executor = EventThread.service;
        }
        executor.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    task.run();
                }
                catch (final Throwable t) {
                    EventThread.logger.log(Level.SEVERE, "Task threw exception", t);
                    throw t;
                }
                finally {
                    synchronized (EventThread.class) {
                        EventThread.counter--;
                        if (EventThread.counter == 0) {
                            EventThread.service.shutdown();
                            EventThread.service = null;
                            EventThread.thread = null;
                        }
                    }
                }
            }
        });
    }
    
    static {
        logger = Logger.getLogger(EventThread.class.getName());
        THREAD_FACTORY = new ThreadFactory() {
            @Override
            public Thread newThread(final Runnable runnable) {
                EventThread.thread = new EventThread(runnable, (EventThread$1)null);
                EventThread.thread.setName("EventThread");
                EventThread.thread.setDaemon(Thread.currentThread().isDaemon());
                return EventThread.thread;
            }
        };
        EventThread.counter = 0;
    }
}
