// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.okhttp3.internal.proxy;

import java.io.IOException;
import java.net.SocketAddress;
import java.util.Collections;
import java.net.Proxy;
import java.util.List;
import java.net.URI;
import java.net.ProxySelector;

public class NullProxySelector extends ProxySelector
{
    @Override
    public List<Proxy> select(final URI uri) {
        if (uri == null) {
            throw new IllegalArgumentException("uri must not be null");
        }
        return Collections.singletonList(Proxy.NO_PROXY);
    }
    
    @Override
    public void connectFailed(final URI uri, final SocketAddress sa, final IOException ioe) {
    }
}
