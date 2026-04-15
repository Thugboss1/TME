// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.patchy.handlers;

import java.util.Iterator;
import pl.asie.patchy.TransformerFunction;
import java.util.List;
import pl.asie.patchy.Patchy;
import pl.asie.patchy.TransformerHandler;

public class TransformerHandlerByteArray extends TransformerHandler<byte[]>
{
    public TransformerHandlerByteArray(final Patchy owner) {
        super(owner);
    }
    
    @Override
    protected Class<byte[]> getType() {
        return byte[].class;
    }
    
    @Override
    protected byte[] process(byte[] data, final List<TransformerFunction<byte[]>> transformerFunctions) {
        for (final TransformerFunction<byte[]> function : transformerFunctions) {
            data = function.apply(data);
        }
        return data;
    }
}
