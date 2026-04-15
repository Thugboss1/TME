// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.io.socket.utf8;

import java.io.IOException;

public class UTF8Exception extends IOException
{
    public UTF8Exception() {
    }
    
    public UTF8Exception(final String message) {
        super(message);
    }
    
    public UTF8Exception(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public UTF8Exception(final Throwable cause) {
        super(cause);
    }
}
