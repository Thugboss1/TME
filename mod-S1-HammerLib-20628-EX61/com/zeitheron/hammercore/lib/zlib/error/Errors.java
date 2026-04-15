// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.error;

public class Errors
{
    public static void propagate(final Throwable err) {
        throw new WrappedError(err);
    }
}
