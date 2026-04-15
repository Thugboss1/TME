// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.okhttp3;

import javax.annotation.Nullable;
import java.net.Socket;

public interface Connection
{
    Route route();
    
    Socket socket();
    
    @Nullable
    Handshake handshake();
    
    Protocol protocol();
}
