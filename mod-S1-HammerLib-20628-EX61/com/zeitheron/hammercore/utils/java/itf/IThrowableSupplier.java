// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.java.itf;

@FunctionalInterface
public interface IThrowableSupplier<R, E extends Throwable>
{
    R get() throws E, Throwable;
}
