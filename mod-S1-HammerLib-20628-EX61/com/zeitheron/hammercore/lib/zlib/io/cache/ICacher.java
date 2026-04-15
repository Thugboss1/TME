// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.io.cache;

import java.io.InputStream;
import java.io.OutputStream;

public interface ICacher
{
    OutputStream put(final String p0);
    
    InputStream pull(final String p0);
    
    boolean isActuallyWorking();
    
    default boolean preventLiveConnection(final String url) {
        return false;
    }
}
