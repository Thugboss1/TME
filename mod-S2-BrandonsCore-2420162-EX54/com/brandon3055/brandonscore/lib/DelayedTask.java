// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib;

import com.brandon3055.brandonscore.handlers.IProcess;
import com.brandon3055.brandonscore.BrandonsCore;

public class DelayedTask
{
    public static void run(final int delay, final Runnable task) {
        BrandonsCore.proxy.runSidedProcess(new Task(delay, task));
    }
    
    public static class Task implements IProcess
    {
        private int delay;
        private Runnable task;
        private boolean hasExecuted;
        
        public Task(final int delay, final Runnable task) {
            this.hasExecuted = false;
            this.delay = delay;
            this.task = task;
        }
        
        @Override
        public final void updateProcess() {
            if (this.delay <= 0 && !this.hasExecuted) {
                this.task.run();
                this.hasExecuted = true;
            }
            --this.delay;
        }
        
        @Override
        public boolean isDead() {
            return this.hasExecuted;
        }
    }
}
