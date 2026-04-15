// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.base;

import java.util.Optional;

public class Cast
{
    public static <T> Optional<T> optionally(final Object obj, final Class<T> to) {
        return Optional.ofNullable((T)cast(obj, (Class<T>)to));
    }
    
    public static <T> T cast(final Object v) {
        try {
            return (T)v;
        }
        catch (final Throwable err) {
            return null;
        }
    }
    
    public static <T> T cast(final Object obj, final Class<T> to) {
        if (obj != null && to.isAssignableFrom(obj.getClass())) {
            return to.cast(obj);
        }
        return null;
    }
}
