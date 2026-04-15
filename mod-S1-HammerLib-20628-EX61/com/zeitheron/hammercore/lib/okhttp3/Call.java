// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.okhttp3;

import com.zeitheron.hammercore.lib.okio.Timeout;
import java.io.IOException;

public interface Call extends Cloneable
{
    Request request();
    
    Response execute() throws IOException;
    
    void enqueue(final Callback p0);
    
    void cancel();
    
    boolean isExecuted();
    
    boolean isCanceled();
    
    Timeout timeout();
    
    Call clone();
    
    public interface Factory
    {
        Call newCall(final Request p0);
    }
}
