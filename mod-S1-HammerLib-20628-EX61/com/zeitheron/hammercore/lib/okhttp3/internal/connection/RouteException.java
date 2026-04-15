// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.okhttp3.internal.connection;

import com.zeitheron.hammercore.lib.okhttp3.internal.Util;
import java.io.IOException;

public final class RouteException extends RuntimeException
{
    private IOException firstException;
    private IOException lastException;
    
    public RouteException(final IOException cause) {
        super(cause);
        this.firstException = cause;
        this.lastException = cause;
    }
    
    public IOException getFirstConnectException() {
        return this.firstException;
    }
    
    public IOException getLastConnectException() {
        return this.lastException;
    }
    
    public void addConnectException(final IOException e) {
        Util.addSuppressedIfPossible(this.firstException, e);
        this.lastException = e;
    }
}
