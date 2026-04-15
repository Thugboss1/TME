// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

import java.util.concurrent.ConcurrentLinkedQueue;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.Queue;
import java.lang.ref.WeakReference;

public abstract class InstancePool<T>
{
    @Nullable
    private volatile WeakReference<Queue<T>> queue;
    
    @Nonnull
    public T take() {
        final T t = this.getQueue().poll();
        return (t == null) ? this.create() : t;
    }
    
    public void recycle(final T t) {
        this.clear(t);
        this.getQueue().offer(t);
    }
    
    protected void clear(final T t) {
    }
    
    @Nonnull
    private Queue<T> getQueue() {
        final WeakReference<Queue<T>> currentQueueRef = this.queue;
        if (currentQueueRef != null) {
            final Queue<T> queue = currentQueueRef.get();
            if (queue != null) {
                return queue;
            }
        }
        final Queue<T> queue = new ConcurrentLinkedQueue<T>();
        this.queue = new WeakReference<Queue<T>>(queue);
        return queue;
    }
    
    @Nonnull
    protected abstract T create();
}
