// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.utils;

import com.zeitheron.hammercore.net.MainThreaded;

public class Threading
{
    public static boolean isMainThreaded(final Class<?> type) {
        MainThreaded mt = type.getAnnotation(MainThreaded.class);
        if (mt == null) {
            mt = type.getDeclaredAnnotation(MainThreaded.class);
        }
        return mt != null && mt.value();
    }
    
    public static boolean isRunning(final Thread thr) {
        return thr != null && thr.isAlive();
    }
    
    public static Thread createAndStart(final Runnable run) {
        final Thread thr = new Thread(run);
        thr.start();
        return thr;
    }
    
    public static Thread createAndStart(final String name, final Runnable run) {
        final Thread thr = new Thread(run);
        thr.setName(name);
        thr.start();
        return thr;
    }
    
    public static void sleep(final long ms) {
        try {
            Thread.sleep(ms);
        }
        catch (final InterruptedException e) {
            e.printStackTrace();
        }
    }
}
