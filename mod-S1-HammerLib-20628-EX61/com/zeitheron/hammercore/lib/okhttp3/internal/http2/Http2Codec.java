// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.okhttp3.internal.http2;

import com.zeitheron.hammercore.lib.okio.Buffer;
import com.zeitheron.hammercore.lib.okio.ForwardingSource;
import com.zeitheron.hammercore.lib.okhttp3.internal.Util;
import com.zeitheron.hammercore.lib.okio.Source;
import com.zeitheron.hammercore.lib.okhttp3.internal.http.RealResponseBody;
import com.zeitheron.hammercore.lib.okio.Okio;
import com.zeitheron.hammercore.lib.okhttp3.internal.http.HttpHeaders;
import com.zeitheron.hammercore.lib.okhttp3.ResponseBody;
import java.net.ProtocolException;
import com.zeitheron.hammercore.lib.okhttp3.internal.http.StatusLine;
import com.zeitheron.hammercore.lib.okio.ByteString;
import java.util.Locale;
import com.zeitheron.hammercore.lib.okhttp3.internal.http.RequestLine;
import java.util.ArrayList;
import com.zeitheron.hammercore.lib.okhttp3.Headers;
import com.zeitheron.hammercore.lib.okhttp3.internal.Internal;
import com.zeitheron.hammercore.lib.okhttp3.Response;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import com.zeitheron.hammercore.lib.okio.Sink;
import com.zeitheron.hammercore.lib.okhttp3.Request;
import com.zeitheron.hammercore.lib.okhttp3.OkHttpClient;
import com.zeitheron.hammercore.lib.okhttp3.Protocol;
import com.zeitheron.hammercore.lib.okhttp3.internal.connection.StreamAllocation;
import com.zeitheron.hammercore.lib.okhttp3.Interceptor;
import java.util.List;
import com.zeitheron.hammercore.lib.okhttp3.internal.http.HttpCodec;

public final class Http2Codec implements HttpCodec
{
    private static final String CONNECTION = "connection";
    private static final String HOST = "host";
    private static final String KEEP_ALIVE = "keep-alive";
    private static final String PROXY_CONNECTION = "proxy-connection";
    private static final String TRANSFER_ENCODING = "transfer-encoding";
    private static final String TE = "te";
    private static final String ENCODING = "encoding";
    private static final String UPGRADE = "upgrade";
    private static final List<String> HTTP_2_SKIPPED_REQUEST_HEADERS;
    private static final List<String> HTTP_2_SKIPPED_RESPONSE_HEADERS;
    private final Interceptor.Chain chain;
    final StreamAllocation streamAllocation;
    private final Http2Connection connection;
    private Http2Stream stream;
    private final Protocol protocol;
    
    public Http2Codec(final OkHttpClient client, final Interceptor.Chain chain, final StreamAllocation streamAllocation, final Http2Connection connection) {
        this.chain = chain;
        this.streamAllocation = streamAllocation;
        this.connection = connection;
        this.protocol = (client.protocols().contains(Protocol.H2_PRIOR_KNOWLEDGE) ? Protocol.H2_PRIOR_KNOWLEDGE : Protocol.HTTP_2);
    }
    
    @Override
    public Sink createRequestBody(final Request request, final long contentLength) {
        return this.stream.getSink();
    }
    
    @Override
    public void writeRequestHeaders(final Request request) throws IOException {
        if (this.stream != null) {
            return;
        }
        final boolean hasRequestBody = request.body() != null;
        final List<Header> requestHeaders = http2HeadersList(request);
        this.stream = this.connection.newStream(requestHeaders, hasRequestBody);
        this.stream.readTimeout().timeout(this.chain.readTimeoutMillis(), TimeUnit.MILLISECONDS);
        this.stream.writeTimeout().timeout(this.chain.writeTimeoutMillis(), TimeUnit.MILLISECONDS);
    }
    
    @Override
    public void flushRequest() throws IOException {
        this.connection.flush();
    }
    
    @Override
    public void finishRequest() throws IOException {
        this.stream.getSink().close();
    }
    
    @Override
    public Response.Builder readResponseHeaders(final boolean expectContinue) throws IOException {
        final Headers headers = this.stream.takeHeaders();
        final Response.Builder responseBuilder = readHttp2HeadersList(headers, this.protocol);
        if (expectContinue && Internal.instance.code(responseBuilder) == 100) {
            return null;
        }
        return responseBuilder;
    }
    
    public static List<Header> http2HeadersList(final Request request) {
        final Headers headers = request.headers();
        final List<Header> result = new ArrayList<Header>(headers.size() + 4);
        result.add(new Header(Header.TARGET_METHOD, request.method()));
        result.add(new Header(Header.TARGET_PATH, RequestLine.requestPath(request.url())));
        final String host = request.header("Host");
        if (host != null) {
            result.add(new Header(Header.TARGET_AUTHORITY, host));
        }
        result.add(new Header(Header.TARGET_SCHEME, request.url().scheme()));
        for (int i = 0, size = headers.size(); i < size; ++i) {
            final ByteString name = ByteString.encodeUtf8(headers.name(i).toLowerCase(Locale.US));
            if (!Http2Codec.HTTP_2_SKIPPED_REQUEST_HEADERS.contains(name.utf8())) {
                result.add(new Header(name, headers.value(i)));
            }
        }
        return result;
    }
    
    public static Response.Builder readHttp2HeadersList(final Headers headerBlock, final Protocol protocol) throws IOException {
        StatusLine statusLine = null;
        final Headers.Builder headersBuilder = new Headers.Builder();
        for (int i = 0, size = headerBlock.size(); i < size; ++i) {
            final String name = headerBlock.name(i);
            final String value = headerBlock.value(i);
            if (name.equals(":status")) {
                statusLine = StatusLine.parse("HTTP/1.1 " + value);
            }
            else if (!Http2Codec.HTTP_2_SKIPPED_RESPONSE_HEADERS.contains(name)) {
                Internal.instance.addLenient(headersBuilder, name, value);
            }
        }
        if (statusLine == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        return new Response.Builder().protocol(protocol).code(statusLine.code).message(statusLine.message).headers(headersBuilder.build());
    }
    
    @Override
    public ResponseBody openResponseBody(final Response response) throws IOException {
        this.streamAllocation.eventListener.responseBodyStart(this.streamAllocation.call);
        final String contentType = response.header("Content-Type");
        final long contentLength = HttpHeaders.contentLength(response);
        final Source source = new StreamFinishingSource(this.stream.getSource());
        return new RealResponseBody(contentType, contentLength, Okio.buffer(source));
    }
    
    @Override
    public void cancel() {
        if (this.stream != null) {
            this.stream.closeLater(ErrorCode.CANCEL);
        }
    }
    
    static {
        HTTP_2_SKIPPED_REQUEST_HEADERS = Util.immutableList("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");
        HTTP_2_SKIPPED_RESPONSE_HEADERS = Util.immutableList("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");
    }
    
    class StreamFinishingSource extends ForwardingSource
    {
        boolean completed;
        long bytesRead;
        
        StreamFinishingSource(final Source delegate) {
            super(delegate);
            this.completed = false;
            this.bytesRead = 0L;
        }
        
        @Override
        public long read(final Buffer sink, final long byteCount) throws IOException {
            try {
                final long read = this.delegate().read(sink, byteCount);
                if (read > 0L) {
                    this.bytesRead += read;
                }
                return read;
            }
            catch (final IOException e) {
                this.endOfInput(e);
                throw e;
            }
        }
        
        @Override
        public void close() throws IOException {
            super.close();
            this.endOfInput(null);
        }
        
        private void endOfInput(final IOException e) {
            if (this.completed) {
                return;
            }
            this.completed = true;
            Http2Codec.this.streamAllocation.streamFinished(false, Http2Codec.this, this.bytesRead, e);
        }
    }
}
