// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.data;

import java.io.OutputStream;

public class MCDataOutputStream extends OutputStream
{
    private MCDataOutput out;
    
    public MCDataOutputStream(final MCDataOutput out) {
        this.out = out;
    }
    
    @Override
    public void write(final int b) {
        this.out.writeByte(b);
    }
}
