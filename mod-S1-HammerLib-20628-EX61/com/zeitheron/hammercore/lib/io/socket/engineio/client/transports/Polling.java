// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.io.socket.engineio.client.transports;

import java.util.Map;
import com.zeitheron.hammercore.lib.io.socket.parseqs.ParseQS;
import com.zeitheron.hammercore.lib.io.socket.yeast.Yeast;
import java.util.HashMap;
import com.zeitheron.hammercore.lib.io.socket.utf8.UTF8Exception;
import com.zeitheron.hammercore.lib.io.socket.engineio.parser.Packet;
import com.zeitheron.hammercore.lib.io.socket.engineio.parser.Parser;
import java.util.logging.Level;
import com.zeitheron.hammercore.lib.io.socket.thread.EventThread;
import com.zeitheron.hammercore.lib.io.socket.emitter.Emitter;
import java.util.logging.Logger;
import com.zeitheron.hammercore.lib.io.socket.engineio.client.Transport;

public abstract class Polling extends Transport
{
    private static final Logger logger;
    public static final String NAME = "polling";
    public static final String EVENT_POLL = "poll";
    public static final String EVENT_POLL_COMPLETE = "pollComplete";
    private boolean polling;
    
    public Polling(final Options opts) {
        super(opts);
        this.name = "polling";
    }
    
    @Override
    protected void doOpen() {
        this.poll();
    }
    
    public void pause(final Runnable onPause) {
        EventThread.exec(new Runnable() {
            @Override
            public void run() {
                final Polling self = Polling.this;
                Polling.this.readyState = ReadyState.PAUSED;
                final Runnable pause = new Runnable() {
                    @Override
                    public void run() {
                        Polling.logger.fine("paused");
                        self.readyState = ReadyState.PAUSED;
                        onPause.run();
                    }
                };
                if (Polling.this.polling || !Polling.this.writable) {
                    final int[] total = { 0 };
                    if (Polling.this.polling) {
                        Polling.logger.fine("we are currently polling - waiting to pause");
                        final int[] array = total;
                        final int n = 0;
                        ++array[n];
                        Polling.this.once("pollComplete", new Listener() {
                            @Override
                            public void call(final Object... args) {
                                Polling.logger.fine("pre-pause polling complete");
                                final int[] val$total = total;
                                final int n = 0;
                                final int n2 = val$total[n] - 1;
                                val$total[n] = n2;
                                if (n2 == 0) {
                                    pause.run();
                                }
                            }
                        });
                    }
                    if (!Polling.this.writable) {
                        Polling.logger.fine("we are currently writing - waiting to pause");
                        final int[] array2 = total;
                        final int n2 = 0;
                        ++array2[n2];
                        Polling.this.once("drain", new Listener() {
                            @Override
                            public void call(final Object... args) {
                                Polling.logger.fine("pre-pause writing complete");
                                final int[] val$total = total;
                                final int n = 0;
                                final int n2 = val$total[n] - 1;
                                val$total[n] = n2;
                                if (n2 == 0) {
                                    pause.run();
                                }
                            }
                        });
                    }
                }
                else {
                    pause.run();
                }
            }
        });
    }
    
    private void poll() {
        Polling.logger.fine("polling");
        this.polling = true;
        this.doPoll();
        this.emit("poll", new Object[0]);
    }
    
    @Override
    protected void onData(final String data) {
        this._onData(data);
    }
    
    @Override
    protected void onData(final byte[] data) {
        this._onData(data);
    }
    
    private void _onData(final Object data) {
        final Polling self = this;
        if (Polling.logger.isLoggable(Level.FINE)) {
            Polling.logger.fine(String.format("polling got data %s", data));
        }
        final Parser.DecodePayloadCallback callback = new Parser.DecodePayloadCallback() {
            @Override
            public boolean call(final Packet packet, final int index, final int total) {
                if (self.readyState == ReadyState.OPENING) {
                    Transport.this.onOpen();
                }
                if ("close".equals(packet.type)) {
                    Transport.this.onClose();
                    return false;
                }
                Transport.this.onPacket(packet);
                return true;
            }
        };
        if (data instanceof String) {
            final Parser.DecodePayloadCallback<String> tempCallback = callback;
            Parser.decodePayload((String)data, tempCallback);
        }
        else if (data instanceof byte[]) {
            Parser.decodePayload((byte[])data, callback);
        }
        if (this.readyState != ReadyState.CLOSED) {
            this.polling = false;
            this.emit("pollComplete", new Object[0]);
            if (this.readyState == ReadyState.OPEN) {
                this.poll();
            }
            else if (Polling.logger.isLoggable(Level.FINE)) {
                Polling.logger.fine(String.format("ignoring poll - transport state '%s'", this.readyState));
            }
        }
    }
    
    @Override
    protected void doClose() {
        final Polling self = this;
        final Listener close = new Listener() {
            @Override
            public void call(final Object... args) {
                Polling.logger.fine("writing close packet");
                try {
                    self.write(new Packet[] { new Packet("close") });
                }
                catch (final UTF8Exception err) {
                    throw new RuntimeException(err);
                }
            }
        };
        if (this.readyState == ReadyState.OPEN) {
            Polling.logger.fine("transport open - closing");
            close.call(new Object[0]);
        }
        else {
            Polling.logger.fine("transport not open - deferring close");
            this.once("open", close);
        }
    }
    
    @Override
    protected void write(final Packet[] packets) throws UTF8Exception {
        final Polling self = this;
        this.writable = false;
        final Runnable callbackfn = new Runnable() {
            @Override
            public void run() {
                self.writable = true;
                self.emit("drain", new Object[0]);
            }
        };
        Parser.encodePayload(packets, new Parser.EncodeCallback() {
            @Override
            public void call(final Object data) {
                if (data instanceof byte[]) {
                    self.doWrite((byte[])data, callbackfn);
                }
                else if (data instanceof String) {
                    self.doWrite((String)data, callbackfn);
                }
                else {
                    Polling.logger.warning("Unexpected data: " + data);
                }
            }
        });
    }
    
    protected String uri() {
        Map<String, String> query = this.query;
        if (query == null) {
            query = new HashMap<String, String>();
        }
        final String schema = this.secure ? "https" : "http";
        String port = "";
        if (this.timestampRequests) {
            query.put(this.timestampParam, Yeast.yeast());
        }
        String derivedQuery = ParseQS.encode(query);
        if (this.port > 0 && (("https".equals(schema) && this.port != 443) || ("http".equals(schema) && this.port != 80))) {
            port = ":" + this.port;
        }
        if (derivedQuery.length() > 0) {
            derivedQuery = "?" + derivedQuery;
        }
        final boolean ipv6 = this.hostname.contains(":");
        return schema + "://" + (ipv6 ? ("[" + this.hostname + "]") : this.hostname) + port + this.path + derivedQuery;
    }
    
    protected abstract void doWrite(final byte[] p0, final Runnable p1);
    
    protected abstract void doWrite(final String p0, final Runnable p1);
    
    protected abstract void doPoll();
    
    static {
        logger = Logger.getLogger(Polling.class.getName());
    }
}
