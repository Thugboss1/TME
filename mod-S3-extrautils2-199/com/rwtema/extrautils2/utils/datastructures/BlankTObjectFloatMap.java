// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

import gnu.trove.function.TFloatFunction;
import gnu.trove.procedure.TObjectFloatProcedure;
import gnu.trove.procedure.TObjectProcedure;
import gnu.trove.iterator.TObjectFloatIterator;
import gnu.trove.procedure.TFloatProcedure;
import java.util.Collection;
import gnu.trove.iterator.TFloatIterator;
import gnu.trove.TFloatCollection;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import java.util.Map;
import gnu.trove.map.TObjectFloatMap;

public class BlankTObjectFloatMap<T> implements TObjectFloatMap<T>
{
    private static final BlankTObjectFloatMap INSTANCE;
    
    public static <S> BlankTObjectFloatMap<S> getInstance() {
        return BlankTObjectFloatMap.INSTANCE;
    }
    
    public float getNoEntryValue() {
        return 0.0f;
    }
    
    public int size() {
        return 0;
    }
    
    public boolean isEmpty() {
        return true;
    }
    
    public boolean containsKey(final Object key) {
        return false;
    }
    
    public boolean containsValue(final float value) {
        return false;
    }
    
    public float get(final Object key) {
        return 0.0f;
    }
    
    public float put(final T key, final float value) {
        return 0.0f;
    }
    
    public float putIfAbsent(final T key, final float value) {
        return 0.0f;
    }
    
    public float remove(final Object key) {
        return 0.0f;
    }
    
    public void putAll(final Map<? extends T, ? extends Float> m) {
    }
    
    public void putAll(final TObjectFloatMap<? extends T> map) {
    }
    
    public void clear() {
    }
    
    public Set<T> keySet() {
        return (Set<T>)ImmutableSet.of();
    }
    
    public Object[] keys() {
        return new Object[0];
    }
    
    public T[] keys(final T[] array) {
        return (T[])new Object[0];
    }
    
    public TFloatCollection valueCollection() {
        return (TFloatCollection)new TFloatCollection() {
            public float getNoEntryValue() {
                return 0.0f;
            }
            
            public int size() {
                return 0;
            }
            
            public boolean isEmpty() {
                return true;
            }
            
            public boolean contains(final float entry) {
                return false;
            }
            
            public TFloatIterator iterator() {
                return null;
            }
            
            public float[] toArray() {
                return new float[0];
            }
            
            public float[] toArray(final float[] dest) {
                return new float[0];
            }
            
            public boolean add(final float entry) {
                return false;
            }
            
            public boolean remove(final float entry) {
                return false;
            }
            
            public boolean containsAll(final Collection<?> collection) {
                return false;
            }
            
            public boolean containsAll(final TFloatCollection collection) {
                return false;
            }
            
            public boolean containsAll(final float[] array) {
                return false;
            }
            
            public boolean addAll(final Collection<? extends Float> collection) {
                return false;
            }
            
            public boolean addAll(final TFloatCollection collection) {
                return false;
            }
            
            public boolean addAll(final float[] array) {
                return false;
            }
            
            public boolean retainAll(final Collection<?> collection) {
                return false;
            }
            
            public boolean retainAll(final TFloatCollection collection) {
                return false;
            }
            
            public boolean retainAll(final float[] array) {
                return false;
            }
            
            public boolean removeAll(final Collection<?> collection) {
                return false;
            }
            
            public boolean removeAll(final TFloatCollection collection) {
                return false;
            }
            
            public boolean removeAll(final float[] array) {
                return false;
            }
            
            public void clear() {
            }
            
            public boolean forEach(final TFloatProcedure procedure) {
                return false;
            }
        };
    }
    
    public float[] values() {
        return new float[0];
    }
    
    public float[] values(final float[] array) {
        return new float[0];
    }
    
    public TObjectFloatIterator<T> iterator() {
        return (TObjectFloatIterator<T>)new TObjectFloatIterator<T>() {
            public T key() {
                return null;
            }
            
            public float value() {
                return 0.0f;
            }
            
            public float setValue(final float val) {
                return 0.0f;
            }
            
            public void advance() {
            }
            
            public boolean hasNext() {
                return false;
            }
            
            public void remove() {
            }
        };
    }
    
    public boolean increment(final T key) {
        return false;
    }
    
    public boolean adjustValue(final T key, final float amount) {
        return false;
    }
    
    public float adjustOrPutValue(final T key, final float adjust_amount, final float put_amount) {
        return 0.0f;
    }
    
    public boolean forEachKey(final TObjectProcedure<? super T> procedure) {
        return false;
    }
    
    public boolean forEachValue(final TFloatProcedure procedure) {
        return false;
    }
    
    public boolean forEachEntry(final TObjectFloatProcedure<? super T> procedure) {
        return false;
    }
    
    public void transformValues(final TFloatFunction function) {
    }
    
    public boolean retainEntries(final TObjectFloatProcedure<? super T> procedure) {
        return false;
    }
    
    static {
        INSTANCE = new BlankTObjectFloatMap();
    }
}
