// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import java.net.URLDecoder;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

public final class TextCoding
{
    private TextCoding() {
    }
    
    public static String urlEncode(final String text) {
        String str = null;
        try {
            str = URLEncoder.encode(text, "UTF-8");
        }
        catch (final UnsupportedEncodingException ex) {}
        return str;
    }
    
    public static String urlDecode(final String text) {
        String str = null;
        try {
            str = URLDecoder.decode(text, "UTF-8");
        }
        catch (final UnsupportedEncodingException ex) {}
        return str;
    }
}
