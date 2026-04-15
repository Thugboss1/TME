// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.util.collect;

import java.util.function.Supplier;
import java.util.ArrayList;
import java.util.List;

public class ListMultiMap<K, V> extends MultiMap<K, V, List<V>>
{
    public ListMultiMap() {
        this((Supplier)ArrayList::new);
    }
    
    public ListMultiMap(final Supplier<List<V>> collectionSupplier) {
        super(collectionSupplier);
    }
}
