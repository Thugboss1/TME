// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.world;

import net.ilexiconn.llibrary.LLibrary;

public enum TickRateHandler
{
    INSTANCE;
    
    public static final float DEFAULT_TPS = 20.0f;
    private float tps;
    
    private TickRateHandler() {
        this.tps = 20.0f;
    }
    
    public float getTPS() {
        return this.tps;
    }
    
    public void setTPS(final float tps) {
        if (this.tps != tps) {
            LLibrary.PROXY.setTPS(tps);
        }
        this.tps = tps;
    }
    
    public void resetTPS() {
        this.setTPS(20.0f);
    }
    
    public long getTickRate() {
        return (long)(this.tps / 20.0f * 50.0f);
    }
}
