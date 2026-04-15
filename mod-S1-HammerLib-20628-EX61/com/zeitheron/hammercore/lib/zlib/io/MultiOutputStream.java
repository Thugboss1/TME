// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.io;

import java.io.IOException;
import java.io.OutputStream;

public class MultiOutputStream extends OutputStream
{
    private final OutputStream[] outs;
    
    public MultiOutputStream(final OutputStream... outs) {
        if (outs == null || outs.length == 0) {
            throw new NullPointerException();
        }
        this.outs = outs;
    }
    
    @Override
    public void write(final int b) throws IOException {
        for (final OutputStream o : this.outs) {
            o.write(b);
        }
    }
    
    @Override
    public void write(final byte[] b) throws IOException {
        for (final OutputStream o : this.outs) {
            o.write(b);
        }
    }
    
    @Override
    public void write(final byte[] b, final int off, final int len) throws IOException {
        for (final OutputStream o : this.outs) {
            o.write(b, off, len);
        }
    }
    
    @Override
    public void flush() throws IOException {
        for (final OutputStream o : this.outs) {
            o.flush();
        }
    }
    
    @Override
    public void close() throws IOException {
        for (final OutputStream o : this.outs) {
            o.close();
        }
    }
}
