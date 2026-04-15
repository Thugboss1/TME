// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api;

import com.zeitheron.hammercore.HammerCore;

public interface IProcess
{
    void update();
    
    boolean isAlive();
    
    default void onKill() {
    }
    
    default void start() {
        if (this.isAlive()) {
            HammerCore.particleProxy.startProcess(this);
        }
    }
}
