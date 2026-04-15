// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.okhttp3.internal.http;

import java.io.IOException;
import com.zeitheron.hammercore.lib.okhttp3.Response;
import com.zeitheron.hammercore.lib.okhttp3.internal.Util;
import java.util.concurrent.TimeUnit;
import com.zeitheron.hammercore.lib.okhttp3.Connection;
import com.zeitheron.hammercore.lib.okhttp3.EventListener;
import com.zeitheron.hammercore.lib.okhttp3.Call;
import com.zeitheron.hammercore.lib.okhttp3.Request;
import com.zeitheron.hammercore.lib.okhttp3.internal.connection.RealConnection;
import com.zeitheron.hammercore.lib.okhttp3.internal.connection.StreamAllocation;
import java.util.List;
import com.zeitheron.hammercore.lib.okhttp3.Interceptor;

public final class RealInterceptorChain implements Interceptor.Chain
{
    private final List<Interceptor> interceptors;
    private final StreamAllocation streamAllocation;
    private final HttpCodec httpCodec;
    private final RealConnection connection;
    private final int index;
    private final Request request;
    private final Call call;
    private final EventListener eventListener;
    private final int connectTimeout;
    private final int readTimeout;
    private final int writeTimeout;
    private int calls;
    
    public RealInterceptorChain(final List<Interceptor> interceptors, final StreamAllocation streamAllocation, final HttpCodec httpCodec, final RealConnection connection, final int index, final Request request, final Call call, final EventListener eventListener, final int connectTimeout, final int readTimeout, final int writeTimeout) {
        this.interceptors = interceptors;
        this.connection = connection;
        this.streamAllocation = streamAllocation;
        this.httpCodec = httpCodec;
        this.index = index;
        this.request = request;
        this.call = call;
        this.eventListener = eventListener;
        this.connectTimeout = connectTimeout;
        this.readTimeout = readTimeout;
        this.writeTimeout = writeTimeout;
    }
    
    @Override
    public Connection connection() {
        return this.connection;
    }
    
    @Override
    public int connectTimeoutMillis() {
        return this.connectTimeout;
    }
    
    @Override
    public Interceptor.Chain withConnectTimeout(final int timeout, final TimeUnit unit) {
        final int millis = Util.checkDuration("timeout", timeout, unit);
        return new RealInterceptorChain(this.interceptors, this.streamAllocation, this.httpCodec, this.connection, this.index, this.request, this.call, this.eventListener, millis, this.readTimeout, this.writeTimeout);
    }
    
    @Override
    public int readTimeoutMillis() {
        return this.readTimeout;
    }
    
    @Override
    public Interceptor.Chain withReadTimeout(final int timeout, final TimeUnit unit) {
        final int millis = Util.checkDuration("timeout", timeout, unit);
        return new RealInterceptorChain(this.interceptors, this.streamAllocation, this.httpCodec, this.connection, this.index, this.request, this.call, this.eventListener, this.connectTimeout, millis, this.writeTimeout);
    }
    
    @Override
    public int writeTimeoutMillis() {
        return this.writeTimeout;
    }
    
    @Override
    public Interceptor.Chain withWriteTimeout(final int timeout, final TimeUnit unit) {
        final int millis = Util.checkDuration("timeout", timeout, unit);
        return new RealInterceptorChain(this.interceptors, this.streamAllocation, this.httpCodec, this.connection, this.index, this.request, this.call, this.eventListener, this.connectTimeout, this.readTimeout, millis);
    }
    
    public StreamAllocation streamAllocation() {
        return this.streamAllocation;
    }
    
    public HttpCodec httpStream() {
        return this.httpCodec;
    }
    
    @Override
    public Call call() {
        return this.call;
    }
    
    public EventListener eventListener() {
        return this.eventListener;
    }
    
    @Override
    public Request request() {
        return this.request;
    }
    
    @Override
    public Response proceed(final Request request) throws IOException {
        return this.proceed(request, this.streamAllocation, this.httpCodec, this.connection);
    }
    
    public Response proceed(final Request request, final StreamAllocation streamAllocation, final HttpCodec httpCodec, final RealConnection connection) throws IOException {
        if (this.index >= this.interceptors.size()) {
            throw new AssertionError();
        }
        ++this.calls;
        if (this.httpCodec != null && !this.connection.supportsUrl(request.url())) {
            throw new IllegalStateException("network interceptor " + this.interceptors.get(this.index - 1) + " must retain the same host and port");
        }
        if (this.httpCodec != null && this.calls > 1) {
            throw new IllegalStateException("network interceptor " + this.interceptors.get(this.index - 1) + " must call proceed() exactly once");
        }
        final RealInterceptorChain next = new RealInterceptorChain(this.interceptors, streamAllocation, httpCodec, connection, this.index + 1, request, this.call, this.eventListener, this.connectTimeout, this.readTimeout, this.writeTimeout);
        final Interceptor interceptor = this.interceptors.get(this.index);
        final Response response = interceptor.intercept(next);
        if (httpCodec != null && this.index + 1 < this.interceptors.size() && next.calls != 1) {
            throw new IllegalStateException("network interceptor " + interceptor + " must call proceed() exactly once");
        }
        if (response == null) {
            throw new NullPointerException("interceptor " + interceptor + " returned null");
        }
        if (response.body() == null) {
            throw new IllegalStateException("interceptor " + interceptor + " returned a response with no body");
        }
        return response;
    }
}
