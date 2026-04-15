// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.data;

import java.io.OutputStream;
import java.io.ByteArrayOutputStream;

public class MCByteStream extends MCDataOutputWrapper
{
    private ByteArrayOutputStream out;
    
    public MCByteStream(final ByteArrayOutputStream out) {
        super(out);
        this.out = out;
    }
    
    public byte[] getBytes() {
        return this.out.toByteArray();
    }
}
