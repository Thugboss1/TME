// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.patchy;

import java.util.List;

public abstract class TransformerHandler<T>
{
    private final Patchy owner;
    
    public TransformerHandler(final Patchy owner) {
        this.owner = owner;
    }
    
    public void add(final TransformerFunction<T> function, final String... names) {
        if (names.length == 0) {
            this.owner.registerGlobalTransformer(this.getType(), function);
        }
        else {
            for (final String s : names) {
                this.owner.registerLocalTransformer(s, this.getType(), function);
            }
        }
    }
    
    protected abstract Class<T> getType();
    
    protected abstract byte[] process(final byte[] p0, final List<TransformerFunction<T>> p1);
}
