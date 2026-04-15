// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.okhttp3;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ExecutorService;
import com.zeitheron.hammercore.lib.okhttp3.internal.NamedRunnable;
import java.util.List;
import com.zeitheron.hammercore.lib.okhttp3.internal.connection.RealConnection;
import com.zeitheron.hammercore.lib.okhttp3.internal.http.HttpCodec;
import com.zeitheron.hammercore.lib.okhttp3.internal.http.RealInterceptorChain;
import com.zeitheron.hammercore.lib.okhttp3.internal.http.CallServerInterceptor;
import com.zeitheron.hammercore.lib.okhttp3.internal.connection.ConnectInterceptor;
import com.zeitheron.hammercore.lib.okhttp3.internal.cache.CacheInterceptor;
import com.zeitheron.hammercore.lib.okhttp3.internal.http.BridgeInterceptor;
import java.util.Collection;
import java.util.ArrayList;
import com.zeitheron.hammercore.lib.okhttp3.internal.connection.StreamAllocation;
import com.zeitheron.hammercore.lib.okio.Timeout;
import com.zeitheron.hammercore.lib.okhttp3.internal.platform.Platform;
import java.io.InterruptedIOException;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import com.zeitheron.hammercore.lib.okio.AsyncTimeout;
import com.zeitheron.hammercore.lib.okhttp3.internal.http.RetryAndFollowUpInterceptor;

final class RealCall implements Call
{
    final OkHttpClient client;
    final RetryAndFollowUpInterceptor retryAndFollowUpInterceptor;
    final AsyncTimeout timeout;
    @Nullable
    private EventListener eventListener;
    final Request originalRequest;
    final boolean forWebSocket;
    private boolean executed;
    
    private RealCall(final OkHttpClient client, final Request originalRequest, final boolean forWebSocket) {
        this.client = client;
        this.originalRequest = originalRequest;
        this.forWebSocket = forWebSocket;
        this.retryAndFollowUpInterceptor = new RetryAndFollowUpInterceptor(client, forWebSocket);
        (this.timeout = new AsyncTimeout() {
            @Override
            protected void timedOut() {
                RealCall.this.cancel();
            }
        }).timeout(client.callTimeoutMillis(), TimeUnit.MILLISECONDS);
    }
    
    static RealCall newRealCall(final OkHttpClient client, final Request originalRequest, final boolean forWebSocket) {
        final RealCall call = new RealCall(client, originalRequest, forWebSocket);
        call.eventListener = client.eventListenerFactory().create(call);
        return call;
    }
    
    @Override
    public Request request() {
        return this.originalRequest;
    }
    
    @Override
    public Response execute() throws IOException {
        synchronized (this) {
            if (this.executed) {
                throw new IllegalStateException("Already Executed");
            }
            this.executed = true;
        }
        this.captureCallStackTrace();
        this.timeout.enter();
        this.eventListener.callStart(this);
        try {
            this.client.dispatcher().executed(this);
            final Response result = this.getResponseWithInterceptorChain();
            if (result == null) {
                throw new IOException("Canceled");
            }
            return result;
        }
        catch (IOException e) {
            e = this.timeoutExit(e);
            this.eventListener.callFailed(this, e);
            throw e;
        }
        finally {
            this.client.dispatcher().finished(this);
        }
    }
    
    @Nullable
    IOException timeoutExit(@Nullable final IOException cause) {
        if (!this.timeout.exit()) {
            return cause;
        }
        final InterruptedIOException e = new InterruptedIOException("timeout");
        if (cause != null) {
            e.initCause(cause);
        }
        return e;
    }
    
    private void captureCallStackTrace() {
        final Object callStackTrace = Platform.get().getStackTraceForCloseable("response.body().close()");
        this.retryAndFollowUpInterceptor.setCallStackTrace(callStackTrace);
    }
    
    @Override
    public void enqueue(final Callback responseCallback) {
        synchronized (this) {
            if (this.executed) {
                throw new IllegalStateException("Already Executed");
            }
            this.executed = true;
        }
        this.captureCallStackTrace();
        this.eventListener.callStart(this);
        this.client.dispatcher().enqueue(new AsyncCall(responseCallback));
    }
    
    @Override
    public void cancel() {
        this.retryAndFollowUpInterceptor.cancel();
    }
    
    @Override
    public Timeout timeout() {
        return this.timeout;
    }
    
    @Override
    public synchronized boolean isExecuted() {
        return this.executed;
    }
    
    @Override
    public boolean isCanceled() {
        return this.retryAndFollowUpInterceptor.isCanceled();
    }
    
    @Override
    public RealCall clone() {
        return newRealCall(this.client, this.originalRequest, this.forWebSocket);
    }
    
    StreamAllocation streamAllocation() {
        return this.retryAndFollowUpInterceptor.streamAllocation();
    }
    
    String toLoggableString() {
        return (this.isCanceled() ? "canceled " : "") + (this.forWebSocket ? "web socket" : "call") + " to " + this.redactedUrl();
    }
    
    String redactedUrl() {
        return this.originalRequest.url().redact();
    }
    
    Response getResponseWithInterceptorChain() throws IOException {
        final List<Interceptor> interceptors = new ArrayList<Interceptor>();
        interceptors.addAll(this.client.interceptors());
        interceptors.add(this.retryAndFollowUpInterceptor);
        interceptors.add(new BridgeInterceptor(this.client.cookieJar()));
        interceptors.add(new CacheInterceptor(this.client.internalCache()));
        interceptors.add(new ConnectInterceptor(this.client));
        if (!this.forWebSocket) {
            interceptors.addAll(this.client.networkInterceptors());
        }
        interceptors.add(new CallServerInterceptor(this.forWebSocket));
        final Interceptor.Chain chain = new RealInterceptorChain(interceptors, null, null, null, 0, this.originalRequest, this, this.eventListener, this.client.connectTimeoutMillis(), this.client.readTimeoutMillis(), this.client.writeTimeoutMillis());
        return chain.proceed(this.originalRequest);
    }
    
    final class AsyncCall extends NamedRunnable
    {
        private final Callback responseCallback;
        
        AsyncCall(final Callback responseCallback) {
            super("OkHttp %s", new Object[] { RealCall.this.redactedUrl() });
            this.responseCallback = responseCallback;
        }
        
        String host() {
            return RealCall.this.originalRequest.url().host();
        }
        
        Request request() {
            return RealCall.this.originalRequest;
        }
        
        RealCall get() {
            return RealCall.this;
        }
        
        void executeOn(final ExecutorService executorService) {
            assert !Thread.holdsLock(RealCall.this.client.dispatcher());
            boolean success = false;
            try {
                executorService.execute(this);
                success = true;
            }
            catch (final RejectedExecutionException e) {
                final InterruptedIOException ioException = new InterruptedIOException("executor rejected");
                ioException.initCause(e);
                RealCall.this.eventListener.callFailed(RealCall.this, ioException);
                this.responseCallback.onFailure(RealCall.this, ioException);
            }
            finally {
                if (!success) {
                    RealCall.this.client.dispatcher().finished(this);
                }
            }
        }
        
        @Override
        protected void execute() {
            boolean signalledCallback = false;
            RealCall.this.timeout.enter();
            try {
                final Response response = RealCall.this.getResponseWithInterceptorChain();
                if (RealCall.this.retryAndFollowUpInterceptor.isCanceled()) {
                    signalledCallback = true;
                    this.responseCallback.onFailure(RealCall.this, new IOException("Canceled"));
                }
                else {
                    signalledCallback = true;
                    this.responseCallback.onResponse(RealCall.this, response);
                }
            }
            catch (IOException e) {
                e = RealCall.this.timeoutExit(e);
                if (signalledCallback) {
                    Platform.get().log(4, "Callback failure for " + RealCall.this.toLoggableString(), e);
                }
                else {
                    RealCall.this.eventListener.callFailed(RealCall.this, e);
                    this.responseCallback.onFailure(RealCall.this, e);
                }
            }
            finally {
                RealCall.this.client.dispatcher().finished(this);
            }
        }
    }
}
