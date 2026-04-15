// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.io.socket.engineio.client;

public class EngineIOException extends Exception
{
    public String transport;
    public Object code;
    
    public EngineIOException() {
    }
    
    public EngineIOException(final String message) {
        super(message);
    }
    
    public EngineIOException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public EngineIOException(final Throwable cause) {
        super(cause);
    }
}
