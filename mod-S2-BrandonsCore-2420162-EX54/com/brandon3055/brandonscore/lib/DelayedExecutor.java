// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib;

import com.brandon3055.brandonscore.handlers.ProcessHandler;
import com.brandon3055.brandonscore.handlers.IProcess;

public abstract class DelayedExecutor implements IProcess
{
    private int delay;
    private Object[] args;
    private boolean hasExecuted;
    
    public DelayedExecutor(final int delay, final Object... args) {
        this.hasExecuted = false;
        this.delay = delay;
        this.args = args;
    }
    
    public abstract void execute(final Object[] p0);
    
    @Override
    public final void updateProcess() {
        if (this.delay <= 0 && !this.hasExecuted) {
            this.execute(this.args);
            this.hasExecuted = true;
        }
        --this.delay;
    }
    
    @Override
    public boolean isDead() {
        return this.hasExecuted;
    }
    
    public void run() {
        ProcessHandler.addProcess(this);
    }
}
