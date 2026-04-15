// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.io.cache;

import com.zeitheron.hammercore.lib.zlib.io.VoidInputStream;
import java.io.InputStream;
import com.zeitheron.hammercore.lib.zlib.io.VoidOutputStream;
import java.io.OutputStream;

public final class VoidCacher implements ICacher
{
    @Override
    public OutputStream put(final String url) {
        return new VoidOutputStream();
    }
    
    @Override
    public InputStream pull(final String url) {
        return new VoidInputStream();
    }
    
    @Override
    public boolean isActuallyWorking() {
        return true;
    }
}
