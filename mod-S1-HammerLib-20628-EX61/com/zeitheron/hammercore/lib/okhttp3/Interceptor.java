// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.okhttp3;

import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import java.io.IOException;

public interface Interceptor
{
    Response intercept(final Chain p0) throws IOException;
    
    public interface Chain
    {
        Request request();
        
        Response proceed(final Request p0) throws IOException;
        
        @Nullable
        Connection connection();
        
        Call call();
        
        int connectTimeoutMillis();
        
        Chain withConnectTimeout(final int p0, final TimeUnit p1);
        
        int readTimeoutMillis();
        
        Chain withReadTimeout(final int p0, final TimeUnit p1);
        
        int writeTimeoutMillis();
        
        Chain withWriteTimeout(final int p0, final TimeUnit p1);
    }
}
