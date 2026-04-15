// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.io.socket.global;

import java.net.URLDecoder;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

public class Global
{
    private Global() {
    }
    
    public static String encodeURIComponent(final String str) {
        try {
            return URLEncoder.encode(str, "UTF-8").replace("+", "%20").replace("%21", "!").replace("%27", "'").replace("%28", "(").replace("%29", ")").replace("%7E", "~");
        }
        catch (final UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static String decodeURIComponent(final String str) {
        try {
            return URLDecoder.decode(str, "UTF-8");
        }
        catch (final UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }
}
