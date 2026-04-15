// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.error;

public class WrappedError extends Error
{
    private static final long serialVersionUID = -2137728937949425263L;
    
    public WrappedError(final Throwable err) {
        super(err);
    }
}
