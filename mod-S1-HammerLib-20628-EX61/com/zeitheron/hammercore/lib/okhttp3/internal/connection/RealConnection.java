// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.okhttp3.internal.connection;

import com.zeitheron.hammercore.lib.okhttp3.internal.http2.ErrorCode;
import com.zeitheron.hammercore.lib.okhttp3.internal.http2.Http2Stream;
import java.net.SocketTimeoutException;
import com.zeitheron.hammercore.lib.okhttp3.internal.ws.RealWebSocket;
import java.net.SocketException;
import com.zeitheron.hammercore.lib.okhttp3.internal.http2.Http2Codec;
import com.zeitheron.hammercore.lib.okhttp3.internal.http.HttpCodec;
import com.zeitheron.hammercore.lib.okhttp3.Interceptor;
import com.zeitheron.hammercore.lib.okhttp3.internal.Internal;
import javax.annotation.Nullable;
import com.zeitheron.hammercore.lib.okhttp3.RequestBody;
import com.zeitheron.hammercore.lib.okio.Source;
import com.zeitheron.hammercore.lib.okhttp3.Response;
import com.zeitheron.hammercore.lib.okhttp3.internal.http.HttpHeaders;
import java.util.concurrent.TimeUnit;
import com.zeitheron.hammercore.lib.okhttp3.OkHttpClient;
import com.zeitheron.hammercore.lib.okhttp3.internal.http1.Http1Codec;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.SSLPeerUnverifiedException;
import com.zeitheron.hammercore.lib.okhttp3.internal.tls.OkHostnameVerifier;
import java.security.cert.Certificate;
import com.zeitheron.hammercore.lib.okhttp3.CertificatePinner;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLSocket;
import com.zeitheron.hammercore.lib.okhttp3.Address;
import com.zeitheron.hammercore.lib.okio.Okio;
import java.net.ConnectException;
import java.net.Proxy;
import com.zeitheron.hammercore.lib.okhttp3.HttpUrl;
import com.zeitheron.hammercore.lib.okhttp3.Request;
import java.net.ProtocolException;
import com.zeitheron.hammercore.lib.okhttp3.internal.Util;
import com.zeitheron.hammercore.lib.okhttp3.internal.platform.Platform;
import java.io.IOException;
import java.net.UnknownServiceException;
import com.zeitheron.hammercore.lib.okhttp3.ConnectionSpec;
import com.zeitheron.hammercore.lib.okhttp3.EventListener;
import com.zeitheron.hammercore.lib.okhttp3.Call;
import java.util.ArrayList;
import java.lang.ref.Reference;
import java.util.List;
import com.zeitheron.hammercore.lib.okio.BufferedSink;
import com.zeitheron.hammercore.lib.okio.BufferedSource;
import com.zeitheron.hammercore.lib.okhttp3.Protocol;
import com.zeitheron.hammercore.lib.okhttp3.Handshake;
import java.net.Socket;
import com.zeitheron.hammercore.lib.okhttp3.Route;
import com.zeitheron.hammercore.lib.okhttp3.ConnectionPool;
import com.zeitheron.hammercore.lib.okhttp3.Connection;
import com.zeitheron.hammercore.lib.okhttp3.internal.http2.Http2Connection;

public final class RealConnection extends Http2Connection.Listener implements Connection
{
    private static final String NPE_THROW_WITH_NULL = "throw with null exception";
    private static final int MAX_TUNNEL_ATTEMPTS = 21;
    private final ConnectionPool connectionPool;
    private final Route route;
    private Socket rawSocket;
    private Socket socket;
    private Handshake handshake;
    private Protocol protocol;
    private Http2Connection http2Connection;
    private BufferedSource source;
    private BufferedSink sink;
    public boolean noNewStreams;
    public int successCount;
    public int allocationLimit;
    public final List<Reference<StreamAllocation>> allocations;
    public long idleAtNanos;
    
    public RealConnection(final ConnectionPool connectionPool, final Route route) {
        this.allocationLimit = 1;
        this.allocations = new ArrayList<Reference<StreamAllocation>>();
        this.idleAtNanos = Long.MAX_VALUE;
        this.connectionPool = connectionPool;
        this.route = route;
    }
    
    public static RealConnection testConnection(final ConnectionPool connectionPool, final Route route, final Socket socket, final long idleAtNanos) {
        final RealConnection result = new RealConnection(connectionPool, route);
        result.socket = socket;
        result.idleAtNanos = idleAtNanos;
        return result;
    }
    
    public void connect(final int connectTimeout, final int readTimeout, final int writeTimeout, final int pingIntervalMillis, final boolean connectionRetryEnabled, final Call call, final EventListener eventListener) {
        if (this.protocol != null) {
            throw new IllegalStateException("already connected");
        }
        RouteException routeException = null;
        final List<ConnectionSpec> connectionSpecs = this.route.address().connectionSpecs();
        final ConnectionSpecSelector connectionSpecSelector = new ConnectionSpecSelector(connectionSpecs);
        if (this.route.address().sslSocketFactory() == null) {
            if (!connectionSpecs.contains(ConnectionSpec.CLEARTEXT)) {
                throw new RouteException(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            final String host = this.route.address().url().host();
            if (!Platform.get().isCleartextTrafficPermitted(host)) {
                throw new RouteException(new UnknownServiceException("CLEARTEXT communication to " + host + " not permitted by network security policy"));
            }
        }
        else if (this.route.address().protocols().contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
            throw new RouteException(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
    Label_0396:
        while (true) {
            try {
                if (this.route.requiresTunnel()) {
                    this.connectTunnel(connectTimeout, readTimeout, writeTimeout, call, eventListener);
                    if (this.rawSocket == null) {
                        break Label_0396;
                    }
                }
                else {
                    this.connectSocket(connectTimeout, readTimeout, call, eventListener);
                }
                this.establishProtocol(connectionSpecSelector, pingIntervalMillis, call, eventListener);
                eventListener.connectEnd(call, this.route.socketAddress(), this.route.proxy(), this.protocol);
            }
            catch (final IOException e) {
                Util.closeQuietly(this.socket);
                Util.closeQuietly(this.rawSocket);
                this.socket = null;
                this.rawSocket = null;
                this.source = null;
                this.sink = null;
                this.handshake = null;
                this.protocol = null;
                this.http2Connection = null;
                eventListener.connectFailed(call, this.route.socketAddress(), this.route.proxy(), null, e);
                if (routeException == null) {
                    routeException = new RouteException(e);
                }
                else {
                    routeException.addConnectException(e);
                }
                if (!connectionRetryEnabled || !connectionSpecSelector.connectionFailed(e)) {
                    throw routeException;
                }
                continue;
            }
            break;
        }
        if (this.route.requiresTunnel() && this.rawSocket == null) {
            final ProtocolException exception = new ProtocolException("Too many tunnel connections attempted: 21");
            throw new RouteException(exception);
        }
        if (this.http2Connection != null) {
            synchronized (this.connectionPool) {
                this.allocationLimit = this.http2Connection.maxConcurrentStreams();
            }
        }
    }
    
    private void connectTunnel(final int connectTimeout, final int readTimeout, final int writeTimeout, final Call call, final EventListener eventListener) throws IOException {
        Request tunnelRequest = this.createTunnelRequest();
        final HttpUrl url = tunnelRequest.url();
        for (int i = 0; i < 21; ++i) {
            this.connectSocket(connectTimeout, readTimeout, call, eventListener);
            tunnelRequest = this.createTunnel(readTimeout, writeTimeout, tunnelRequest, url);
            if (tunnelRequest == null) {
                break;
            }
            Util.closeQuietly(this.rawSocket);
            this.rawSocket = null;
            this.sink = null;
            this.source = null;
            eventListener.connectEnd(call, this.route.socketAddress(), this.route.proxy(), null);
        }
    }
    
    private void connectSocket(final int connectTimeout, final int readTimeout, final Call call, final EventListener eventListener) throws IOException {
        final Proxy proxy = this.route.proxy();
        final Address address = this.route.address();
        this.rawSocket = ((proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.HTTP) ? address.socketFactory().createSocket() : new Socket(proxy));
        eventListener.connectStart(call, this.route.socketAddress(), proxy);
        this.rawSocket.setSoTimeout(readTimeout);
        try {
            Platform.get().connectSocket(this.rawSocket, this.route.socketAddress(), connectTimeout);
        }
        catch (final ConnectException e) {
            final ConnectException ce = new ConnectException("Failed to connect to " + this.route.socketAddress());
            ce.initCause(e);
            throw ce;
        }
        try {
            this.source = Okio.buffer(Okio.source(this.rawSocket));
            this.sink = Okio.buffer(Okio.sink(this.rawSocket));
        }
        catch (final NullPointerException npe) {
            if ("throw with null exception".equals(npe.getMessage())) {
                throw new IOException(npe);
            }
        }
    }
    
    private void establishProtocol(final ConnectionSpecSelector connectionSpecSelector, final int pingIntervalMillis, final Call call, final EventListener eventListener) throws IOException {
        if (this.route.address().sslSocketFactory() != null) {
            eventListener.secureConnectStart(call);
            this.connectTls(connectionSpecSelector);
            eventListener.secureConnectEnd(call, this.handshake);
            if (this.protocol == Protocol.HTTP_2) {
                this.startHttp2(pingIntervalMillis);
            }
            return;
        }
        if (this.route.address().protocols().contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
            this.socket = this.rawSocket;
            this.protocol = Protocol.H2_PRIOR_KNOWLEDGE;
            this.startHttp2(pingIntervalMillis);
            return;
        }
        this.socket = this.rawSocket;
        this.protocol = Protocol.HTTP_1_1;
    }
    
    private void startHttp2(final int pingIntervalMillis) throws IOException {
        this.socket.setSoTimeout(0);
        (this.http2Connection = new Http2Connection.Builder(true).socket(this.socket, this.route.address().url().host(), this.source, this.sink).listener(this).pingIntervalMillis(pingIntervalMillis).build()).start();
    }
    
    private void connectTls(final ConnectionSpecSelector connectionSpecSelector) throws IOException {
        final Address address = this.route.address();
        final SSLSocketFactory sslSocketFactory = address.sslSocketFactory();
        boolean success = false;
        SSLSocket sslSocket = null;
        try {
            sslSocket = (SSLSocket)sslSocketFactory.createSocket(this.rawSocket, address.url().host(), address.url().port(), true);
            final ConnectionSpec connectionSpec = connectionSpecSelector.configureSecureSocket(sslSocket);
            if (connectionSpec.supportsTlsExtensions()) {
                Platform.get().configureTlsExtensions(sslSocket, address.url().host(), address.protocols());
            }
            sslSocket.startHandshake();
            final SSLSession sslSocketSession = sslSocket.getSession();
            final Handshake unverifiedHandshake = Handshake.get(sslSocketSession);
            if (!address.hostnameVerifier().verify(address.url().host(), sslSocketSession)) {
                final X509Certificate cert = unverifiedHandshake.peerCertificates().get(0);
                throw new SSLPeerUnverifiedException("Hostname " + address.url().host() + " not verified:\n    certificate: " + CertificatePinner.pin(cert) + "\n    DN: " + cert.getSubjectDN().getName() + "\n    subjectAltNames: " + OkHostnameVerifier.allSubjectAltNames(cert));
            }
            address.certificatePinner().check(address.url().host(), unverifiedHandshake.peerCertificates());
            final String maybeProtocol = connectionSpec.supportsTlsExtensions() ? Platform.get().getSelectedProtocol(sslSocket) : null;
            this.socket = sslSocket;
            this.source = Okio.buffer(Okio.source(this.socket));
            this.sink = Okio.buffer(Okio.sink(this.socket));
            this.handshake = unverifiedHandshake;
            this.protocol = ((maybeProtocol != null) ? Protocol.get(maybeProtocol) : Protocol.HTTP_1_1);
            success = true;
        }
        catch (final AssertionError e) {
            if (Util.isAndroidGetsocknameError(e)) {
                throw new IOException(e);
            }
            throw e;
        }
        finally {
            if (sslSocket != null) {
                Platform.get().afterHandshake(sslSocket);
            }
            if (!success) {
                Util.closeQuietly(sslSocket);
            }
        }
    }
    
    private Request createTunnel(final int readTimeout, final int writeTimeout, Request tunnelRequest, final HttpUrl url) throws IOException {
        final String requestLine = "CONNECT " + Util.hostHeader(url, true) + " HTTP/1.1";
        while (true) {
            final Http1Codec tunnelConnection = new Http1Codec(null, null, this.source, this.sink);
            this.source.timeout().timeout(readTimeout, TimeUnit.MILLISECONDS);
            this.sink.timeout().timeout(writeTimeout, TimeUnit.MILLISECONDS);
            tunnelConnection.writeRequest(tunnelRequest.headers(), requestLine);
            tunnelConnection.finishRequest();
            final Response response = tunnelConnection.readResponseHeaders(false).request(tunnelRequest).build();
            long contentLength = HttpHeaders.contentLength(response);
            if (contentLength == -1L) {
                contentLength = 0L;
            }
            final Source body = tunnelConnection.newFixedLengthSource(contentLength);
            Util.skipAll(body, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
            body.close();
            switch (response.code()) {
                case 200: {
                    if (!this.source.buffer().exhausted() || !this.sink.buffer().exhausted()) {
                        throw new IOException("TLS tunnel buffered too many bytes!");
                    }
                    return null;
                }
                case 407: {
                    tunnelRequest = this.route.address().proxyAuthenticator().authenticate(this.route, response);
                    if (tunnelRequest == null) {
                        throw new IOException("Failed to authenticate with proxy");
                    }
                    if ("close".equalsIgnoreCase(response.header("Connection"))) {
                        return tunnelRequest;
                    }
                    continue;
                }
                default: {
                    throw new IOException("Unexpected response code for CONNECT: " + response.code());
                }
            }
        }
    }
    
    private Request createTunnelRequest() throws IOException {
        final Request proxyConnectRequest = new Request.Builder().url(this.route.address().url()).method("CONNECT", null).header("Host", Util.hostHeader(this.route.address().url(), true)).header("Proxy-Connection", "Keep-Alive").header("User-Agent", "Java").build();
        final Response fakeAuthChallengeResponse = new Response.Builder().request(proxyConnectRequest).protocol(Protocol.HTTP_1_1).code(407).message("Preemptive Authenticate").body(Util.EMPTY_RESPONSE).sentRequestAtMillis(-1L).receivedResponseAtMillis(-1L).header("Proxy-Authenticate", "OkHttp-Preemptive").build();
        final Request authenticatedRequest = this.route.address().proxyAuthenticator().authenticate(this.route, fakeAuthChallengeResponse);
        return (authenticatedRequest != null) ? authenticatedRequest : proxyConnectRequest;
    }
    
    public boolean isEligible(final Address address, @Nullable final Route route) {
        if (this.allocations.size() >= this.allocationLimit || this.noNewStreams) {
            return false;
        }
        if (!Internal.instance.equalsNonHost(this.route.address(), address)) {
            return false;
        }
        if (address.url().host().equals(this.route().address().url().host())) {
            return true;
        }
        if (this.http2Connection == null) {
            return false;
        }
        if (route == null) {
            return false;
        }
        if (route.proxy().type() != Proxy.Type.DIRECT) {
            return false;
        }
        if (this.route.proxy().type() != Proxy.Type.DIRECT) {
            return false;
        }
        if (!this.route.socketAddress().equals(route.socketAddress())) {
            return false;
        }
        if (route.address().hostnameVerifier() != OkHostnameVerifier.INSTANCE) {
            return false;
        }
        if (!this.supportsUrl(address.url())) {
            return false;
        }
        try {
            address.certificatePinner().check(address.url().host(), this.handshake().peerCertificates());
        }
        catch (final SSLPeerUnverifiedException e) {
            return false;
        }
        return true;
    }
    
    public boolean supportsUrl(final HttpUrl url) {
        return url.port() == this.route.address().url().port() && (url.host().equals(this.route.address().url().host()) || (this.handshake != null && OkHostnameVerifier.INSTANCE.verify(url.host(), this.handshake.peerCertificates().get(0))));
    }
    
    public HttpCodec newCodec(final OkHttpClient client, final Interceptor.Chain chain, final StreamAllocation streamAllocation) throws SocketException {
        if (this.http2Connection != null) {
            return new Http2Codec(client, chain, streamAllocation, this.http2Connection);
        }
        this.socket.setSoTimeout(chain.readTimeoutMillis());
        this.source.timeout().timeout(chain.readTimeoutMillis(), TimeUnit.MILLISECONDS);
        this.sink.timeout().timeout(chain.writeTimeoutMillis(), TimeUnit.MILLISECONDS);
        return new Http1Codec(client, streamAllocation, this.source, this.sink);
    }
    
    public RealWebSocket.Streams newWebSocketStreams(final StreamAllocation streamAllocation) {
        return new RealWebSocket.Streams(true, this.source, this.sink) {
            @Override
            public void close() throws IOException {
                streamAllocation.streamFinished(true, streamAllocation.codec(), -1L, null);
            }
        };
    }
    
    @Override
    public Route route() {
        return this.route;
    }
    
    public void cancel() {
        Util.closeQuietly(this.rawSocket);
    }
    
    @Override
    public Socket socket() {
        return this.socket;
    }
    
    public boolean isHealthy(final boolean doExtensiveChecks) {
        if (this.socket.isClosed() || this.socket.isInputShutdown() || this.socket.isOutputShutdown()) {
            return false;
        }
        if (this.http2Connection != null) {
            return !this.http2Connection.isShutdown();
        }
        if (doExtensiveChecks) {
            try {
                final int readTimeout = this.socket.getSoTimeout();
                try {
                    this.socket.setSoTimeout(1);
                    return !this.source.exhausted();
                }
                finally {
                    this.socket.setSoTimeout(readTimeout);
                }
            }
            catch (final SocketTimeoutException ex) {}
            catch (final IOException e) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public void onStream(final Http2Stream stream) throws IOException {
        stream.close(ErrorCode.REFUSED_STREAM);
    }
    
    @Override
    public void onSettings(final Http2Connection connection) {
        synchronized (this.connectionPool) {
            this.allocationLimit = connection.maxConcurrentStreams();
        }
    }
    
    @Override
    public Handshake handshake() {
        return this.handshake;
    }
    
    public boolean isMultiplexed() {
        return this.http2Connection != null;
    }
    
    @Override
    public Protocol protocol() {
        return this.protocol;
    }
    
    @Override
    public String toString() {
        return "Connection{" + this.route.address().url().host() + ":" + this.route.address().url().port() + ", proxy=" + this.route.proxy() + " hostAddress=" + this.route.socketAddress() + " cipherSuite=" + ((this.handshake != null) ? this.handshake.cipherSuite() : "none") + " protocol=" + this.protocol + '}';
    }
}
