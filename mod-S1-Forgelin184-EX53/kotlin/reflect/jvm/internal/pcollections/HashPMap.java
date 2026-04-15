// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.pcollections;

import org.jetbrains.annotations.NotNull;

public final class HashPMap<K, V>
{
    private static final HashPMap<Object, Object> EMPTY;
    private final IntTreePMap<ConsPStack<MapEntry<K, V>>> intMap;
    private final int size;
    
    @NotNull
    public static <K, V> HashPMap<K, V> empty() {
        final HashPMap<Object, Object> empty = HashPMap.EMPTY;
        if (empty == null) {
            $$$reportNull$$$0(0);
        }
        return (HashPMap<K, V>)empty;
    }
    
    private HashPMap(final IntTreePMap<ConsPStack<MapEntry<K, V>>> intMap, final int size) {
        this.intMap = intMap;
        this.size = size;
    }
    
    public int size() {
        return this.size;
    }
    
    public boolean containsKey(final Object key) {
        return keyIndexIn(this.getEntries(key.hashCode()), key) != -1;
    }
    
    public V get(final Object key) {
        for (ConsPStack<MapEntry<K, V>> entries = this.getEntries(key.hashCode()); entries != null && entries.size() > 0; entries = entries.rest) {
            final MapEntry<K, V> entry = entries.first;
            if (entry.key.equals(key)) {
                return entry.value;
            }
        }
        return null;
    }
    
    @NotNull
    public HashPMap<K, V> plus(final K key, final V value) {
        ConsPStack<MapEntry<K, V>> entries = this.getEntries(key.hashCode());
        final int size0 = entries.size();
        final int i = keyIndexIn(entries, key);
        if (i != -1) {
            entries = entries.minus(i);
        }
        entries = entries.plus(new MapEntry<K, V>(key, value));
        return new HashPMap<K, V>(this.intMap.plus(key.hashCode(), entries), this.size - size0 + entries.size());
    }
    
    @NotNull
    public HashPMap<K, V> minus(final Object key) {
        ConsPStack<MapEntry<K, V>> entries = this.getEntries(key.hashCode());
        final int i = keyIndexIn(entries, key);
        if (i == -1) {
            if (this == null) {
                $$$reportNull$$$0(1);
            }
            return this;
        }
        entries = entries.minus(i);
        if (entries.size() == 0) {
            return new HashPMap<K, V>(this.intMap.minus(key.hashCode()), this.size - 1);
        }
        return new HashPMap<K, V>(this.intMap.plus(key.hashCode(), entries), this.size - 1);
    }
    
    private ConsPStack<MapEntry<K, V>> getEntries(final int hash) {
        final ConsPStack<MapEntry<K, V>> entries = this.intMap.get(hash);
        if (entries == null) {
            return ConsPStack.empty();
        }
        return entries;
    }
    
    private static <K, V> int keyIndexIn(ConsPStack<MapEntry<K, V>> entries, final Object key) {
        for (int i = 0; entries != null && entries.size() > 0; entries = entries.rest, ++i) {
            final MapEntry<K, V> entry = entries.first;
            if (entry.key.equals(key)) {
                return i;
            }
        }
        return -1;
    }
    
    static {
        EMPTY = new HashPMap<Object, Object>(IntTreePMap.empty(), 0);
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final String s = "@NotNull method %s.%s must not return null";
        final Object[] array = { "kotlin/reflect/jvm/internal/pcollections/HashPMap", null };
        switch (n) {
            default: {
                array[1] = "empty";
                break;
            }
            case 1: {
                array[1] = "minus";
                break;
            }
        }
        throw new IllegalStateException(String.format(s, array));
    }
}
