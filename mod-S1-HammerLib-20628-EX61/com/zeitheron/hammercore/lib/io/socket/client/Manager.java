// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.io.socket.client;

import com.zeitheron.hammercore.lib.io.socket.thread.EventThread;
import java.util.TimerTask;
import java.util.Timer;
import java.util.logging.Level;
import java.util.Map;
import java.util.Iterator;
import com.zeitheron.hammercore.lib.io.socket.parser.IOParser;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import com.zeitheron.hammercore.lib.io.socket.parser.Parser;
import java.util.Queue;
import com.zeitheron.hammercore.lib.io.socket.parser.Packet;
import java.util.List;
import java.net.URI;
import java.util.Date;
import java.util.Set;
import com.zeitheron.hammercore.lib.io.socket.backo.Backoff;
import com.zeitheron.hammercore.lib.okhttp3.Call;
import com.zeitheron.hammercore.lib.okhttp3.WebSocket;
import java.util.logging.Logger;
import com.zeitheron.hammercore.lib.io.socket.emitter.Emitter;

public class Manager extends Emitter
{
    private static final Logger logger;
    public static final String EVENT_OPEN = "open";
    public static final String EVENT_CLOSE = "close";
    public static final String EVENT_PACKET = "packet";
    public static final String EVENT_ERROR = "error";
    public static final String EVENT_CONNECT_ERROR = "connect_error";
    public static final String EVENT_CONNECT_TIMEOUT = "connect_timeout";
    public static final String EVENT_RECONNECT = "reconnect";
    public static final String EVENT_RECONNECT_ERROR = "reconnect_error";
    public static final String EVENT_RECONNECT_FAILED = "reconnect_failed";
    public static final String EVENT_RECONNECT_ATTEMPT = "reconnect_attempt";
    public static final String EVENT_RECONNECTING = "reconnecting";
    public static final String EVENT_PING = "ping";
    public static final String EVENT_PONG = "pong";
    public static final String EVENT_TRANSPORT = "transport";
    static WebSocket.Factory defaultWebSocketFactory;
    static Call.Factory defaultCallFactory;
    ReadyState readyState;
    private boolean _reconnection;
    private boolean skipReconnect;
    private boolean reconnecting;
    private boolean encoding;
    private int _reconnectionAttempts;
    private long _reconnectionDelay;
    private long _reconnectionDelayMax;
    private double _randomizationFactor;
    private Backoff backoff;
    private long _timeout;
    private Set<Socket> connecting;
    private Date lastPing;
    private URI uri;
    private List<Packet> packetBuffer;
    private Queue<On.Handle> subs;
    private Options opts;
    com.zeitheron.hammercore.lib.io.socket.engineio.client.Socket engine;
    private Parser.Encoder encoder;
    private Parser.Decoder decoder;
    ConcurrentHashMap<String, Socket> nsps;
    
    public Manager() {
        this(null, null);
    }
    
    public Manager(final URI uri) {
        this(uri, null);
    }
    
    public Manager(final Options opts) {
        this(null, opts);
    }
    
    public Manager(final URI uri, Options opts) {
        this.connecting = new HashSet<Socket>();
        if (opts == null) {
            opts = new Options();
        }
        if (opts.path == null) {
            opts.path = "/socket.io";
        }
        if (opts.webSocketFactory == null) {
            opts.webSocketFactory = Manager.defaultWebSocketFactory;
        }
        if (opts.callFactory == null) {
            opts.callFactory = Manager.defaultCallFactory;
        }
        this.opts = opts;
        this.nsps = new ConcurrentHashMap<String, Socket>();
        this.subs = new LinkedList<On.Handle>();
        this.reconnection(opts.reconnection);
        this.reconnectionAttempts((opts.reconnectionAttempts != 0) ? opts.reconnectionAttempts : Integer.MAX_VALUE);
        this.reconnectionDelay((opts.reconnectionDelay != 0L) ? opts.reconnectionDelay : 1000L);
        this.reconnectionDelayMax((opts.reconnectionDelayMax != 0L) ? opts.reconnectionDelayMax : 5000L);
        this.randomizationFactor((opts.randomizationFactor != 0.0) ? opts.randomizationFactor : 0.5);
        this.backoff = new Backoff().setMin(this.reconnectionDelay()).setMax(this.reconnectionDelayMax()).setJitter(this.randomizationFactor());
        this.timeout(opts.timeout);
        this.readyState = ReadyState.CLOSED;
        this.uri = uri;
        this.encoding = false;
        this.packetBuffer = new ArrayList<Packet>();
        this.encoder = ((opts.encoder != null) ? opts.encoder : new IOParser.Encoder());
        this.decoder = ((opts.decoder != null) ? opts.decoder : new IOParser.Decoder());
    }
    
    private void emitAll(final String event, final Object... args) {
        this.emit(event, args);
        for (final Socket socket : this.nsps.values()) {
            socket.emit(event, args);
        }
    }
    
    private void updateSocketIds() {
        for (final Map.Entry<String, Socket> entry : this.nsps.entrySet()) {
            final String nsp = entry.getKey();
            final Socket socket = entry.getValue();
            socket.id = this.generateId(nsp);
        }
    }
    
    private String generateId(final String nsp) {
        return ("/".equals(nsp) ? "" : (nsp + "#")) + this.engine.id();
    }
    
    public boolean reconnection() {
        return this._reconnection;
    }
    
    public Manager reconnection(final boolean v) {
        this._reconnection = v;
        return this;
    }
    
    public int reconnectionAttempts() {
        return this._reconnectionAttempts;
    }
    
    public Manager reconnectionAttempts(final int v) {
        this._reconnectionAttempts = v;
        return this;
    }
    
    public final long reconnectionDelay() {
        return this._reconnectionDelay;
    }
    
    public Manager reconnectionDelay(final long v) {
        this._reconnectionDelay = v;
        if (this.backoff != null) {
            this.backoff.setMin(v);
        }
        return this;
    }
    
    public final double randomizationFactor() {
        return this._randomizationFactor;
    }
    
    public Manager randomizationFactor(final double v) {
        this._randomizationFactor = v;
        if (this.backoff != null) {
            this.backoff.setJitter(v);
        }
        return this;
    }
    
    public final long reconnectionDelayMax() {
        return this._reconnectionDelayMax;
    }
    
    public Manager reconnectionDelayMax(final long v) {
        this._reconnectionDelayMax = v;
        if (this.backoff != null) {
            this.backoff.setMax(v);
        }
        return this;
    }
    
    public long timeout() {
        return this._timeout;
    }
    
    public Manager timeout(final long v) {
        this._timeout = v;
        return this;
    }
    
    private void maybeReconnectOnOpen() {
        if (!this.reconnecting && this._reconnection && this.backoff.getAttempts() == 0) {
            this.reconnect();
        }
    }
    
    public Manager open() {
        return this.open(null);
    }
    
    public Manager open(final OpenCallback fn) {
        EventThread.exec(new Runnable() {
            @Override
            public void run() {
                if (Manager.logger.isLoggable(Level.FINE)) {
                    Manager.logger.fine(String.format("readyState %s", Manager.this.readyState));
                }
                if (Manager.this.readyState == ReadyState.OPEN || Manager.this.readyState == ReadyState.OPENING) {
                    return;
                }
                if (Manager.logger.isLoggable(Level.FINE)) {
                    Manager.logger.fine(String.format("opening %s", Manager.this.uri));
                }
                Manager.this.engine = new Engine(Manager.this.uri, Manager.this.opts);
                final com.zeitheron.hammercore.lib.io.socket.engineio.client.Socket socket = Manager.this.engine;
                final Manager self = Manager.this;
                Manager.this.readyState = ReadyState.OPENING;
                Manager.this.skipReconnect = false;
                socket.on("transport", new Listener() {
                    @Override
                    public void call(final Object... args) {
                        self.emit("transport", args);
                    }
                });
                final On.Handle openSub = On.on(socket, "open", new Listener() {
                    @Override
                    public void call(final Object... objects) {
                        self.onopen();
                        if (fn != null) {
                            fn.call(null);
                        }
                    }
                });
                final On.Handle errorSub = On.on(socket, "error", new Listener() {
                    @Override
                    public void call(final Object... objects) {
                        final Object data = (objects.length > 0) ? objects[0] : null;
                        Manager.logger.fine("connect_error");
                        self.cleanup();
                        self.readyState = ReadyState.CLOSED;
                        self.emitAll("connect_error", data);
                        if (fn != null) {
                            final Exception err = new SocketIOException("Connection error", (data instanceof Exception) ? ((Exception)data) : null);
                            fn.call(err);
                        }
                        else {
                            self.maybeReconnectOnOpen();
                        }
                    }
                });
                if (Manager.this._timeout >= 0L) {
                    final long timeout = Manager.this._timeout;
                    Manager.logger.fine(String.format("connection attempt will timeout after %d", timeout));
                    final Timer timer = new Timer();
                    timer.schedule(new TimerTask() {
                        @Override
                        public void run() {
                            EventThread.exec(new Runnable() {
                                @Override
                                public void run() {
                                    Manager.logger.fine(String.format("connect attempt timed out after %d", timeout));
                                    openSub.destroy();
                                    socket.close();
                                    socket.emit("error", new SocketIOException("timeout"));
                                    self.emitAll("connect_timeout", timeout);
                                }
                            });
                        }
                    }, timeout);
                    Manager.this.subs.add(new On.Handle() {
                        @Override
                        public void destroy() {
                            timer.cancel();
                        }
                    });
                }
                Manager.this.subs.add(openSub);
                Manager.this.subs.add(errorSub);
                Manager.this.engine.open();
            }
        });
        return this;
    }
    
    private void onopen() {
        Manager.logger.fine("open");
        this.cleanup();
        this.readyState = ReadyState.OPEN;
        this.emit("open", new Object[0]);
        final com.zeitheron.hammercore.lib.io.socket.engineio.client.Socket socket = this.engine;
        this.subs.add(On.on(socket, "data", new Listener() {
            @Override
            public void call(final Object... objects) {
                final Object data = objects[0];
                if (data instanceof String) {
                    Manager.this.ondata((String)data);
                }
                else if (data instanceof byte[]) {
                    Manager.this.ondata((byte[])data);
                }
            }
        }));
        this.subs.add(On.on(socket, "ping", new Listener() {
            @Override
            public void call(final Object... objects) {
                Manager.this.onping();
            }
        }));
        this.subs.add(On.on(socket, "pong", new Listener() {
            @Override
            public void call(final Object... objects) {
                Manager.this.onpong();
            }
        }));
        this.subs.add(On.on(socket, "error", new Listener() {
            @Override
            public void call(final Object... objects) {
                Manager.this.onerror((Exception)objects[0]);
            }
        }));
        this.subs.add(On.on(socket, "close", new Listener() {
            @Override
            public void call(final Object... objects) {
                Manager.this.onclose((String)objects[0]);
            }
        }));
        this.decoder.onDecoded(new Parser.Decoder.Callback() {
            @Override
            public void call(final Packet packet) {
                Manager.this.ondecoded(packet);
            }
        });
    }
    
    private void onping() {
        this.lastPing = new Date();
        this.emitAll("ping", new Object[0]);
    }
    
    private void onpong() {
        this.emitAll("pong", (null != this.lastPing) ? (new Date().getTime() - this.lastPing.getTime()) : 0L);
    }
    
    private void ondata(final String data) {
        this.decoder.add(data);
    }
    
    private void ondata(final byte[] data) {
        this.decoder.add(data);
    }
    
    private void ondecoded(final Packet packet) {
        this.emit("packet", packet);
    }
    
    private void onerror(final Exception err) {
        Manager.logger.log(Level.FINE, "error", err);
        this.emitAll("error", err);
    }
    
    public Socket socket(final String nsp, final Options opts) {
        Socket socket = this.nsps.get(nsp);
        if (socket == null) {
            socket = new Socket(this, nsp, opts);
            final Socket _socket = this.nsps.putIfAbsent(nsp, socket);
            if (_socket != null) {
                socket = _socket;
            }
            else {
                final Manager self = this;
                final Socket s = socket;
                socket.on("connecting", new Listener() {
                    @Override
                    public void call(final Object... args) {
                        self.connecting.add(s);
                    }
                });
                socket.on("connect", new Listener() {
                    @Override
                    public void call(final Object... objects) {
                        s.id = Manager.this.generateId(nsp);
                    }
                });
            }
        }
        return socket;
    }
    
    public Socket socket(final String nsp) {
        return this.socket(nsp, null);
    }
    
    void destroy(final Socket socket) {
        this.connecting.remove(socket);
        if (!this.connecting.isEmpty()) {
            return;
        }
        this.close();
    }
    
    void packet(final Packet packet) {
        if (Manager.logger.isLoggable(Level.FINE)) {
            Manager.logger.fine(String.format("writing packet %s", packet));
        }
        final Manager self = this;
        if (packet.query != null && !packet.query.isEmpty() && packet.type == 0) {
            packet.nsp = packet.nsp + "?" + packet.query;
        }
        if (!self.encoding) {
            self.encoding = true;
            this.encoder.encode(packet, new Parser.Encoder.Callback() {
                @Override
                public void call(final Object[] encodedPackets) {
                    for (final Object packet : encodedPackets) {
                        if (packet instanceof String) {
                            self.engine.write((String)packet);
                        }
                        else if (packet instanceof byte[]) {
                            self.engine.write((byte[])packet);
                        }
                    }
                    self.encoding = false;
                    Manager.this.processPacketQueue();
                }
            });
        }
        else {
            self.packetBuffer.add(packet);
        }
    }
    
    private void processPacketQueue() {
        if (!this.packetBuffer.isEmpty() && !this.encoding) {
            final Packet pack = this.packetBuffer.remove(0);
            this.packet(pack);
        }
    }
    
    private void cleanup() {
        Manager.logger.fine("cleanup");
        On.Handle sub;
        while ((sub = this.subs.poll()) != null) {
            sub.destroy();
        }
        this.decoder.onDecoded(null);
        this.packetBuffer.clear();
        this.encoding = false;
        this.lastPing = null;
        this.decoder.destroy();
    }
    
    void close() {
        Manager.logger.fine("disconnect");
        this.skipReconnect = true;
        this.reconnecting = false;
        if (this.readyState != ReadyState.OPEN) {
            this.cleanup();
        }
        this.backoff.reset();
        this.readyState = ReadyState.CLOSED;
        if (this.engine != null) {
            this.engine.close();
        }
    }
    
    private void onclose(final String reason) {
        Manager.logger.fine("onclose");
        this.cleanup();
        this.backoff.reset();
        this.readyState = ReadyState.CLOSED;
        this.emit("close", reason);
        if (this._reconnection && !this.skipReconnect) {
            this.reconnect();
        }
    }
    
    private void reconnect() {
        if (this.reconnecting || this.skipReconnect) {
            return;
        }
        final Manager self = this;
        if (this.backoff.getAttempts() >= this._reconnectionAttempts) {
            Manager.logger.fine("reconnect failed");
            this.backoff.reset();
            this.emitAll("reconnect_failed", new Object[0]);
            this.reconnecting = false;
        }
        else {
            final long delay = this.backoff.duration();
            Manager.logger.fine(String.format("will wait %dms before reconnect attempt", delay));
            this.reconnecting = true;
            final Timer timer = new Timer();
            timer.schedule(new TimerTask() {
                @Override
                public void run() {
                    EventThread.exec(new Runnable() {
                        @Override
                        public void run() {
                            if (self.skipReconnect) {
                                return;
                            }
                            Manager.logger.fine("attempting reconnect");
                            final int attempts = self.backoff.getAttempts();
                            Manager.this.emitAll("reconnect_attempt", attempts);
                            Manager.this.emitAll("reconnecting", attempts);
                            if (self.skipReconnect) {
                                return;
                            }
                            self.open(new OpenCallback() {
                                @Override
                                public void call(final Exception err) {
                                    if (err != null) {
                                        Manager.logger.fine("reconnect attempt error");
                                        self.reconnecting = false;
                                        Manager.this.reconnect();
                                        Manager.this.emitAll("reconnect_error", err);
                                    }
                                    else {
                                        Manager.logger.fine("reconnect success");
                                        Manager.this.onreconnect();
                                    }
                                }
                            });
                        }
                    });
                }
            }, delay);
            this.subs.add(new On.Handle() {
                @Override
                public void destroy() {
                    timer.cancel();
                }
            });
        }
    }
    
    private void onreconnect() {
        final int attempts = this.backoff.getAttempts();
        this.reconnecting = false;
        this.backoff.reset();
        this.updateSocketIds();
        this.emitAll("reconnect", attempts);
    }
    
    static {
        logger = Logger.getLogger(Manager.class.getName());
    }
    
    enum ReadyState
    {
        CLOSED, 
        OPENING, 
        OPEN;
    }
    
    private static class Engine extends Socket
    {
        Engine(final URI uri, final Socket.Options opts) {
            super(uri, opts);
        }
    }
    
    public static class Options extends Socket.Options
    {
        public boolean reconnection;
        public int reconnectionAttempts;
        public long reconnectionDelay;
        public long reconnectionDelayMax;
        public double randomizationFactor;
        public Parser.Encoder encoder;
        public Parser.Decoder decoder;
        public long timeout;
        
        public Options() {
            this.reconnection = true;
            this.timeout = 20000L;
        }
    }
    
    public interface OpenCallback
    {
        void call(final Exception p0);
    }
}
