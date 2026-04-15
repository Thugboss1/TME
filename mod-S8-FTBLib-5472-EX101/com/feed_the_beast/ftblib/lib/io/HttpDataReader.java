// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.io;

import java.io.OutputStreamWriter;
import com.feed_the_beast.ftblib.lib.util.StringJoiner;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.Reader;
import com.feed_the_beast.ftblib.lib.util.JsonUtils;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import com.google.gson.JsonElement;
import java.util.List;
import java.io.InputStream;
import java.io.OutputStream;
import javax.net.ssl.KeyManager;
import java.security.SecureRandom;
import javax.net.ssl.SSLContext;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;
import javax.net.ssl.TrustManager;
import javax.net.ssl.HttpsURLConnection;
import java.net.HttpURLConnection;
import javax.annotation.Nullable;
import java.net.Proxy;
import java.net.URL;

public class HttpDataReader extends DataReader
{
    public final URL url;
    public final RequestMethod requestMethod;
    public final String contentType;
    public final HttpDataOutput data;
    public final Proxy proxy;
    
    HttpDataReader(final URL u, final RequestMethod r, final String c, @Nullable final HttpDataOutput d, final Proxy p) {
        this.url = u;
        this.requestMethod = r;
        this.contentType = c;
        this.data = d;
        this.proxy = p;
    }
    
    @Override
    public String toString() {
        return this.url.toString();
    }
    
    private HttpURLConnection getConnection() throws Exception {
        final HttpURLConnection connection = (HttpURLConnection)this.url.openConnection(this.proxy);
        if (connection instanceof HttpsURLConnection) {
            try {
                final TrustManager[] trustAllCerts = { new X509TrustManager() {
                        @Override
                        public X509Certificate[] getAcceptedIssuers() {
                            return null;
                        }
                        
                        @Override
                        public void checkClientTrusted(final X509Certificate[] certs, final String authType) {
                        }
                        
                        @Override
                        public void checkServerTrusted(final X509Certificate[] certs, final String authType) {
                        }
                    } };
                final SSLContext sc = SSLContext.getInstance("SSL");
                sc.init(null, trustAllCerts, new SecureRandom());
                ((HttpsURLConnection)connection).setSSLSocketFactory(sc.getSocketFactory());
            }
            catch (final Exception ex) {}
        }
        connection.setRequestMethod(this.requestMethod.name());
        connection.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows; U; Windows NT 6.0; en-GB; rv:1.9.0.3) Gecko/2008092417 Firefox/3.0.3");
        if (!this.contentType.isEmpty()) {
            connection.setRequestProperty("Content-Type", this.contentType);
        }
        connection.setDoInput(true);
        if (this.data != null) {
            connection.setDoOutput(true);
            final OutputStream os = connection.getOutputStream();
            this.data.writeData(os);
            os.flush();
            os.close();
        }
        final int responseCode = connection.getResponseCode();
        if (responseCode / 100 != 2) {
            throw new ConnectionNotOKException(responseCode);
        }
        return connection;
    }
    
    @Override
    public String string(final int bufferSize) throws Exception {
        final HttpURLConnection connection = this.getConnection();
        try (final InputStream stream = connection.getInputStream()) {
            return DataReader.readStringFromStream(stream, bufferSize);
        }
        finally {
            connection.disconnect();
        }
    }
    
    @Override
    public List<String> stringList() throws Exception {
        final HttpURLConnection connection = this.getConnection();
        try (final InputStream stream = connection.getInputStream()) {
            return DataReader.readStringListFromStream(stream);
        }
        finally {
            connection.disconnect();
        }
    }
    
    @Override
    public JsonElement json() throws Exception {
        final HttpURLConnection connection = this.getConnection();
        try (final InputStream stream = connection.getInputStream()) {
            return JsonUtils.parse(new InputStreamReader(stream, StandardCharsets.UTF_8));
        }
        finally {
            connection.disconnect();
        }
    }
    
    @Override
    public BufferedImage image() throws Exception {
        final HttpURLConnection connection = this.getConnection();
        try (final InputStream stream = connection.getInputStream()) {
            return ImageIO.read(stream);
        }
        finally {
            connection.disconnect();
        }
    }
    
    public static class ConnectionNotOKException extends IllegalStateException
    {
        private final int responseCode;
        
        public ConnectionNotOKException(final int code) {
            super("Connection not OK! Response code: " + code);
            this.responseCode = code;
        }
        
        public int getResponseCode() {
            return this.responseCode;
        }
    }
    
    public interface HttpDataOutput
    {
        void writeData(final OutputStream p0) throws Exception;
        
        public static class StringOutput implements HttpDataOutput
        {
            private final String string;
            
            public StringOutput(final String text) {
                this.string = text;
            }
            
            public StringOutput(final Iterable<String> text) {
                this(StringJoiner.with('\n').join(text));
            }
            
            @Override
            public void writeData(final OutputStream output) throws Exception {
                new OutputStreamWriter(output).write(this.string);
            }
        }
    }
}
