// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.json;

import java.io.IOException;
import net.minecraft.client.resources.IResource;
import java.io.InputStream;

public final class ResourceWrappingInputStream extends InputStream
{
    private final IResource res;
    final InputStream from;
    
    public ResourceWrappingInputStream(final IResource res) {
        this.res = res;
        this.from = res.func_110527_b();
    }
    
    @Override
    public int read() throws IOException {
        return this.from.read();
    }
    
    @Override
    public int read(final byte[] b, final int off, final int len) throws IOException {
        return this.from.read(b, off, len);
    }
    
    @Override
    public int available() throws IOException {
        return this.from.available();
    }
    
    @Override
    public synchronized void mark(final int readlimit) {
        this.from.mark(readlimit);
    }
    
    @Override
    public boolean markSupported() {
        return this.from.markSupported();
    }
    
    @Override
    public synchronized void reset() throws IOException {
        this.from.reset();
    }
    
    @Override
    public long skip(final long n) throws IOException {
        return this.from.skip(n);
    }
    
    @Override
    public void close() throws IOException {
        this.res.close();
    }
}
