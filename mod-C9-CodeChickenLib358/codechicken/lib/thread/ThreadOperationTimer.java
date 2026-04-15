// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.thread;

import codechicken.lib.reflect.ObfMapping;
import com.google.common.base.Objects;

public class ThreadOperationTimer extends Thread
{
    private Thread thread;
    private Object operation;
    private long opTime;
    private long limit;
    
    private ThreadOperationTimer(final Thread thread, final int limit) {
        super(thread.getName() + " Operation Timer");
        this.thread = thread;
        this.limit = limit;
    }
    
    public synchronized void setLimit(final int limit) {
        this.limit = limit;
    }
    
    public void reset() {
        this.reset(null);
    }
    
    public synchronized void reset(final Object op) {
        this.operation = op;
        this.opTime = System.currentTimeMillis();
    }
    
    public synchronized void update(final Object op) {
        if (!Objects.equal(this.operation, op)) {
            this.operation = op;
            this.opTime = System.currentTimeMillis();
        }
    }
    
    @Override
    public void run() {
        if (ObfMapping.obfuscated) {
            return;
        }
        while (this.thread.isAlive()) {
            synchronized (this) {
                if (this.operation != null && System.currentTimeMillis() - this.opTime > this.limit) {
                    this.thread.stop(new TimeoutException("Operation took too long", this.operation));
                }
            }
            try {
                Thread.sleep(50L);
            }
            catch (final InterruptedException ex) {}
        }
    }
    
    public static ThreadOperationTimer start(final Thread thread, final int limit) {
        final ThreadOperationTimer t = new ThreadOperationTimer(thread, limit);
        t.start();
        return t;
    }
    
    public static class TimeoutException extends RuntimeException
    {
        public final Object operation;
        
        public TimeoutException(final String msg, final Object op) {
            super(msg);
            this.operation = op;
        }
    }
}
