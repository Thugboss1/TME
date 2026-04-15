// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.util;

import java.util.Arrays;
import java.io.Reader;
import java.io.InputStream;
import com.google.gson.JsonParser;
import java.io.InputStreamReader;
import java.util.zip.InflaterInputStream;
import java.util.zip.GZIPInputStream;
import org.apache.commons.io.input.BoundedInputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import com.google.common.net.MediaType;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import com.google.gson.JsonElement;
import java.net.URL;

public class Net
{
    private static final String ENCODING_GZIP = "gzip";
    private static final String ENCODING_DEFLATE = "deflate";
    private static final String ACCEPT_ENCODINGS;
    
    public static JsonElement readJson(final URL url, final int maxLength) throws IOException {
        return readJson(url, Minecraft.func_71410_x().func_110437_J(), maxLength);
    }
    
    public static JsonElement readJson(final URL url, final Proxy proxy, final long maxContentLength) throws IOException {
        final HttpURLConnection conn = (HttpURLConnection)url.openConnection(proxy);
        conn.setRequestProperty("Accept-Encoding", Net.ACCEPT_ENCODINGS);
        conn.connect();
        if (conn.getResponseCode() < 300 || conn.getResponseCode() <= 399) {}
        if (conn.getContentLengthLong() > maxContentLength) {
            throw new IOException("Content length over limit: content-length = " + conn.getContentLengthLong() + ", maxContentLength = " + maxContentLength);
        }
        if (conn.getResponseCode() != 200) {
            throw new IOException(conn.getResponseMessage());
        }
        final String contentType = conn.getContentType();
        if (contentType == null) {
            throw new IOException("content-type is null");
        }
        final MediaType mediaType = MediaType.parse(contentType);
        Charset defaultCharset;
        if (mediaType.is(MediaType.ANY_TEXT_TYPE)) {
            defaultCharset = StandardCharsets.ISO_8859_1;
        }
        else {
            defaultCharset = StandardCharsets.UTF_8;
        }
        final Charset charset = (Charset)mediaType.charset().or((Object)defaultCharset);
        final String encoding = conn.getContentEncoding();
        try (final InputStream bounded = (InputStream)new BoundedInputStream(conn.getInputStream(), maxContentLength)) {
            InputStream input;
            if ("gzip".equalsIgnoreCase(encoding)) {
                input = new GZIPInputStream(bounded);
            }
            else if ("deflate".equalsIgnoreCase(encoding)) {
                input = new InflaterInputStream(bounded);
            }
            else {
                input = bounded;
            }
            try (final Reader reader = new InputStreamReader(input, charset)) {
                return new JsonParser().parse(reader);
            }
        }
    }
    
    static {
        ACCEPT_ENCODINGS = String.join(",", Arrays.asList("gzip", "deflate"));
    }
}
