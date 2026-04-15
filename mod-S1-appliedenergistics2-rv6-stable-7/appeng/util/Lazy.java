// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util;

import java.util.function.Supplier;

public class Lazy<T> implements Supplier<T>
{
    private final Supplier<T> supplier;
    private T instance;
    
    public Lazy(final Supplier<T> supplier) {
        this.instance = null;
        this.supplier = supplier;
    }
    
    @Override
    public T get() {
        if (this.instance == null) {
            this.instance = this.supplier.get();
        }
        return this.instance;
    }
}
