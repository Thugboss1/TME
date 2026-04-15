// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.okhttp3.internal.platform;

import com.zeitheron.hammercore.lib.okhttp3.OkHttpClient;
import com.zeitheron.hammercore.lib.okhttp3.internal.tls.BasicTrustRootIndex;
import com.zeitheron.hammercore.lib.okhttp3.internal.tls.TrustRootIndex;
import java.security.NoSuchAlgorithmException;
import javax.net.ssl.SSLContext;
import java.lang.reflect.Field;
import com.zeitheron.hammercore.lib.okio.Buffer;
import java.security.Security;
import com.zeitheron.hammercore.lib.okhttp3.internal.tls.BasicCertificateChainCleaner;
import com.zeitheron.hammercore.lib.okhttp3.internal.tls.CertificateChainCleaner;
import java.util.ArrayList;
import java.util.logging.Level;
import java.io.IOException;
import java.net.SocketAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import com.zeitheron.hammercore.lib.okhttp3.Protocol;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.annotation.Nullable;
import javax.net.ssl.X509TrustManager;
import javax.net.ssl.SSLSocketFactory;
import java.util.logging.Logger;

public class Platform
{
    private static final Platform PLATFORM;
    public static final int INFO = 4;
    public static final int WARN = 5;
    private static final Logger logger;
    
    public static Platform get() {
        return Platform.PLATFORM;
    }
    
    public String getPrefix() {
        return "OkHttp";
    }
    
    @Nullable
    protected X509TrustManager trustManager(final SSLSocketFactory sslSocketFactory) {
        try {
            final Class<?> sslContextClass = Class.forName("sun.security.ssl.SSLContextImpl");
            final Object context = readFieldOrNull(sslSocketFactory, sslContextClass, "context");
            if (context == null) {
                return null;
            }
            return readFieldOrNull(context, X509TrustManager.class, "trustManager");
        }
        catch (final ClassNotFoundException e) {
            return null;
        }
    }
    
    public void configureTlsExtensions(final SSLSocket sslSocket, @Nullable final String hostname, final List<Protocol> protocols) {
    }
    
    public void afterHandshake(final SSLSocket sslSocket) {
    }
    
    @Nullable
    public String getSelectedProtocol(final SSLSocket socket) {
        return null;
    }
    
    public void connectSocket(final Socket socket, final InetSocketAddress address, final int connectTimeout) throws IOException {
        socket.connect(address, connectTimeout);
    }
    
    public void log(final int level, final String message, @Nullable final Throwable t) {
        final Level logLevel = (level == 5) ? Level.WARNING : Level.INFO;
        Platform.logger.log(logLevel, message, t);
    }
    
    public boolean isCleartextTrafficPermitted(final String hostname) {
        return true;
    }
    
    public Object getStackTraceForCloseable(final String closer) {
        if (Platform.logger.isLoggable(Level.FINE)) {
            return new Throwable(closer);
        }
        return null;
    }
    
    public void logCloseableLeak(String message, final Object stackTrace) {
        if (stackTrace == null) {
            message += " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        this.log(5, message, (Throwable)stackTrace);
    }
    
    public static List<String> alpnProtocolNames(final List<Protocol> protocols) {
        final List<String> names = new ArrayList<String>(protocols.size());
        for (int i = 0, size = protocols.size(); i < size; ++i) {
            final Protocol protocol = protocols.get(i);
            if (protocol != Protocol.HTTP_1_0) {
                names.add(protocol.toString());
            }
        }
        return names;
    }
    
    public CertificateChainCleaner buildCertificateChainCleaner(final X509TrustManager trustManager) {
        return new BasicCertificateChainCleaner(this.buildTrustRootIndex(trustManager));
    }
    
    public CertificateChainCleaner buildCertificateChainCleaner(final SSLSocketFactory sslSocketFactory) {
        final X509TrustManager trustManager = this.trustManager(sslSocketFactory);
        if (trustManager == null) {
            throw new IllegalStateException("Unable to extract the trust manager on " + get() + ", sslSocketFactory is " + sslSocketFactory.getClass());
        }
        return this.buildCertificateChainCleaner(trustManager);
    }
    
    public static boolean isConscryptPreferred() {
        if ("conscrypt".equals(System.getProperty("okhttp.platform"))) {
            return true;
        }
        final String preferredProvider = Security.getProviders()[0].getName();
        return "Conscrypt".equals(preferredProvider);
    }
    
    private static Platform findPlatform() {
        final Platform jdk9 = Jdk9Platform.buildIfSupported();
        if (jdk9 != null) {
            return jdk9;
        }
        final Platform jdkWithJettyBoot = JdkWithJettyBootPlatform.buildIfSupported();
        if (jdkWithJettyBoot != null) {
            return jdkWithJettyBoot;
        }
        return new Platform();
    }
    
    static byte[] concatLengthPrefixed(final List<Protocol> protocols) {
        final Buffer result = new Buffer();
        for (int i = 0, size = protocols.size(); i < size; ++i) {
            final Protocol protocol = protocols.get(i);
            if (protocol != Protocol.HTTP_1_0) {
                result.writeByte(protocol.toString().length());
                result.writeUtf8(protocol.toString());
            }
        }
        return result.readByteArray();
    }
    
    @Nullable
    static <T> T readFieldOrNull(final Object instance, final Class<T> fieldType, final String fieldName) {
        for (Class<?> c = instance.getClass(); c != Object.class; c = c.getSuperclass()) {
            try {
                final Field field = c.getDeclaredField(fieldName);
                field.setAccessible(true);
                final Object value = field.get(instance);
                if (value == null || !fieldType.isInstance(value)) {
                    return null;
                }
                return fieldType.cast(value);
            }
            catch (final NoSuchFieldException ex) {}
            catch (final IllegalAccessException e) {
                throw new AssertionError();
            }
        }
        if (!fieldName.equals("delegate")) {
            final Object delegate = readFieldOrNull(instance, Object.class, "delegate");
            if (delegate != null) {
                return (T)readFieldOrNull(delegate, (Class<Object>)fieldType, fieldName);
            }
        }
        return null;
    }
    
    public SSLContext getSSLContext() {
        final String jvmVersion = System.getProperty("java.specification.version");
        if ("1.7".equals(jvmVersion)) {
            try {
                return SSLContext.getInstance("TLSv1.2");
            }
            catch (final NoSuchAlgorithmException ex) {}
        }
        try {
            return SSLContext.getInstance("TLS");
        }
        catch (final NoSuchAlgorithmException e) {
            throw new IllegalStateException("No TLS provider", e);
        }
    }
    
    public TrustRootIndex buildTrustRootIndex(final X509TrustManager trustManager) {
        return new BasicTrustRootIndex(trustManager.getAcceptedIssuers());
    }
    
    public void configureSslSocketFactory(final SSLSocketFactory socketFactory) {
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName();
    }
    
    static {
        PLATFORM = findPlatform();
        logger = Logger.getLogger(OkHttpClient.class.getName());
    }
}
