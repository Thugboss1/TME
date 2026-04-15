// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.io.socket.parseqs;

import java.util.HashMap;
import java.util.Iterator;
import com.zeitheron.hammercore.lib.io.socket.global.Global;
import java.util.Map;

public class ParseQS
{
    private ParseQS() {
    }
    
    public static String encode(final Map<String, String> obj) {
        final StringBuilder str = new StringBuilder();
        for (final Map.Entry<String, String> entry : obj.entrySet()) {
            if (str.length() > 0) {
                str.append("&");
            }
            str.append(Global.encodeURIComponent(entry.getKey())).append("=").append(Global.encodeURIComponent(entry.getValue()));
        }
        return str.toString();
    }
    
    public static Map<String, String> decode(final String qs) {
        final Map<String, String> qry = new HashMap<String, String>();
        final String[] split;
        final String[] pairs = split = qs.split("&");
        for (final String _pair : split) {
            final String[] pair = _pair.split("=");
            qry.put(Global.decodeURIComponent(pair[0]), (pair.length > 1) ? Global.decodeURIComponent(pair[1]) : "");
        }
        return qry;
    }
}
