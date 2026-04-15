// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.collect;

import java.util.Map;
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
    
    public ListMultiMap(final Map<K, List<V>> map, final Supplier<List<V>> collectionSupplier) {
        super(map, collectionSupplier);
    }
}
