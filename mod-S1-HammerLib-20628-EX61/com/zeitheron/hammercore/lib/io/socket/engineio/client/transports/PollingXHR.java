// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.io.socket.engineio.client.transports;

import com.zeitheron.hammercore.lib.okhttp3.ResponseBody;
import java.util.Iterator;
import java.io.IOException;
import com.zeitheron.hammercore.lib.okhttp3.Callback;
import com.zeitheron.hammercore.lib.okhttp3.HttpUrl;
import com.zeitheron.hammercore.lib.okhttp3.RequestBody;
import java.util.Map;
import com.zeitheron.hammercore.lib.okhttp3.Request;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.TreeMap;
import com.zeitheron.hammercore.lib.okhttp3.OkHttpClient;
import com.zeitheron.hammercore.lib.okhttp3.Response;
import com.zeitheron.hammercore.lib.okhttp3.Call;
import com.zeitheron.hammercore.lib.okhttp3.MediaType;
import java.util.logging.Level;
import com.zeitheron.hammercore.lib.io.socket.thread.EventThread;
import com.zeitheron.hammercore.lib.io.socket.emitter.Emitter;
import com.zeitheron.hammercore.lib.io.socket.engineio.client.Transport;
import java.util.logging.Logger;

public class PollingXHR extends Polling
{
    private static final Logger logger;
    private static boolean LOGGABLE_FINE;
    
    public PollingXHR(final Options opts) {
        super(opts);
    }
    
    protected Request request() {
        return this.request(null);
    }
    
    protected Request request(Request.Options opts) {
        if (opts == null) {
            opts = new Request.Options();
        }
        opts.uri = this.uri();
        opts.callFactory = this.callFactory;
        final Request req = new Request(opts);
        final PollingXHR self = this;
        req.on("requestHeaders", new Listener() {
            @Override
            public void call(final Object... args) {
                self.emit("requestHeaders", args[0]);
            }
        }).on("responseHeaders", new Listener() {
            @Override
            public void call(final Object... args) {
                EventThread.exec(new Runnable() {
                    @Override
                    public void run() {
                        self.emit("responseHeaders", args[0]);
                    }
                });
            }
        });
        return req;
    }
    
    @Override
    protected void doWrite(final byte[] data, final Runnable fn) {
        this.doWrite((Object)data, fn);
    }
    
    @Override
    protected void doWrite(final String data, final Runnable fn) {
        this.doWrite((Object)data, fn);
    }
    
    private void doWrite(final Object data, final Runnable fn) {
        final Request.Options opts = new Request.Options();
        opts.method = "POST";
        opts.data = data;
        final Request req = this.request(opts);
        final PollingXHR self = this;
        req.on("success", new Listener() {
            @Override
            public void call(final Object... args) {
                EventThread.exec(new Runnable() {
                    @Override
                    public void run() {
                        fn.run();
                    }
                });
            }
        });
        req.on("error", new Listener() {
            @Override
            public void call(final Object... args) {
                EventThread.exec(new Runnable() {
                    @Override
                    public void run() {
                        final Exception err = (args.length > 0 && args[0] instanceof Exception) ? ((Exception)args[0]) : null;
                        Transport.this.onError("xhr post error", err);
                    }
                });
            }
        });
        req.create();
    }
    
    @Override
    protected void doPoll() {
        PollingXHR.logger.fine("xhr poll");
        final Request req = this.request();
        final PollingXHR self = this;
        req.on("data", new Listener() {
            @Override
            public void call(final Object... args) {
                EventThread.exec(new Runnable() {
                    @Override
                    public void run() {
                        final Object arg = (args.length > 0) ? args[0] : null;
                        if (arg instanceof String) {
                            self.onData((String)arg);
                        }
                        else if (arg instanceof byte[]) {
                            self.onData((byte[])arg);
                        }
                    }
                });
            }
        });
        req.on("error", new Listener() {
            @Override
            public void call(final Object... args) {
                EventThread.exec(new Runnable() {
                    @Override
                    public void run() {
                        final Exception err = (args.length > 0 && args[0] instanceof Exception) ? ((Exception)args[0]) : null;
                        Transport.this.onError("xhr poll error", err);
                    }
                });
            }
        });
        req.create();
    }
    
    static {
        logger = Logger.getLogger(PollingXHR.class.getName());
        PollingXHR.LOGGABLE_FINE = PollingXHR.logger.isLoggable(Level.FINE);
    }
    
    public static class Request extends Emitter
    {
        public static final String EVENT_SUCCESS = "success";
        public static final String EVENT_DATA = "data";
        public static final String EVENT_ERROR = "error";
        public static final String EVENT_REQUEST_HEADERS = "requestHeaders";
        public static final String EVENT_RESPONSE_HEADERS = "responseHeaders";
        private static final String BINARY_CONTENT_TYPE = "application/octet-stream";
        private static final String TEXT_CONTENT_TYPE = "text/plain;charset=UTF-8";
        private static final MediaType BINARY_MEDIA_TYPE;
        private static final MediaType TEXT_MEDIA_TYPE;
        private String method;
        private String uri;
        private Object data;
        private Call.Factory callFactory;
        private Response response;
        private Call requestCall;
        
        public Request(final Options opts) {
            this.method = ((opts.method != null) ? opts.method : "GET");
            this.uri = opts.uri;
            this.data = opts.data;
            this.callFactory = ((opts.callFactory != null) ? opts.callFactory : new OkHttpClient());
        }
        
        public void create() {
            final Request self = this;
            if (PollingXHR.LOGGABLE_FINE) {
                PollingXHR.logger.fine(String.format("xhr open %s: %s", this.method, this.uri));
            }
            final Map<String, List<String>> headers = new TreeMap<String, List<String>>(String.CASE_INSENSITIVE_ORDER);
            if ("POST".equals(this.method)) {
                if (this.data instanceof byte[]) {
                    headers.put("Content-type", new LinkedList<String>(Collections.singletonList("application/octet-stream")));
                }
                else {
                    headers.put("Content-type", new LinkedList<String>(Collections.singletonList("text/plain;charset=UTF-8")));
                }
            }
            headers.put("Accept", new LinkedList<String>(Collections.singletonList("*/*")));
            this.onRequestHeaders(headers);
            if (PollingXHR.LOGGABLE_FINE) {
                PollingXHR.logger.fine(String.format("sending xhr with url %s | data %s", this.uri, (this.data instanceof byte[]) ? Arrays.toString((byte[])this.data) : this.data));
            }
            final com.zeitheron.hammercore.lib.okhttp3.Request.Builder requestBuilder = new com.zeitheron.hammercore.lib.okhttp3.Request.Builder();
            for (final Map.Entry<String, List<String>> header : headers.entrySet()) {
                for (final String v : header.getValue()) {
                    requestBuilder.addHeader(header.getKey(), v);
                }
            }
            RequestBody body = null;
            if (this.data instanceof byte[]) {
                body = RequestBody.create(Request.BINARY_MEDIA_TYPE, (byte[])this.data);
            }
            else if (this.data instanceof String) {
                body = RequestBody.create(Request.TEXT_MEDIA_TYPE, (String)this.data);
            }
            final com.zeitheron.hammercore.lib.okhttp3.Request request = requestBuilder.url(HttpUrl.parse(self.uri)).method(self.method, body).build();
            (this.requestCall = this.callFactory.newCall(request)).enqueue(new Callback() {
                @Override
                public void onFailure(final Call call, final IOException e) {
                    Request.this.onError(e);
                }
                
                @Override
                public void onResponse(final Call call, final Response response) throws IOException {
                    self.response = response;
                    Request.this.onResponseHeaders(response.headers().toMultimap());
                    try {
                        if (response.isSuccessful()) {
                            Request.this.onLoad();
                        }
                        else {
                            Request.this.onError(new IOException(Integer.toString(response.code())));
                        }
                    }
                    finally {
                        response.close();
                    }
                }
            });
        }
        
        private void onSuccess() {
            this.emit("success", new Object[0]);
        }
        
        private void onData(final String data) {
            this.emit("data", data);
            this.onSuccess();
        }
        
        private void onData(final byte[] data) {
            this.emit("data", data);
            this.onSuccess();
        }
        
        private void onError(final Exception err) {
            this.emit("error", err);
        }
        
        private void onRequestHeaders(final Map<String, List<String>> headers) {
            this.emit("requestHeaders", headers);
        }
        
        private void onResponseHeaders(final Map<String, List<String>> headers) {
            this.emit("responseHeaders", headers);
        }
        
        private void onLoad() {
            final ResponseBody body = this.response.body();
            final String contentType = body.contentType().toString();
            try {
                if ("application/octet-stream".equalsIgnoreCase(contentType)) {
                    this.onData(body.bytes());
                }
                else {
                    this.onData(body.string());
                }
            }
            catch (final IOException e) {
                this.onError(e);
            }
        }
        
        static {
            BINARY_MEDIA_TYPE = MediaType.parse("application/octet-stream");
            TEXT_MEDIA_TYPE = MediaType.parse("text/plain;charset=UTF-8");
        }
        
        public static class Options
        {
            public String uri;
            public String method;
            public Object data;
            public Call.Factory callFactory;
        }
    }
}
