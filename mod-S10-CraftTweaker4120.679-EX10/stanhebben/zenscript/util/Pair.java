// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.util;

import java.util.Objects;

public class Pair<K, V>
{
    private final K key;
    private final V value;
    
    public Pair(final K key, final V value) {
        this.key = key;
        this.value = value;
    }
    
    public K getKey() {
        return this.key;
    }
    
    public V getValue() {
        return this.value;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Pair<?, ?> pair = (Pair<?, ?>)o;
        return Objects.equals(this.key, pair.key) && Objects.equals(this.value, pair.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.key, this.value);
    }
}
