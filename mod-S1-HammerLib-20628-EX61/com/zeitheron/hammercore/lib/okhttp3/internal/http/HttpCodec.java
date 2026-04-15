// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.okhttp3.internal.http;

import com.zeitheron.hammercore.lib.okhttp3.ResponseBody;
import com.zeitheron.hammercore.lib.okhttp3.Response;
import java.io.IOException;
import com.zeitheron.hammercore.lib.okio.Sink;
import com.zeitheron.hammercore.lib.okhttp3.Request;

public interface HttpCodec
{
    public static final int DISCARD_STREAM_TIMEOUT_MILLIS = 100;
    
    Sink createRequestBody(final Request p0, final long p1);
    
    void writeRequestHeaders(final Request p0) throws IOException;
    
    void flushRequest() throws IOException;
    
    void finishRequest() throws IOException;
    
    Response.Builder readResponseHeaders(final boolean p0) throws IOException;
    
    ResponseBody openResponseBody(final Response p0) throws IOException;
    
    void cancel();
}
