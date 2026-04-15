// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.io.socket.client;

import java.net.URL;
import java.util.logging.Level;
import java.net.URI;
import java.net.URISyntaxException;
import com.zeitheron.hammercore.lib.okhttp3.Call;
import com.zeitheron.hammercore.lib.okhttp3.WebSocket;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

public class IO
{
    private static final Logger logger;
    private static final ConcurrentHashMap<String, Manager> managers;
    public static int protocol;
    
    public static void setDefaultOkHttpWebSocketFactory(final WebSocket.Factory factory) {
        Manager.defaultWebSocketFactory = factory;
    }
    
    public static void setDefaultOkHttpCallFactory(final Call.Factory factory) {
        Manager.defaultCallFactory = factory;
    }
    
    private IO() {
    }
    
    public static Socket socket(final String uri) throws URISyntaxException {
        return socket(uri, null);
    }
    
    public static Socket socket(final String uri, final Options opts) throws URISyntaxException {
        return socket(new URI(uri), opts);
    }
    
    public static Socket socket(final URI uri) {
        return socket(uri, null);
    }
    
    public static Socket socket(final URI uri, Options opts) {
        if (opts == null) {
            opts = new Options();
        }
        final URL parsed = Url.parse(uri);
        URI source;
        try {
            source = parsed.toURI();
        }
        catch (final URISyntaxException e) {
            throw new RuntimeException(e);
        }
        final String id = Url.extractId(parsed);
        final String path = parsed.getPath();
        final boolean sameNamespace = IO.managers.containsKey(id) && IO.managers.get(id).nsps.containsKey(path);
        final boolean newConnection = opts.forceNew || !opts.multiplex || sameNamespace;
        Manager io;
        if (newConnection) {
            if (IO.logger.isLoggable(Level.FINE)) {
                IO.logger.fine(String.format("ignoring socket cache for %s", source));
            }
            io = new Manager(source, opts);
        }
        else {
            if (!IO.managers.containsKey(id)) {
                if (IO.logger.isLoggable(Level.FINE)) {
                    IO.logger.fine(String.format("new io instance for %s", source));
                }
                IO.managers.putIfAbsent(id, new Manager(source, opts));
            }
            io = IO.managers.get(id);
        }
        final String query = parsed.getQuery();
        if (query != null && (opts.query == null || opts.query.isEmpty())) {
            opts.query = query;
        }
        return io.socket(parsed.getPath(), opts);
    }
    
    static {
        logger = Logger.getLogger(IO.class.getName());
        managers = new ConcurrentHashMap<String, Manager>();
        IO.protocol = 4;
    }
    
    public static class Options extends Manager.Options
    {
        public boolean forceNew;
        public boolean multiplex;
        
        public Options() {
            this.multiplex = true;
        }
    }
}
