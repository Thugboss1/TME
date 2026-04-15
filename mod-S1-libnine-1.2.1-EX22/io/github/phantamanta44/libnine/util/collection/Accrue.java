// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.collection;

import java.util.Arrays;
import java.util.Collection;
import java.util.function.Consumer;

public class Accrue<T> implements Consumer<T>
{
    private final Collection<T> backing;
    
    public Accrue(final Collection<T> backing) {
        this.backing = backing;
    }
    
    @Override
    public void accept(final T t) {
        this.backing.add(t);
    }
    
    @SafeVarargs
    public final void acceptAll(final T... values) {
        this.backing.addAll((Collection<? extends T>)Arrays.asList(values));
    }
    
    public void acceptAll(final Collection<T> values) {
        this.backing.addAll((Collection<? extends T>)values);
    }
}
