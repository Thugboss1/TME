// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.io.socket.engineio.client;

import com.zeitheron.hammercore.lib.io.socket.engineio.parser.Parser;
import com.zeitheron.hammercore.lib.io.socket.utf8.UTF8Exception;
import com.zeitheron.hammercore.lib.io.socket.engineio.parser.Packet;
import com.zeitheron.hammercore.lib.io.socket.thread.EventThread;
import com.zeitheron.hammercore.lib.okhttp3.Call;
import com.zeitheron.hammercore.lib.okhttp3.WebSocket;
import java.util.Map;
import com.zeitheron.hammercore.lib.io.socket.emitter.Emitter;

public abstract class Transport extends Emitter
{
    public static final String EVENT_OPEN = "open";
    public static final String EVENT_CLOSE = "close";
    public static final String EVENT_PACKET = "packet";
    public static final String EVENT_DRAIN = "drain";
    public static final String EVENT_ERROR = "error";
    public static final String EVENT_REQUEST_HEADERS = "requestHeaders";
    public static final String EVENT_RESPONSE_HEADERS = "responseHeaders";
    public boolean writable;
    public String name;
    public Map<String, String> query;
    protected boolean secure;
    protected boolean timestampRequests;
    protected int port;
    protected String path;
    protected String hostname;
    protected String timestampParam;
    protected Socket socket;
    protected ReadyState readyState;
    protected WebSocket.Factory webSocketFactory;
    protected Call.Factory callFactory;
    
    public Transport(final Options opts) {
        this.path = opts.path;
        this.hostname = opts.hostname;
        this.port = opts.port;
        this.secure = opts.secure;
        this.query = opts.query;
        this.timestampParam = opts.timestampParam;
        this.timestampRequests = opts.timestampRequests;
        this.socket = opts.socket;
        this.webSocketFactory = opts.webSocketFactory;
        this.callFactory = opts.callFactory;
    }
    
    protected Transport onError(final String msg, final Exception desc) {
        final Exception err = new EngineIOException(msg, desc);
        this.emit("error", err);
        return this;
    }
    
    public Transport open() {
        EventThread.exec(new Runnable() {
            @Override
            public void run() {
                if (Transport.this.readyState == ReadyState.CLOSED || Transport.this.readyState == null) {
                    Transport.this.readyState = ReadyState.OPENING;
                    Transport.this.doOpen();
                }
            }
        });
        return this;
    }
    
    public Transport close() {
        EventThread.exec(new Runnable() {
            @Override
            public void run() {
                if (Transport.this.readyState == ReadyState.OPENING || Transport.this.readyState == ReadyState.OPEN) {
                    Transport.this.doClose();
                    Transport.this.onClose();
                }
            }
        });
        return this;
    }
    
    public void send(final Packet[] packets) {
        EventThread.exec(new Runnable() {
            @Override
            public void run() {
                if (Transport.this.readyState == ReadyState.OPEN) {
                    try {
                        Transport.this.write(packets);
                        return;
                    }
                    catch (final UTF8Exception err) {
                        throw new RuntimeException(err);
                    }
                    throw new RuntimeException("Transport not open");
                }
                throw new RuntimeException("Transport not open");
            }
        });
    }
    
    protected void onOpen() {
        this.readyState = ReadyState.OPEN;
        this.writable = true;
        this.emit("open", new Object[0]);
    }
    
    protected void onData(final String data) {
        this.onPacket(Parser.decodePacket(data));
    }
    
    protected void onData(final byte[] data) {
        this.onPacket(Parser.decodePacket(data));
    }
    
    protected void onPacket(final Packet packet) {
        this.emit("packet", packet);
    }
    
    protected void onClose() {
        this.readyState = ReadyState.CLOSED;
        this.emit("close", new Object[0]);
    }
    
    protected abstract void write(final Packet[] p0) throws UTF8Exception;
    
    protected abstract void doOpen();
    
    protected abstract void doClose();
    
    protected enum ReadyState
    {
        OPENING, 
        OPEN, 
        CLOSED, 
        PAUSED;
        
        @Override
        public String toString() {
            return super.toString().toLowerCase();
        }
    }
    
    public static class Options
    {
        public String hostname;
        public String path;
        public String timestampParam;
        public boolean secure;
        public boolean timestampRequests;
        public int port;
        public int policyPort;
        public Map<String, String> query;
        protected Socket socket;
        public WebSocket.Factory webSocketFactory;
        public Call.Factory callFactory;
        
        public Options() {
            this.port = -1;
            this.policyPort = -1;
        }
    }
}
