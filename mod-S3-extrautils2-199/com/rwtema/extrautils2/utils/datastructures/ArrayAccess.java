// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

import java.util.List;
import com.google.common.collect.Iterators;
import java.util.Iterator;

public abstract class ArrayAccess<T> implements Iterable<T>
{
    public abstract void set(final int p0, final T p1);
    
    public abstract T get(final int p0);
    
    public abstract int length();
    
    public static class WrapArray<T> extends ArrayAccess<T>
    {
        final T[] array;
        
        public WrapArray(final T[] array) {
            this.array = array;
        }
        
        @Override
        public void set(final int i, final T t) {
            this.array[i] = t;
        }
        
        @Override
        public T get(final int i) {
            return this.array[i];
        }
        
        @Override
        public int length() {
            return this.array.length;
        }
        
        @Override
        public Iterator<T> iterator() {
            return (Iterator<T>)Iterators.forArray((Object[])this.array);
        }
    }
    
    public static class WrapList<T> extends ArrayAccess<T>
    {
        final List<T> list;
        
        public WrapList(final List<T> list) {
            this.list = list;
        }
        
        @Override
        public void set(final int i, final T t) {
            this.list.set(i, t);
        }
        
        @Override
        public T get(final int i) {
            return this.list.get(i);
        }
        
        @Override
        public int length() {
            return this.list.size();
        }
        
        @Override
        public Iterator<T> iterator() {
            return this.list.iterator();
        }
    }
}
