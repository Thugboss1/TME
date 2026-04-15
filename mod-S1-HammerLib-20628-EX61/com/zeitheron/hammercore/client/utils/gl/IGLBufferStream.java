// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils.gl;

@FunctionalInterface
public interface IGLBufferStream<T>
{
    void put(final T p0);
    
    default void putAll(final T... values) {
        for (final T v : values) {
            this.put(v);
        }
    }
}
