// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.data;

import java.io.InputStream;

public class MCDataInputStream extends InputStream
{
    private MCDataInput in;
    
    public MCDataInputStream(final MCDataInput in) {
        this.in = in;
    }
    
    @Override
    public int read() {
        return this.in.readByte() & 0xFF;
    }
}
