// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.collect;

import java.util.Map;
import java.util.function.Supplier;
import java.util.HashSet;
import java.util.Set;

public class SetMultiMap<K, V> extends MultiMap<K, V, Set<V>>
{
    public SetMultiMap() {
        this((Supplier)HashSet::new);
    }
    
    public SetMultiMap(final Supplier<Set<V>> collectionSupplier) {
        super(collectionSupplier);
    }
    
    public SetMultiMap(final Map<K, Set<V>> map, final Supplier<Set<V>> collectionSupplier) {
        super(map, collectionSupplier);
    }
}
