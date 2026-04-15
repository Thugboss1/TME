// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.okhttp3;

import com.zeitheron.hammercore.lib.okio.ByteString;
import java.nio.charset.Charset;
import com.zeitheron.hammercore.lib.okhttp3.internal.Util;

public final class Credentials
{
    private Credentials() {
    }
    
    public static String basic(final String username, final String password) {
        return basic(username, password, Util.ISO_8859_1);
    }
    
    public static String basic(final String username, final String password, final Charset charset) {
        final String usernameAndPassword = username + ":" + password;
        final String encoded = ByteString.of(usernameAndPassword.getBytes(charset)).base64();
        return "Basic " + encoded;
    }
}
