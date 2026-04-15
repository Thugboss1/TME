// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.io.socket.client;

import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URI;
import java.net.URL;
import java.util.regex.Pattern;

public class Url
{
    private static Pattern PATTERN_HTTP;
    private static Pattern PATTERN_HTTPS;
    
    private Url() {
    }
    
    public static URL parse(final String uri) throws URISyntaxException {
        return parse(new URI(uri));
    }
    
    public static URL parse(final URI uri) {
        String protocol = uri.getScheme();
        if (protocol == null || !protocol.matches("^https?|wss?$")) {
            protocol = "https";
        }
        int port = uri.getPort();
        if (port == -1) {
            if (Url.PATTERN_HTTP.matcher(protocol).matches()) {
                port = 80;
            }
            else if (Url.PATTERN_HTTPS.matcher(protocol).matches()) {
                port = 443;
            }
        }
        String path = uri.getRawPath();
        if (path == null || path.length() == 0) {
            path = "/";
        }
        final String userInfo = uri.getRawUserInfo();
        final String query = uri.getRawQuery();
        final String fragment = uri.getRawFragment();
        try {
            return new URL(protocol + "://" + ((userInfo != null) ? (userInfo + "@") : "") + uri.getHost() + ((port != -1) ? (":" + port) : "") + path + ((query != null) ? ("?" + query) : "") + ((fragment != null) ? ("#" + fragment) : ""));
        }
        catch (final MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static String extractId(final String url) throws MalformedURLException {
        return extractId(new URL(url));
    }
    
    public static String extractId(final URL url) {
        final String protocol = url.getProtocol();
        int port = url.getPort();
        if (port == -1) {
            if (Url.PATTERN_HTTP.matcher(protocol).matches()) {
                port = 80;
            }
            else if (Url.PATTERN_HTTPS.matcher(protocol).matches()) {
                port = 443;
            }
        }
        return protocol + "://" + url.getHost() + ":" + port;
    }
    
    static {
        Url.PATTERN_HTTP = Pattern.compile("^http|ws$");
        Url.PATTERN_HTTPS = Pattern.compile("^(http|ws)s$");
    }
}
