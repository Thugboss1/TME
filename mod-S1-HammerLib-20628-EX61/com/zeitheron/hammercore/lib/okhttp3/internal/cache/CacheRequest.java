// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.okhttp3.internal.cache;

import java.io.IOException;
import com.zeitheron.hammercore.lib.okio.Sink;

public interface CacheRequest
{
    Sink body() throws IOException;
    
    void abort();
}
