// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.okhttp3;

import javax.annotation.Nullable;
import com.zeitheron.hammercore.lib.okio.ByteString;

public abstract class WebSocketListener
{
    public void onOpen(final WebSocket webSocket, final Response response) {
    }
    
    public void onMessage(final WebSocket webSocket, final String text) {
    }
    
    public void onMessage(final WebSocket webSocket, final ByteString bytes) {
    }
    
    public void onClosing(final WebSocket webSocket, final int code, final String reason) {
    }
    
    public void onClosed(final WebSocket webSocket, final int code, final String reason) {
    }
    
    public void onFailure(final WebSocket webSocket, final Throwable t, @Nullable final Response response) {
    }
}
