// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.io;

import java.io.IOException;
import java.io.InputStream;

public class VoidInputStream extends InputStream
{
    @Override
    public int read() throws IOException {
        return 0;
    }
    
    @Override
    public int read(final byte[] b, final int off, final int len) throws IOException {
        return 0;
    }
    
    @Override
    public int read(final byte[] b) throws IOException {
        return 0;
    }
}
