// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.io.socket.engineio.client.transports;

import com.zeitheron.hammercore.lib.io.socket.parseqs.ParseQS;
import com.zeitheron.hammercore.lib.io.socket.yeast.Yeast;
import java.util.HashMap;
import com.zeitheron.hammercore.lib.io.socket.utf8.UTF8Exception;
import com.zeitheron.hammercore.lib.io.socket.engineio.parser.Parser;
import com.zeitheron.hammercore.lib.io.socket.engineio.parser.Packet;
import java.util.Iterator;
import com.zeitheron.hammercore.lib.okio.ByteString;
import com.zeitheron.hammercore.lib.io.socket.thread.EventThread;
import com.zeitheron.hammercore.lib.okhttp3.Response;
import com.zeitheron.hammercore.lib.okhttp3.WebSocketListener;
import java.util.Map;
import com.zeitheron.hammercore.lib.okhttp3.Request;
import com.zeitheron.hammercore.lib.okhttp3.OkHttpClient;
import java.util.Comparator;
import java.util.List;
import java.util.TreeMap;
import java.util.logging.Logger;
import com.zeitheron.hammercore.lib.io.socket.engineio.client.Transport;

public class WebSocket extends Transport
{
    public static final String NAME = "websocket";
    private static final Logger logger;
    private com.zeitheron.hammercore.lib.okhttp3.WebSocket ws;
    
    public WebSocket(final Options opts) {
        super(opts);
        this.name = "websocket";
    }
    
    @Override
    protected void doOpen() {
        final Map<String, List<String>> headers = new TreeMap<String, List<String>>(String.CASE_INSENSITIVE_ORDER);
        this.emit("requestHeaders", headers);
        final WebSocket self = this;
        final com.zeitheron.hammercore.lib.okhttp3.WebSocket.Factory factory = (this.webSocketFactory != null) ? this.webSocketFactory : new OkHttpClient();
        final Request.Builder builder = new Request.Builder().url(this.uri());
        for (final Map.Entry<String, List<String>> entry : headers.entrySet()) {
            for (final String v : entry.getValue()) {
                builder.addHeader(entry.getKey(), v);
            }
        }
        final Request request = builder.build();
        this.ws = factory.newWebSocket(request, new WebSocketListener() {
            @Override
            public void onOpen(final com.zeitheron.hammercore.lib.okhttp3.WebSocket webSocket, final Response response) {
                final Map<String, List<String>> headers = response.headers().toMultimap();
                EventThread.exec(new Runnable() {
                    @Override
                    public void run() {
                        self.emit("responseHeaders", headers);
                        Transport.this.onOpen();
                    }
                });
            }
            
            @Override
            public void onMessage(final com.zeitheron.hammercore.lib.okhttp3.WebSocket webSocket, final String text) {
                if (text == null) {
                    return;
                }
                EventThread.exec(new Runnable() {
                    @Override
                    public void run() {
                        Transport.this.onData(text);
                    }
                });
            }
            
            @Override
            public void onMessage(final com.zeitheron.hammercore.lib.okhttp3.WebSocket webSocket, final ByteString bytes) {
                if (bytes == null) {
                    return;
                }
                EventThread.exec(new Runnable() {
                    @Override
                    public void run() {
                        Transport.this.onData(bytes.toByteArray());
                    }
                });
            }
            
            @Override
            public void onClosed(final com.zeitheron.hammercore.lib.okhttp3.WebSocket webSocket, final int code, final String reason) {
                EventThread.exec(new Runnable() {
                    @Override
                    public void run() {
                        Transport.this.onClose();
                    }
                });
            }
            
            @Override
            public void onFailure(final com.zeitheron.hammercore.lib.okhttp3.WebSocket webSocket, final Throwable t, final Response response) {
                if (!(t instanceof Exception)) {
                    return;
                }
                EventThread.exec(new Runnable() {
                    @Override
                    public void run() {
                        Transport.this.onError("websocket error", (Exception)t);
                    }
                });
            }
        });
    }
    
    @Override
    protected void write(final Packet[] packets) throws UTF8Exception {
        final WebSocket self = this;
        this.writable = false;
        final Runnable done = new Runnable() {
            @Override
            public void run() {
                EventThread.nextTick(new Runnable() {
                    @Override
                    public void run() {
                        self.writable = true;
                        self.emit("drain", new Object[0]);
                    }
                });
            }
        };
        final int[] total = { packets.length };
        for (final Packet packet : packets) {
            if (this.readyState != ReadyState.OPENING && this.readyState != ReadyState.OPEN) {
                break;
            }
            Parser.encodePacket(packet, new Parser.EncodeCallback() {
                @Override
                public void call(final Object packet) {
                    try {
                        if (packet instanceof String) {
                            self.ws.send((String)packet);
                        }
                        else if (packet instanceof byte[]) {
                            self.ws.send(ByteString.of((byte[])packet));
                        }
                    }
                    catch (final IllegalStateException e) {
                        WebSocket.logger.fine("websocket closed before we could write");
                    }
                    final boolean b = false;
                    final int[] val$total = total;
                    final int n = 0;
                    final int n2 = val$total[n] - 1;
                    val$total[n] = n2;
                    if ((b ? 1 : 0) == n2) {
                        done.run();
                    }
                }
            });
        }
    }
    
    @Override
    protected void doClose() {
        if (this.ws != null) {
            this.ws.close(1000, "");
            this.ws = null;
        }
    }
    
    protected String uri() {
        Map<String, String> query = this.query;
        if (query == null) {
            query = new HashMap<String, String>();
        }
        final String schema = this.secure ? "wss" : "ws";
        String port = "";
        if (this.port > 0 && (("wss".equals(schema) && this.port != 443) || ("ws".equals(schema) && this.port != 80))) {
            port = ":" + this.port;
        }
        if (this.timestampRequests) {
            query.put(this.timestampParam, Yeast.yeast());
        }
        String derivedQuery = ParseQS.encode(query);
        if (derivedQuery.length() > 0) {
            derivedQuery = "?" + derivedQuery;
        }
        final boolean ipv6 = this.hostname.contains(":");
        return schema + "://" + (ipv6 ? ("[" + this.hostname + "]") : this.hostname) + port + this.path + derivedQuery;
    }
    
    static {
        logger = Logger.getLogger(PollingXHR.class.getName());
    }
}
