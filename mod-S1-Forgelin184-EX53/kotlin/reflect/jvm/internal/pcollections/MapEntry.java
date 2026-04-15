// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.pcollections;

import java.io.Serializable;

final class MapEntry<K, V> implements Serializable
{
    public final K key;
    public final V value;
    
    public MapEntry(final K key, final V value) {
        this.key = key;
        this.value = value;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (!(o instanceof MapEntry)) {
            return false;
        }
        final MapEntry<?, ?> e = (MapEntry<?, ?>)o;
        if (this.key == null) {
            if (e.key != null) {
                return false;
            }
        }
        else if (!this.key.equals(e.key)) {
            return false;
        }
        if ((this.value != null) ? this.value.equals(e.value) : (e.value == null)) {
            return true;
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return ((this.key == null) ? 0 : this.key.hashCode()) ^ ((this.value == null) ? 0 : this.value.hashCode());
    }
    
    @Override
    public String toString() {
        return this.key + "=" + this.value;
    }
}
