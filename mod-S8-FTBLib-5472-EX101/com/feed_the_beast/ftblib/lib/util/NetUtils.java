// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.util;

import java.io.OutputStream;
import java.io.InputStream;
import java.net.URI;
import com.feed_the_beast.ftblib.lib.io.DataReader;
import java.net.URL;
import java.net.Proxy;
import java.net.InetAddress;

public class NetUtils
{
    public static String getHostAddress() {
        try {
            return StringUtils.emptyIfNull(InetAddress.getLocalHost().getHostAddress());
        }
        catch (final Exception e) {
            return "";
        }
    }
    
    public static String getPublicAddress(final Proxy proxy) {
        try {
            return DataReader.get(new URL("https://api.ipify.org"), "text/plain; charset=utf-8", proxy).safeString();
        }
        catch (final Exception e) {
            return "";
        }
    }
    
    public static boolean openURI(final URI uri) throws Exception {
        final Class<?> oclass = Class.forName("java.awt.Desktop");
        final Object object = oclass.getMethod("getDesktop", (Class<?>[])new Class[0]).invoke(null, new Object[0]);
        oclass.getMethod("browse", URI.class).invoke(object, uri);
        return true;
    }
    
    public static void moveBytes(final InputStream is, final OutputStream os, final boolean close) throws Exception {
        final byte[] buffer = new byte[1024];
        int len;
        while ((len = is.read(buffer, 0, buffer.length)) > 0) {
            os.write(buffer, 0, len);
        }
        os.flush();
        if (close) {
            is.close();
            os.close();
        }
    }
}
