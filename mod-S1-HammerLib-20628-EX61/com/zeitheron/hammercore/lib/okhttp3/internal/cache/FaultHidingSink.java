// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.okhttp3.internal.cache;

import java.io.IOException;
import com.zeitheron.hammercore.lib.okio.Buffer;
import com.zeitheron.hammercore.lib.okio.Sink;
import com.zeitheron.hammercore.lib.okio.ForwardingSink;

class FaultHidingSink extends ForwardingSink
{
    private boolean hasErrors;
    
    FaultHidingSink(final Sink delegate) {
        super(delegate);
    }
    
    @Override
    public void write(final Buffer source, final long byteCount) throws IOException {
        if (this.hasErrors) {
            source.skip(byteCount);
            return;
        }
        try {
            super.write(source, byteCount);
        }
        catch (final IOException e) {
            this.hasErrors = true;
            this.onException(e);
        }
    }
    
    @Override
    public void flush() throws IOException {
        if (this.hasErrors) {
            return;
        }
        try {
            super.flush();
        }
        catch (final IOException e) {
            this.hasErrors = true;
            this.onException(e);
        }
    }
    
    @Override
    public void close() throws IOException {
        if (this.hasErrors) {
            return;
        }
        try {
            super.close();
        }
        catch (final IOException e) {
            this.hasErrors = true;
            this.onException(e);
        }
    }
    
    protected void onException(final IOException e) {
    }
}
