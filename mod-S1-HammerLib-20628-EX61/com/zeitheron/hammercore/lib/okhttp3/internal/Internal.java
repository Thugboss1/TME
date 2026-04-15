// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.okhttp3.internal;

import com.zeitheron.hammercore.lib.okhttp3.Request;
import javax.annotation.Nullable;
import java.io.IOException;
import com.zeitheron.hammercore.lib.okhttp3.Call;
import javax.net.ssl.SSLSocket;
import com.zeitheron.hammercore.lib.okhttp3.ConnectionSpec;
import com.zeitheron.hammercore.lib.okhttp3.Response;
import com.zeitheron.hammercore.lib.okhttp3.internal.connection.RouteDatabase;
import java.net.Socket;
import com.zeitheron.hammercore.lib.okhttp3.internal.connection.RealConnection;
import com.zeitheron.hammercore.lib.okhttp3.Route;
import com.zeitheron.hammercore.lib.okhttp3.internal.connection.StreamAllocation;
import com.zeitheron.hammercore.lib.okhttp3.Address;
import com.zeitheron.hammercore.lib.okhttp3.ConnectionPool;
import com.zeitheron.hammercore.lib.okhttp3.internal.cache.InternalCache;
import com.zeitheron.hammercore.lib.okhttp3.Headers;
import com.zeitheron.hammercore.lib.okhttp3.OkHttpClient;

public abstract class Internal
{
    public static Internal instance;
    
    public static void initializeInstanceForTests() {
        new OkHttpClient();
    }
    
    public abstract void addLenient(final Headers.Builder p0, final String p1);
    
    public abstract void addLenient(final Headers.Builder p0, final String p1, final String p2);
    
    public abstract void setCache(final OkHttpClient.Builder p0, final InternalCache p1);
    
    public abstract RealConnection get(final ConnectionPool p0, final Address p1, final StreamAllocation p2, final Route p3);
    
    public abstract boolean equalsNonHost(final Address p0, final Address p1);
    
    public abstract Socket deduplicate(final ConnectionPool p0, final Address p1, final StreamAllocation p2);
    
    public abstract void put(final ConnectionPool p0, final RealConnection p1);
    
    public abstract boolean connectionBecameIdle(final ConnectionPool p0, final RealConnection p1);
    
    public abstract RouteDatabase routeDatabase(final ConnectionPool p0);
    
    public abstract int code(final Response.Builder p0);
    
    public abstract void apply(final ConnectionSpec p0, final SSLSocket p1, final boolean p2);
    
    public abstract boolean isInvalidHttpUrlHost(final IllegalArgumentException p0);
    
    public abstract StreamAllocation streamAllocation(final Call p0);
    
    @Nullable
    public abstract IOException timeoutExit(final Call p0, @Nullable final IOException p1);
    
    public abstract Call newWebSocketCall(final OkHttpClient p0, final Request p1);
}
