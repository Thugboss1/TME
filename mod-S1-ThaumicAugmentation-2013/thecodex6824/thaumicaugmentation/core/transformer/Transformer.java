// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.core.transformer;

public abstract class Transformer implements ITransformer
{
    protected RuntimeException error;
    
    public Transformer() {
        this.error = null;
    }
    
    @Override
    public RuntimeException getRaisedException() {
        return this.error;
    }
}
