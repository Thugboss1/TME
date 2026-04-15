// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.bookAPI.fancy;

public class ManualScale
{
    private static long start;
    private static float prev;
    private static float target;
    
    public static float get() {
        final long maxTransition = 100L;
        float curr = ManualScale.target;
        if (System.currentTimeMillis() - ManualScale.start < maxTransition) {
            curr = ManualScale.prev + (ManualScale.target - ManualScale.prev) * ((System.currentTimeMillis() - ManualScale.start) % maxTransition) / maxTransition;
        }
        return curr;
    }
    
    public static void set(final float scale) {
        ManualScale.prev = get();
        ManualScale.target = scale;
        ManualScale.start = System.currentTimeMillis();
    }
    
    static {
        ManualScale.start = System.currentTimeMillis();
        ManualScale.prev = 1.0f;
        ManualScale.target = 1.0f;
    }
}
