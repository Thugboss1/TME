// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.okhttp3;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import com.zeitheron.hammercore.lib.okhttp3.internal.Util;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ExecutorService;
import javax.annotation.Nullable;

public final class Dispatcher
{
    private int maxRequests;
    private int maxRequestsPerHost;
    @Nullable
    private Runnable idleCallback;
    @Nullable
    private ExecutorService executorService;
    private final Deque<RealCall.AsyncCall> readyAsyncCalls;
    private final Deque<RealCall.AsyncCall> runningAsyncCalls;
    private final Deque<RealCall> runningSyncCalls;
    
    public Dispatcher(final ExecutorService executorService) {
        this.maxRequests = 64;
        this.maxRequestsPerHost = 5;
        this.readyAsyncCalls = new ArrayDeque<RealCall.AsyncCall>();
        this.runningAsyncCalls = new ArrayDeque<RealCall.AsyncCall>();
        this.runningSyncCalls = new ArrayDeque<RealCall>();
        this.executorService = executorService;
    }
    
    public Dispatcher() {
        this.maxRequests = 64;
        this.maxRequestsPerHost = 5;
        this.readyAsyncCalls = new ArrayDeque<RealCall.AsyncCall>();
        this.runningAsyncCalls = new ArrayDeque<RealCall.AsyncCall>();
        this.runningSyncCalls = new ArrayDeque<RealCall>();
    }
    
    public synchronized ExecutorService executorService() {
        if (this.executorService == null) {
            this.executorService = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue<Runnable>(), Util.threadFactory("OkHttp Dispatcher", false));
        }
        return this.executorService;
    }
    
    public void setMaxRequests(final int maxRequests) {
        if (maxRequests < 1) {
            throw new IllegalArgumentException("max < 1: " + maxRequests);
        }
        synchronized (this) {
            this.maxRequests = maxRequests;
        }
        this.promoteAndExecute();
    }
    
    public synchronized int getMaxRequests() {
        return this.maxRequests;
    }
    
    public void setMaxRequestsPerHost(final int maxRequestsPerHost) {
        if (maxRequestsPerHost < 1) {
            throw new IllegalArgumentException("max < 1: " + maxRequestsPerHost);
        }
        synchronized (this) {
            this.maxRequestsPerHost = maxRequestsPerHost;
        }
        this.promoteAndExecute();
    }
    
    public synchronized int getMaxRequestsPerHost() {
        return this.maxRequestsPerHost;
    }
    
    public synchronized void setIdleCallback(@Nullable final Runnable idleCallback) {
        this.idleCallback = idleCallback;
    }
    
    void enqueue(final RealCall.AsyncCall call) {
        synchronized (this) {
            this.readyAsyncCalls.add(call);
        }
        this.promoteAndExecute();
    }
    
    public synchronized void cancelAll() {
        for (final RealCall.AsyncCall call : this.readyAsyncCalls) {
            call.get().cancel();
        }
        for (final RealCall.AsyncCall call : this.runningAsyncCalls) {
            call.get().cancel();
        }
        for (final RealCall call2 : this.runningSyncCalls) {
            call2.cancel();
        }
    }
    
    private boolean promoteAndExecute() {
        assert !Thread.holdsLock(this);
        final List<RealCall.AsyncCall> executableCalls = new ArrayList<RealCall.AsyncCall>();
        final boolean isRunning;
        synchronized (this) {
            final Iterator<RealCall.AsyncCall> i = this.readyAsyncCalls.iterator();
            while (i.hasNext()) {
                final RealCall.AsyncCall asyncCall = i.next();
                if (this.runningAsyncCalls.size() >= this.maxRequests) {
                    break;
                }
                if (this.runningCallsForHost(asyncCall) >= this.maxRequestsPerHost) {
                    continue;
                }
                i.remove();
                executableCalls.add(asyncCall);
                this.runningAsyncCalls.add(asyncCall);
            }
            isRunning = (this.runningCallsCount() > 0);
        }
        for (int j = 0, size = executableCalls.size(); j < size; ++j) {
            final RealCall.AsyncCall asyncCall = executableCalls.get(j);
            asyncCall.executeOn(this.executorService());
        }
        return isRunning;
    }
    
    private int runningCallsForHost(final RealCall.AsyncCall call) {
        int result = 0;
        for (final RealCall.AsyncCall c : this.runningAsyncCalls) {
            if (c.get().forWebSocket) {
                continue;
            }
            if (!c.host().equals(call.host())) {
                continue;
            }
            ++result;
        }
        return result;
    }
    
    synchronized void executed(final RealCall call) {
        this.runningSyncCalls.add(call);
    }
    
    void finished(final RealCall.AsyncCall call) {
        this.finished(this.runningAsyncCalls, call);
    }
    
    void finished(final RealCall call) {
        this.finished(this.runningSyncCalls, call);
    }
    
    private <T> void finished(final Deque<T> calls, final T call) {
        final Runnable idleCallback;
        synchronized (this) {
            if (!calls.remove(call)) {
                throw new AssertionError((Object)"Call wasn't in-flight!");
            }
            idleCallback = this.idleCallback;
        }
        final boolean isRunning = this.promoteAndExecute();
        if (!isRunning && idleCallback != null) {
            idleCallback.run();
        }
    }
    
    public synchronized List<Call> queuedCalls() {
        final List<Call> result = new ArrayList<Call>();
        for (final RealCall.AsyncCall asyncCall : this.readyAsyncCalls) {
            result.add(asyncCall.get());
        }
        return Collections.unmodifiableList((List<? extends Call>)result);
    }
    
    public synchronized List<Call> runningCalls() {
        final List<Call> result = new ArrayList<Call>();
        result.addAll(this.runningSyncCalls);
        for (final RealCall.AsyncCall asyncCall : this.runningAsyncCalls) {
            result.add(asyncCall.get());
        }
        return Collections.unmodifiableList((List<? extends Call>)result);
    }
    
    public synchronized int queuedCallsCount() {
        return this.readyAsyncCalls.size();
    }
    
    public synchronized int runningCallsCount() {
        return this.runningAsyncCalls.size() + this.runningSyncCalls.size();
    }
}
