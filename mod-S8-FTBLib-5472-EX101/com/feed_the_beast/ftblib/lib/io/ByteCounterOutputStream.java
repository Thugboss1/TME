// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.io;

import java.io.OutputStream;

public class ByteCounterOutputStream extends OutputStream
{
    private long size;
    
    public ByteCounterOutputStream() {
        this.size = 0L;
    }
    
    @Override
    public void write(final int b) {
        ++this.size;
    }
    
    @Override
    public void write(final byte[] b) {
        this.size += b.length;
    }
    
    @Override
    public void write(final byte[] b, final int off, final int len) {
        this.size += len;
    }
    
    public long getSize() {
        return this.size;
    }
}
