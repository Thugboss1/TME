// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.coremod.common;

import it.unimi.dsi.fastutil.ints.IntIterator;
import java.util.HashSet;
import java.util.Set;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import java.util.Iterator;
import java.util.function.BiConsumer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

public abstract class FoamyArrayBackedDataManagerMap<V> implements Map<Integer, V>
{
    private final Collection<Object> objects;
    private Object[] keys;
    private int size;
    
    public FoamyArrayBackedDataManagerMap() {
        this.objects = new ArrayList<Object>();
        this.keys = new Object[32];
        this.size = 0;
    }
    
    @Override
    public int size() {
        return this.size;
    }
    
    @Override
    public boolean isEmpty() {
        return this.size == 0;
    }
    
    @Override
    public boolean containsKey(final Object o) {
        return this.get(o) != null;
    }
    
    public boolean containsKey(final int i) {
        return this.get(i) != null;
    }
    
    @Override
    public boolean containsValue(final Object o) {
        return this.objects.contains(o);
    }
    
    public V get(final int i) {
        return (V)((i >= 0 && i < this.keys.length) ? this.keys[i] : null);
    }
    
    @Override
    public V get(final Object o) {
        final int i = (int)o;
        return (V)((i >= 0 && i < this.keys.length) ? this.keys[i] : null);
    }
    
    protected abstract void addKey(final int p0);
    
    protected abstract void removeKey(final int p0);
    
    @Override
    public V put(final Integer integer, final V v) {
        final int i = integer;
        if (i >= 0 && i < 256) {
            if (i >= this.keys.length) {
                int newSize;
                for (newSize = this.keys.length; newSize <= i; newSize *= 2) {}
                final Object[] newKeys = new Object[newSize];
                System.arraycopy(this.keys, 0, newKeys, 0, this.keys.length);
                this.keys = newKeys;
            }
            final Object old = this.keys[i];
            this.keys[i] = v;
            if (old == null) {
                this.addKey(i);
                ++this.size;
            }
            else {
                this.objects.remove(old);
            }
            this.objects.add(v);
            return (V)old;
        }
        throw new RuntimeException("EntityDataManager entry outside of the [0, 255] range (" + i + ") was attempted to be added. Please disable EntityDataManager-related optimizations and report this to the FoamFix developers.");
    }
    
    @Override
    public V remove(final Object o) {
        final int i = (int)o;
        if (i >= 0 && i < this.keys.length) {
            final Object old = this.keys[i];
            this.keys[i] = null;
            this.removeKey(i);
            this.objects.remove(old);
            if (old != null) {
                --this.size;
            }
            return (V)old;
        }
        return null;
    }
    
    @Override
    public void putAll(final Map<? extends Integer, ? extends V> map) {
        map.forEach(this::put);
    }
    
    @Override
    public void clear() {
        for (final int i : this.keySet()) {
            this.keys[i] = null;
        }
        this.keySet().clear();
        this.size = 0;
    }
    
    @Override
    public Collection<V> values() {
        return (Collection<V>)this.objects;
    }
    
    public static class OneTwelve<V> extends FoamyArrayBackedDataManagerMap<V>
    {
        private final IntOpenHashSet keySet;
        
        public OneTwelve() {
            this.keySet = new IntOpenHashSet();
        }
        
        @Override
        public Set<Integer> keySet() {
            return (Set<Integer>)this.keySet;
        }
        
        @Override
        public Set<Entry<Integer, V>> entrySet() {
            final HashSet<Entry<Integer, V>> e = new HashSet<Entry<Integer, V>>();
            final IntIterator ii = this.keySet.iterator();
            while (ii.hasNext()) {
                final int i = ii.nextInt();
                e.add(new Entry<Integer, V>() {
                    @Override
                    public Integer getKey() {
                        return i;
                    }
                    
                    @Override
                    public V getValue() {
                        return OneTwelve.this.get(i);
                    }
                    
                    @Override
                    public V setValue(final V v) {
                        return OneTwelve.this.put(i, v);
                    }
                });
            }
            return e;
        }
        
        @Override
        protected void addKey(final int i) {
            this.keySet.add(i);
        }
        
        @Override
        protected void removeKey(final int i) {
            this.keySet.rem(i);
        }
    }
}
