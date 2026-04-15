// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.base;

public interface IThrowableSupplier<V, E extends Throwable>
{
    V get() throws E, Throwable;
}
