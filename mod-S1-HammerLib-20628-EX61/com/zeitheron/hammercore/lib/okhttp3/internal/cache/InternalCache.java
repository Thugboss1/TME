// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.okhttp3.internal.cache;

import java.io.IOException;
import com.zeitheron.hammercore.lib.okhttp3.Response;
import com.zeitheron.hammercore.lib.okhttp3.Request;

public interface InternalCache
{
    Response get(final Request p0) throws IOException;
    
    CacheRequest put(final Response p0) throws IOException;
    
    void remove(final Request p0) throws IOException;
    
    void update(final Response p0, final Response p1);
    
    void trackConditionalCacheHit();
    
    void trackResponse(final CacheStrategy p0);
}
