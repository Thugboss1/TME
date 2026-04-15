// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

public class NPEUtils
{
    public static <T> void checkNotNull(final T t, final String field) {
        if (t == null) {
            throw new NullPointerException(field);
        }
    }
    
    public static void noInstancesError() {
        final StackTraceElement[] elems = Thread.currentThread().getStackTrace();
        throw new RuntimeException("No " + elems[2].getClassName() + " instances for you, cheater!");
    }
}
