// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.io.socket.engineio.client;

import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import com.zeitheron.hammercore.lib.zlib.error.JSONException;
import java.util.Iterator;
import com.zeitheron.hammercore.lib.io.socket.engineio.client.transports.Polling;
import com.zeitheron.hammercore.lib.io.socket.engineio.client.transports.PollingXHR;
import java.util.logging.Level;
import com.zeitheron.hammercore.lib.io.socket.thread.EventThread;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import com.zeitheron.hammercore.lib.io.socket.parseqs.ParseQS;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.Future;
import com.zeitheron.hammercore.lib.io.socket.engineio.parser.Packet;
import java.util.LinkedList;
import java.util.Map;
import java.util.List;
import com.zeitheron.hammercore.lib.okhttp3.OkHttpClient;
import com.zeitheron.hammercore.lib.okhttp3.Call;
import com.zeitheron.hammercore.lib.okhttp3.WebSocket;
import java.util.logging.Logger;
import com.zeitheron.hammercore.lib.io.socket.emitter.Emitter;

public class Socket extends Emitter
{
    private static final Logger logger;
    private static final String PROBE_ERROR = "probe error";
    public static final String EVENT_OPEN = "open";
    public static final String EVENT_CLOSE = "close";
    public static final String EVENT_MESSAGE = "message";
    public static final String EVENT_ERROR = "error";
    public static final String EVENT_UPGRADE_ERROR = "upgradeError";
    public static final String EVENT_FLUSH = "flush";
    public static final String EVENT_DRAIN = "drain";
    public static final String EVENT_HANDSHAKE = "handshake";
    public static final String EVENT_UPGRADING = "upgrading";
    public static final String EVENT_UPGRADE = "upgrade";
    public static final String EVENT_PACKET = "packet";
    public static final String EVENT_PACKET_CREATE = "packetCreate";
    public static final String EVENT_HEARTBEAT = "heartbeat";
    public static final String EVENT_DATA = "data";
    public static final String EVENT_PING = "ping";
    public static final String EVENT_PONG = "pong";
    public static final String EVENT_TRANSPORT = "transport";
    public static final int PROTOCOL = 3;
    private static boolean priorWebsocketSuccess;
    private static WebSocket.Factory defaultWebSocketFactory;
    private static Call.Factory defaultCallFactory;
    private static OkHttpClient defaultOkHttpClient;
    private boolean secure;
    private boolean upgrade;
    private boolean timestampRequests;
    private boolean upgrading;
    private boolean rememberUpgrade;
    int port;
    private int policyPort;
    private int prevBufferLen;
    private long pingInterval;
    private long pingTimeout;
    private String id;
    String hostname;
    private String path;
    private String timestampParam;
    private List<String> transports;
    private Map<String, Transport.Options> transportOptions;
    private List<String> upgrades;
    private Map<String, String> query;
    LinkedList<Packet> writeBuffer;
    Transport transport;
    private Future pingTimeoutTimer;
    private Future pingIntervalTimer;
    private WebSocket.Factory webSocketFactory;
    private Call.Factory callFactory;
    private ReadyState readyState;
    private ScheduledExecutorService heartbeatScheduler;
    private final Listener onHeartbeatAsListener;
    
    public Socket() {
        this(new Options());
    }
    
    public Socket(final String uri) throws URISyntaxException {
        this(uri, null);
    }
    
    public Socket(final URI uri) {
        this(uri, null);
    }
    
    public Socket(final String uri, final Options opts) throws URISyntaxException {
        this((uri == null) ? null : new URI(uri), opts);
    }
    
    public Socket(final URI uri, final Options opts) {
        this((uri == null) ? opts : fromURI(uri, opts));
    }
    
    public Socket(final Options opts) {
        this.writeBuffer = new LinkedList<Packet>();
        this.onHeartbeatAsListener = new Listener() {
            @Override
            public void call(final Object... args) {
                Socket.this.onHeartbeat((args.length > 0) ? ((long)args[0]) : 0L);
            }
        };
        if (opts.host != null) {
            String hostname = opts.host;
            final boolean ipv6 = hostname.split(":").length > 2;
            if (ipv6) {
                final int start = hostname.indexOf(91);
                if (start != -1) {
                    hostname = hostname.substring(start + 1);
                }
                final int end = hostname.lastIndexOf(93);
                if (end != -1) {
                    hostname = hostname.substring(0, end);
                }
            }
            opts.hostname = hostname;
        }
        this.secure = opts.secure;
        if (opts.port == -1) {
            opts.port = (this.secure ? 443 : 80);
        }
        this.hostname = ((opts.hostname != null) ? opts.hostname : "localhost");
        this.port = opts.port;
        this.query = ((opts.query != null) ? ParseQS.decode(opts.query) : new HashMap<String, String>());
        this.upgrade = opts.upgrade;
        this.path = ((opts.path != null) ? opts.path : "/engine.io").replaceAll("/$", "") + "/";
        this.timestampParam = ((opts.timestampParam != null) ? opts.timestampParam : "t");
        this.timestampRequests = opts.timestampRequests;
        this.transports = new ArrayList<String>(Arrays.asList((opts.transports != null) ? opts.transports : new String[] { "polling", "websocket" }));
        this.transportOptions = ((opts.transportOptions != null) ? opts.transportOptions : new HashMap<String, Transport.Options>());
        this.policyPort = ((opts.policyPort != 0) ? opts.policyPort : 843);
        this.rememberUpgrade = opts.rememberUpgrade;
        this.callFactory = ((opts.callFactory != null) ? opts.callFactory : Socket.defaultCallFactory);
        this.webSocketFactory = ((opts.webSocketFactory != null) ? opts.webSocketFactory : Socket.defaultWebSocketFactory);
        if (this.callFactory == null) {
            if (Socket.defaultOkHttpClient == null) {
                Socket.defaultOkHttpClient = new OkHttpClient();
            }
            this.callFactory = Socket.defaultOkHttpClient;
        }
        if (this.webSocketFactory == null) {
            if (Socket.defaultOkHttpClient == null) {
                Socket.defaultOkHttpClient = new OkHttpClient();
            }
            this.webSocketFactory = Socket.defaultOkHttpClient;
        }
    }
    
    public static void setDefaultOkHttpWebSocketFactory(final WebSocket.Factory factory) {
        Socket.defaultWebSocketFactory = factory;
    }
    
    public static void setDefaultOkHttpCallFactory(final Call.Factory factory) {
        Socket.defaultCallFactory = factory;
    }
    
    public Socket open() {
        EventThread.exec(new Runnable() {
            @Override
            public void run() {
                String transportName;
                if (Socket.this.rememberUpgrade && Socket.priorWebsocketSuccess && Socket.this.transports.contains("websocket")) {
                    transportName = "websocket";
                }
                else {
                    if (0 == Socket.this.transports.size()) {
                        final Socket self = Socket.this;
                        EventThread.nextTick(new Runnable() {
                            @Override
                            public void run() {
                                self.emit("error", new EngineIOException("No transports available"));
                            }
                        });
                        return;
                    }
                    transportName = Socket.this.transports.get(0);
                }
                Socket.this.readyState = ReadyState.OPENING;
                final Transport transport = Socket.this.createTransport(transportName);
                Socket.this.setTransport(transport);
                transport.open();
            }
        });
        return this;
    }
    
    private Transport createTransport(final String name) {
        if (Socket.logger.isLoggable(Level.FINE)) {
            Socket.logger.fine(String.format("creating transport '%s'", name));
        }
        final Map<String, String> query = new HashMap<String, String>(this.query);
        query.put("EIO", String.valueOf(3));
        query.put("transport", name);
        if (this.id != null) {
            query.put("sid", this.id);
        }
        final Transport.Options options = this.transportOptions.get(name);
        final Transport.Options opts = new Transport.Options();
        opts.query = query;
        opts.socket = this;
        opts.hostname = ((options != null) ? options.hostname : this.hostname);
        opts.port = ((options != null) ? options.port : this.port);
        opts.secure = ((options != null) ? options.secure : this.secure);
        opts.path = ((options != null) ? options.path : this.path);
        opts.timestampRequests = ((options != null) ? options.timestampRequests : this.timestampRequests);
        opts.timestampParam = ((options != null) ? options.timestampParam : this.timestampParam);
        opts.policyPort = ((options != null) ? options.policyPort : this.policyPort);
        opts.callFactory = ((options != null) ? options.callFactory : this.callFactory);
        opts.webSocketFactory = ((options != null) ? options.webSocketFactory : this.webSocketFactory);
        Transport transport;
        if ("websocket".equals(name)) {
            transport = new com.zeitheron.hammercore.lib.io.socket.engineio.client.transports.WebSocket(opts);
        }
        else {
            if (!"polling".equals(name)) {
                throw new RuntimeException();
            }
            transport = new PollingXHR(opts);
        }
        this.emit("transport", transport);
        return transport;
    }
    
    private void setTransport(final Transport transport) {
        if (Socket.logger.isLoggable(Level.FINE)) {
            Socket.logger.fine(String.format("setting transport %s", transport.name));
        }
        final Socket self = this;
        if (this.transport != null) {
            if (Socket.logger.isLoggable(Level.FINE)) {
                Socket.logger.fine(String.format("clearing existing transport %s", this.transport.name));
            }
            this.transport.off();
        }
        this.transport = transport;
        transport.on("drain", new Listener() {
            @Override
            public void call(final Object... args) {
                Socket.this.onDrain();
            }
        }).on("packet", new Listener() {
            @Override
            public void call(final Object... args) {
                Socket.this.onPacket((args.length > 0) ? ((Packet)args[0]) : null);
            }
        }).on("error", new Listener() {
            @Override
            public void call(final Object... args) {
                Socket.this.onError((args.length > 0) ? ((Exception)args[0]) : null);
            }
        }).on("close", new Listener() {
            @Override
            public void call(final Object... args) {
                Socket.this.onClose("transport close");
            }
        });
    }
    
    private void probe(final String name) {
        if (Socket.logger.isLoggable(Level.FINE)) {
            Socket.logger.fine(String.format("probing transport '%s'", name));
        }
        final Transport[] transport = { this.createTransport(name) };
        final boolean[] failed = { false };
        final Socket self = this;
        Socket.priorWebsocketSuccess = false;
        final Runnable[] cleanup = { null };
        final Listener onTransportOpen = new Listener() {
            @Override
            public void call(final Object... args) {
                if (failed[0]) {
                    return;
                }
                if (Socket.logger.isLoggable(Level.FINE)) {
                    Socket.logger.fine(String.format("probe transport '%s' opened", name));
                }
                final Packet<String> packet = new Packet<String>("ping", "probe");
                transport[0].send(new Packet[] { packet });
                transport[0].once("packet", new Listener() {
                    @Override
                    public void call(final Object... args) {
                        if (failed[0]) {
                            return;
                        }
                        final Packet msg = (Packet)args[0];
                        if ("pong".equals(msg.type) && "probe".equals(msg.data)) {
                            if (Socket.logger.isLoggable(Level.FINE)) {
                                Socket.logger.fine(String.format("probe transport '%s' pong", name));
                            }
                            self.upgrading = true;
                            self.emit("upgrading", transport[0]);
                            if (null == transport[0]) {
                                return;
                            }
                            Socket.priorWebsocketSuccess = "websocket".equals(transport[0].name);
                            if (Socket.logger.isLoggable(Level.FINE)) {
                                Socket.logger.fine(String.format("pausing current transport '%s'", self.transport.name));
                            }
                            ((Polling)self.transport).pause(new Runnable() {
                                @Override
                                public void run() {
                                    if (failed[0]) {
                                        return;
                                    }
                                    if (ReadyState.CLOSED == self.readyState) {
                                        return;
                                    }
                                    Socket.logger.fine("changing transport and sending upgrade packet");
                                    cleanup[0].run();
                                    Socket.this.setTransport(transport[0]);
                                    final Packet packet = new Packet("upgrade");
                                    transport[0].send(new Packet[] { packet });
                                    self.emit("upgrade", transport[0]);
                                    transport[0] = null;
                                    self.upgrading = false;
                                    Socket.this.flush();
                                }
                            });
                        }
                        else {
                            if (Socket.logger.isLoggable(Level.FINE)) {
                                Socket.logger.fine(String.format("probe transport '%s' failed", name));
                            }
                            final EngineIOException err = new EngineIOException("probe error");
                            err.transport = transport[0].name;
                            self.emit("upgradeError", err);
                        }
                    }
                });
            }
        };
        final Listener freezeTransport = new Listener() {
            @Override
            public void call(final Object... args) {
                if (failed[0]) {
                    return;
                }
                failed[0] = true;
                cleanup[0].run();
                transport[0].close();
                transport[0] = null;
            }
        };
        final Listener onerror = new Listener() {
            @Override
            public void call(final Object... args) {
                final Object err = args[0];
                EngineIOException error;
                if (err instanceof Exception) {
                    error = new EngineIOException("probe error", (Throwable)err);
                }
                else if (err instanceof String) {
                    error = new EngineIOException("probe error: " + (String)err);
                }
                else {
                    error = new EngineIOException("probe error");
                }
                error.transport = transport[0].name;
                freezeTransport.call(new Object[0]);
                if (Socket.logger.isLoggable(Level.FINE)) {
                    Socket.logger.fine(String.format("probe transport \"%s\" failed because of error: %s", name, err));
                }
                self.emit("upgradeError", error);
            }
        };
        final Listener onTransportClose = new Listener() {
            @Override
            public void call(final Object... args) {
                onerror.call("transport closed");
            }
        };
        final Listener onclose = new Listener() {
            @Override
            public void call(final Object... args) {
                onerror.call("socket closed");
            }
        };
        final Listener onupgrade = new Listener() {
            @Override
            public void call(final Object... args) {
                final Transport to = (Transport)args[0];
                if (transport[0] != null && !to.name.equals(transport[0].name)) {
                    if (Socket.logger.isLoggable(Level.FINE)) {
                        Socket.logger.fine(String.format("'%s' works - aborting '%s'", to.name, transport[0].name));
                    }
                    freezeTransport.call(new Object[0]);
                }
            }
        };
        cleanup[0] = new Runnable() {
            @Override
            public void run() {
                transport[0].off("open", onTransportOpen);
                transport[0].off("error", onerror);
                transport[0].off("close", onTransportClose);
                self.off("close", onclose);
                self.off("upgrading", onupgrade);
            }
        };
        transport[0].once("open", onTransportOpen);
        transport[0].once("error", onerror);
        transport[0].once("close", onTransportClose);
        this.once("close", onclose);
        this.once("upgrading", onupgrade);
        transport[0].open();
    }
    
    private void onOpen() {
        Socket.logger.fine("socket open");
        this.readyState = ReadyState.OPEN;
        Socket.priorWebsocketSuccess = "websocket".equals(this.transport.name);
        this.emit("open", new Object[0]);
        this.flush();
        if (this.readyState == ReadyState.OPEN && this.upgrade && this.transport instanceof Polling) {
            Socket.logger.fine("starting upgrade probes");
            for (final String upgrade : this.upgrades) {
                this.probe(upgrade);
            }
        }
    }
    
    private void onPacket(final Packet packet) {
        if (this.readyState == ReadyState.OPENING || this.readyState == ReadyState.OPEN || this.readyState == ReadyState.CLOSING) {
            if (Socket.logger.isLoggable(Level.FINE)) {
                Socket.logger.fine(String.format("socket received: type '%s', data '%s'", packet.type, packet.data));
            }
            this.emit("packet", packet);
            this.emit("heartbeat", new Object[0]);
            if ("open".equals(packet.type)) {
                try {
                    this.onHandshake(new HandshakeData((String)packet.data));
                }
                catch (final JSONException e) {
                    this.emit("error", new EngineIOException(e));
                }
            }
            else if ("pong".equals(packet.type)) {
                this.setPing();
                this.emit("pong", new Object[0]);
            }
            else if ("error".equals(packet.type)) {
                final EngineIOException err = new EngineIOException("server error");
                err.code = packet.data;
                this.onError(err);
            }
            else if ("message".equals(packet.type)) {
                this.emit("data", packet.data);
                this.emit("message", packet.data);
            }
        }
        else if (Socket.logger.isLoggable(Level.FINE)) {
            Socket.logger.fine(String.format("packet received with socket readyState '%s'", this.readyState));
        }
    }
    
    private void onHandshake(final HandshakeData data) {
        this.emit("handshake", data);
        this.id = data.sid;
        this.transport.query.put("sid", data.sid);
        this.upgrades = this.filterUpgrades(Arrays.asList(data.upgrades));
        this.pingInterval = data.pingInterval;
        this.pingTimeout = data.pingTimeout;
        this.onOpen();
        if (ReadyState.CLOSED == this.readyState) {
            return;
        }
        this.setPing();
        this.off("heartbeat", this.onHeartbeatAsListener);
        this.on("heartbeat", this.onHeartbeatAsListener);
    }
    
    private void onHeartbeat(long timeout) {
        if (this.pingTimeoutTimer != null) {
            this.pingTimeoutTimer.cancel(false);
        }
        if (timeout <= 0L) {
            timeout = this.pingInterval + this.pingTimeout;
        }
        final Socket self = this;
        this.pingTimeoutTimer = this.getHeartbeatScheduler().schedule(new Runnable() {
            @Override
            public void run() {
                EventThread.exec(new Runnable() {
                    @Override
                    public void run() {
                        if (self.readyState == ReadyState.CLOSED) {
                            return;
                        }
                        Socket.this.onClose("ping timeout");
                    }
                });
            }
        }, timeout, TimeUnit.MILLISECONDS);
    }
    
    private void setPing() {
        if (this.pingIntervalTimer != null) {
            this.pingIntervalTimer.cancel(false);
        }
        final Socket self = this;
        this.pingIntervalTimer = this.getHeartbeatScheduler().schedule(new Runnable() {
            @Override
            public void run() {
                EventThread.exec(new Runnable() {
                    @Override
                    public void run() {
                        if (Socket.logger.isLoggable(Level.FINE)) {
                            Socket.logger.fine(String.format("writing ping packet - expecting pong within %sms", self.pingTimeout));
                        }
                        Socket.this.ping();
                        Socket.this.onHeartbeat(self.pingTimeout);
                    }
                });
            }
        }, this.pingInterval, TimeUnit.MILLISECONDS);
    }
    
    private void ping() {
        EventThread.exec(new Runnable() {
            @Override
            public void run() {
                Socket.this.sendPacket("ping", new Runnable() {
                    @Override
                    public void run() {
                        Socket.this.emit("ping", new Object[0]);
                    }
                });
            }
        });
    }
    
    private void onDrain() {
        for (int i = 0; i < this.prevBufferLen; ++i) {
            this.writeBuffer.poll();
        }
        this.prevBufferLen = 0;
        if (0 == this.writeBuffer.size()) {
            this.emit("drain", new Object[0]);
        }
        else {
            this.flush();
        }
    }
    
    private void flush() {
        if (this.readyState != ReadyState.CLOSED && this.transport.writable && !this.upgrading && this.writeBuffer.size() != 0) {
            if (Socket.logger.isLoggable(Level.FINE)) {
                Socket.logger.fine(String.format("flushing %d packets in socket", this.writeBuffer.size()));
            }
            this.prevBufferLen = this.writeBuffer.size();
            this.transport.send(this.writeBuffer.toArray(new Packet[this.writeBuffer.size()]));
            this.emit("flush", new Object[0]);
        }
    }
    
    public void write(final String msg) {
        this.write(msg, null);
    }
    
    public void write(final String msg, final Runnable fn) {
        this.send(msg, fn);
    }
    
    public void write(final byte[] msg) {
        this.write(msg, null);
    }
    
    public void write(final byte[] msg, final Runnable fn) {
        this.send(msg, fn);
    }
    
    public void send(final String msg) {
        this.send(msg, null);
    }
    
    public void send(final byte[] msg) {
        this.send(msg, null);
    }
    
    public void send(final String msg, final Runnable fn) {
        EventThread.exec(new Runnable() {
            @Override
            public void run() {
                Socket.this.sendPacket("message", msg, fn);
            }
        });
    }
    
    public void send(final byte[] msg, final Runnable fn) {
        EventThread.exec(new Runnable() {
            @Override
            public void run() {
                Socket.this.sendPacket("message", msg, fn);
            }
        });
    }
    
    private void sendPacket(final String type, final Runnable fn) {
        this.sendPacket(new Packet(type), fn);
    }
    
    private void sendPacket(final String type, final String data, final Runnable fn) {
        final Packet<String> packet = new Packet<String>(type, data);
        this.sendPacket(packet, fn);
    }
    
    private void sendPacket(final String type, final byte[] data, final Runnable fn) {
        final Packet<byte[]> packet = new Packet<byte[]>(type, data);
        this.sendPacket(packet, fn);
    }
    
    private void sendPacket(final Packet packet, final Runnable fn) {
        if (ReadyState.CLOSING == this.readyState || ReadyState.CLOSED == this.readyState) {
            return;
        }
        this.emit("packetCreate", packet);
        this.writeBuffer.offer(packet);
        if (null != fn) {
            this.once("flush", new Listener() {
                @Override
                public void call(final Object... args) {
                    fn.run();
                }
            });
        }
        this.flush();
    }
    
    public Socket close() {
        EventThread.exec(new Runnable() {
            @Override
            public void run() {
                if (Socket.this.readyState == ReadyState.OPENING || Socket.this.readyState == ReadyState.OPEN) {
                    Socket.this.readyState = ReadyState.CLOSING;
                    final Socket self = Socket.this;
                    final Runnable close = new Runnable() {
                        @Override
                        public void run() {
                            self.onClose("forced close");
                            Socket.logger.fine("socket closing - telling transport to close");
                            self.transport.close();
                        }
                    };
                    final Listener[] cleanupAndClose = { null };
                    cleanupAndClose[0] = new Listener() {
                        @Override
                        public void call(final Object... args) {
                            self.off("upgrade", cleanupAndClose[0]);
                            self.off("upgradeError", cleanupAndClose[0]);
                            close.run();
                        }
                    };
                    final Runnable waitForUpgrade = new Runnable() {
                        @Override
                        public void run() {
                            self.once("upgrade", cleanupAndClose[0]);
                            self.once("upgradeError", cleanupAndClose[0]);
                        }
                    };
                    if (Socket.this.writeBuffer.size() > 0) {
                        Socket.this.once("drain", new Listener() {
                            @Override
                            public void call(final Object... args) {
                                if (Socket.this.upgrading) {
                                    waitForUpgrade.run();
                                }
                                else {
                                    close.run();
                                }
                            }
                        });
                    }
                    else if (Socket.this.upgrading) {
                        waitForUpgrade.run();
                    }
                    else {
                        close.run();
                    }
                }
            }
        });
        return this;
    }
    
    private void onError(final Exception err) {
        if (Socket.logger.isLoggable(Level.FINE)) {
            Socket.logger.fine(String.format("socket error %s", err));
        }
        Socket.priorWebsocketSuccess = false;
        this.emit("error", err);
        this.onClose("transport error", err);
    }
    
    private void onClose(final String reason) {
        this.onClose(reason, null);
    }
    
    private void onClose(final String reason, final Exception desc) {
        if (ReadyState.OPENING == this.readyState || ReadyState.OPEN == this.readyState || ReadyState.CLOSING == this.readyState) {
            if (Socket.logger.isLoggable(Level.FINE)) {
                Socket.logger.fine(String.format("socket close with reason: %s", reason));
            }
            final Socket self = this;
            if (this.pingIntervalTimer != null) {
                this.pingIntervalTimer.cancel(false);
            }
            if (this.pingTimeoutTimer != null) {
                this.pingTimeoutTimer.cancel(false);
            }
            if (this.heartbeatScheduler != null) {
                this.heartbeatScheduler.shutdown();
            }
            this.transport.off("close");
            this.transport.close();
            this.transport.off();
            this.readyState = ReadyState.CLOSED;
            this.id = null;
            this.emit("close", reason, desc);
            self.writeBuffer.clear();
            self.prevBufferLen = 0;
        }
    }
    
    List<String> filterUpgrades(final List<String> upgrades) {
        final List<String> filteredUpgrades = new ArrayList<String>();
        for (final String upgrade : upgrades) {
            if (this.transports.contains(upgrade)) {
                filteredUpgrades.add(upgrade);
            }
        }
        return filteredUpgrades;
    }
    
    public String id() {
        return this.id;
    }
    
    private ScheduledExecutorService getHeartbeatScheduler() {
        if (this.heartbeatScheduler == null || this.heartbeatScheduler.isShutdown()) {
            this.heartbeatScheduler = Executors.newSingleThreadScheduledExecutor();
        }
        return this.heartbeatScheduler;
    }
    
    static {
        logger = Logger.getLogger(Socket.class.getName());
        Socket.priorWebsocketSuccess = false;
    }
    
    private enum ReadyState
    {
        OPENING, 
        OPEN, 
        CLOSING, 
        CLOSED;
        
        @Override
        public String toString() {
            return super.toString().toLowerCase();
        }
    }
    
    public static class Options extends Transport.Options
    {
        public String[] transports;
        public boolean upgrade;
        public boolean rememberUpgrade;
        public String host;
        public String query;
        public Map<String, Transport.Options> transportOptions;
        
        public Options() {
            this.upgrade = true;
        }
        
        private static Options fromURI(final URI uri, Options opts) {
            if (opts == null) {
                opts = new Options();
            }
            opts.host = uri.getHost();
            opts.secure = ("https".equals(uri.getScheme()) || "wss".equals(uri.getScheme()));
            opts.port = uri.getPort();
            final String query = uri.getRawQuery();
            if (query != null) {
                opts.query = query;
            }
            return opts;
        }
    }
}
