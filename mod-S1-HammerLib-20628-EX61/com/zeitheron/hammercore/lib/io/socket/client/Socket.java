// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.io.socket.client;

import com.zeitheron.hammercore.lib.zlib.json.JSONObject;
import com.zeitheron.hammercore.lib.zlib.error.JSONException;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.logging.Level;
import com.zeitheron.hammercore.lib.io.socket.thread.EventThread;
import java.util.LinkedList;
import java.util.HashMap;
import com.zeitheron.hammercore.lib.zlib.json.JSONArray;
import com.zeitheron.hammercore.lib.io.socket.parser.Packet;
import java.util.List;
import java.util.Queue;
import java.util.Map;
import java.util.logging.Logger;
import com.zeitheron.hammercore.lib.io.socket.emitter.Emitter;

public class Socket extends Emitter
{
    private static final Logger logger;
    public static final String EVENT_CONNECT = "connect";
    public static final String EVENT_CONNECTING = "connecting";
    public static final String EVENT_DISCONNECT = "disconnect";
    public static final String EVENT_ERROR = "error";
    public static final String EVENT_MESSAGE = "message";
    public static final String EVENT_CONNECT_ERROR = "connect_error";
    public static final String EVENT_CONNECT_TIMEOUT = "connect_timeout";
    public static final String EVENT_RECONNECT = "reconnect";
    public static final String EVENT_RECONNECT_ERROR = "reconnect_error";
    public static final String EVENT_RECONNECT_FAILED = "reconnect_failed";
    public static final String EVENT_RECONNECT_ATTEMPT = "reconnect_attempt";
    public static final String EVENT_RECONNECTING = "reconnecting";
    public static final String EVENT_PING = "ping";
    public static final String EVENT_PONG = "pong";
    protected static Map<String, Integer> events;
    String id;
    private volatile boolean connected;
    private int ids;
    private String nsp;
    private Manager io;
    private String query;
    private Map<Integer, Ack> acks;
    private Queue<On.Handle> subs;
    private final Queue<List<Object>> receiveBuffer;
    private final Queue<Packet<JSONArray>> sendBuffer;
    
    public Socket(final Manager io, final String nsp, final Manager.Options opts) {
        this.acks = new HashMap<Integer, Ack>();
        this.receiveBuffer = new LinkedList<List<Object>>();
        this.sendBuffer = new LinkedList<Packet<JSONArray>>();
        this.io = io;
        this.nsp = nsp;
        if (opts != null) {
            this.query = opts.query;
        }
    }
    
    private void subEvents() {
        if (this.subs != null) {
            return;
        }
        final Manager io = this.io;
        this.subs = new LinkedList<On.Handle>() {
            {
                this.add(On.on(io, "open", new Listener() {
                    @Override
                    public void call(final Object... args) {
                        Socket.this.onopen();
                    }
                }));
                this.add(On.on(io, "packet", new Listener() {
                    @Override
                    public void call(final Object... args) {
                        Socket.this.onpacket((Packet)args[0]);
                    }
                }));
                this.add(On.on(io, "close", new Listener() {
                    @Override
                    public void call(final Object... args) {
                        Socket.this.onclose((args.length > 0) ? ((String)args[0]) : null);
                    }
                }));
            }
        };
    }
    
    public Socket open() {
        EventThread.exec(new Runnable() {
            @Override
            public void run() {
                if (Socket.this.connected) {
                    return;
                }
                Socket.this.subEvents();
                Socket.this.io.open();
                if (Manager.ReadyState.OPEN == Socket.this.io.readyState) {
                    Socket.this.onopen();
                }
                Socket.this.emit("connecting", new Object[0]);
            }
        });
        return this;
    }
    
    public Socket connect() {
        return this.open();
    }
    
    public Socket send(final Object... args) {
        EventThread.exec(new Runnable() {
            @Override
            public void run() {
                Socket.this.emit("message", args);
            }
        });
        return this;
    }
    
    @Override
    public Emitter emit(final String event, final Object... args) {
        EventThread.exec(new Runnable() {
            @Override
            public void run() {
                if (Socket.events.containsKey(event)) {
                    Emitter.this.emit(event, args);
                    return;
                }
                final int lastIndex = args.length - 1;
                Object[] _args;
                Ack ack;
                if (args.length > 0 && args[lastIndex] instanceof Ack) {
                    _args = new Object[lastIndex];
                    for (int i = 0; i < lastIndex; ++i) {
                        _args[i] = args[i];
                    }
                    ack = (Ack)args[lastIndex];
                }
                else {
                    _args = args;
                    ack = null;
                }
                Socket.this.emit(event, _args, ack);
            }
        });
        return this;
    }
    
    public Emitter emit(final String event, final Object[] args, final Ack ack) {
        EventThread.exec(new Runnable() {
            @Override
            public void run() {
                final JSONArray jsonArgs = new JSONArray();
                jsonArgs.put(event);
                if (args != null) {
                    for (final Object arg : args) {
                        jsonArgs.put(arg);
                    }
                }
                final Packet<JSONArray> packet = new Packet<JSONArray>(2, jsonArgs);
                if (ack != null) {
                    Socket.logger.fine(String.format("emitting packet with ack id %d", Socket.this.ids));
                    Socket.this.acks.put(Socket.this.ids, ack);
                    packet.id = Socket.this.ids++;
                }
                if (Socket.this.connected) {
                    Socket.this.packet(packet);
                }
                else {
                    Socket.this.sendBuffer.add(packet);
                }
            }
        });
        return this;
    }
    
    private void packet(final Packet packet) {
        packet.nsp = this.nsp;
        this.io.packet(packet);
    }
    
    private void onopen() {
        Socket.logger.fine("transport is open - connecting");
        if (!"/".equals(this.nsp)) {
            if (this.query != null && !this.query.isEmpty()) {
                final Packet packet = new Packet(0);
                packet.query = this.query;
                this.packet(packet);
            }
            else {
                this.packet(new Packet(0));
            }
        }
    }
    
    private void onclose(final String reason) {
        if (Socket.logger.isLoggable(Level.FINE)) {
            Socket.logger.fine(String.format("close (%s)", reason));
        }
        this.connected = false;
        this.id = null;
        this.emit("disconnect", reason);
    }
    
    private void onpacket(final Packet<?> packet) {
        if (!this.nsp.equals(packet.nsp)) {
            return;
        }
        switch (packet.type) {
            case 0: {
                this.onconnect();
                break;
            }
            case 2: {
                final Packet<JSONArray> p = (Packet<JSONArray>)packet;
                this.onevent(p);
                break;
            }
            case 5: {
                final Packet<JSONArray> p = (Packet<JSONArray>)packet;
                this.onevent(p);
                break;
            }
            case 3: {
                final Packet<JSONArray> p = (Packet<JSONArray>)packet;
                this.onack(p);
                break;
            }
            case 6: {
                final Packet<JSONArray> p = (Packet<JSONArray>)packet;
                this.onack(p);
                break;
            }
            case 1: {
                this.ondisconnect();
                break;
            }
            case 4: {
                this.emit("error", packet.data);
                break;
            }
        }
    }
    
    private void onevent(final Packet<JSONArray> packet) {
        final List<Object> args = new ArrayList<Object>(Arrays.asList(toArray(packet.data)));
        if (Socket.logger.isLoggable(Level.FINE)) {
            Socket.logger.fine(String.format("emitting event %s", args));
        }
        if (packet.id >= 0) {
            Socket.logger.fine("attaching ack callback to event");
            args.add(this.ack(packet.id));
        }
        if (this.connected) {
            if (args.isEmpty()) {
                return;
            }
            final String event = args.remove(0).toString();
            super.emit(event, args.toArray());
        }
        else {
            this.receiveBuffer.add(args);
        }
    }
    
    private Ack ack(final int id) {
        final Socket self = this;
        final boolean[] sent = { false };
        return new Ack() {
            @Override
            public void call(final Object... args) {
                EventThread.exec(new Runnable() {
                    @Override
                    public void run() {
                        if (sent[0]) {
                            return;
                        }
                        sent[0] = true;
                        if (Socket.logger.isLoggable(Level.FINE)) {
                            Socket.logger.fine(String.format("sending ack %s", (Object[])((args.length != 0) ? args : null)));
                        }
                        final JSONArray jsonArgs = new JSONArray();
                        for (final Object arg : args) {
                            jsonArgs.put(arg);
                        }
                        final Packet<JSONArray> packet = new Packet<JSONArray>(3, jsonArgs);
                        packet.id = id;
                        Socket.this.packet(packet);
                    }
                });
            }
        };
    }
    
    private void onack(final Packet<JSONArray> packet) {
        final Ack fn = this.acks.remove(packet.id);
        if (fn != null) {
            if (Socket.logger.isLoggable(Level.FINE)) {
                Socket.logger.fine(String.format("calling ack %s with %s", packet.id, packet.data));
            }
            fn.call(toArray(packet.data));
        }
        else if (Socket.logger.isLoggable(Level.FINE)) {
            Socket.logger.fine(String.format("bad ack %s", packet.id));
        }
    }
    
    private void onconnect() {
        this.connected = true;
        this.emit("connect", new Object[0]);
        this.emitBuffered();
    }
    
    private void emitBuffered() {
        List<Object> data;
        while ((data = this.receiveBuffer.poll()) != null) {
            final String event = data.get(0);
            super.emit(event, data.toArray());
        }
        this.receiveBuffer.clear();
        Packet<JSONArray> packet;
        while ((packet = this.sendBuffer.poll()) != null) {
            this.packet(packet);
        }
        this.sendBuffer.clear();
    }
    
    private void ondisconnect() {
        if (Socket.logger.isLoggable(Level.FINE)) {
            Socket.logger.fine(String.format("server disconnect (%s)", this.nsp));
        }
        this.destroy();
        this.onclose("io server disconnect");
    }
    
    private void destroy() {
        if (this.subs != null) {
            for (final On.Handle sub : this.subs) {
                sub.destroy();
            }
            this.subs = null;
        }
        this.io.destroy(this);
    }
    
    public Socket close() {
        EventThread.exec(new Runnable() {
            @Override
            public void run() {
                if (Socket.this.connected) {
                    if (Socket.logger.isLoggable(Level.FINE)) {
                        Socket.logger.fine(String.format("performing disconnect (%s)", Socket.this.nsp));
                    }
                    Socket.this.packet(new Packet(1));
                }
                Socket.this.destroy();
                if (Socket.this.connected) {
                    Socket.this.onclose("io client disconnect");
                }
            }
        });
        return this;
    }
    
    public Socket disconnect() {
        return this.close();
    }
    
    public Manager io() {
        return this.io;
    }
    
    public boolean connected() {
        return this.connected;
    }
    
    public String id() {
        return this.id;
    }
    
    private static Object[] toArray(final JSONArray array) {
        final int length = array.length();
        final Object[] data = new Object[length];
        for (int i = 0; i < length; ++i) {
            Object v;
            try {
                v = array.get(i);
            }
            catch (final JSONException e) {
                Socket.logger.log(Level.WARNING, "An error occured while retrieving data from JSONArray", e);
                v = null;
            }
            data[i] = (JSONObject.NULL.equals(v) ? null : v);
        }
        return data;
    }
    
    static {
        logger = Logger.getLogger(Socket.class.getName());
        Socket.events = new HashMap<String, Integer>() {
            {
                this.put("connect", 1);
                this.put("connect_error", 1);
                this.put("connect_timeout", 1);
                this.put("connecting", 1);
                this.put("disconnect", 1);
                this.put("error", 1);
                this.put("reconnect", 1);
                this.put("reconnect_attempt", 1);
                this.put("reconnect_failed", 1);
                this.put("reconnect_error", 1);
                this.put("reconnecting", 1);
                this.put("ping", 1);
                this.put("pong", 1);
            }
        };
    }
}
