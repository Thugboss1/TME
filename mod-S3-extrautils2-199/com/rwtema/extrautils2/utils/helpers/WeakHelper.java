// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.helpers;

import java.util.Iterator;
import java.lang.ref.WeakReference;
import java.lang.ref.ReferenceQueue;

public class WeakHelper
{
    private static final ReferenceQueue<Object> queue;
    
    public static <T> Iterable<CollectionHelper.ObjectIntEntry<T>> wrapObjectFloat(final Iterable<CollectionHelper.ObjectIntEntry<WeakReference<T>>> iterable) {
        return () -> {
            final Iterator<CollectionHelper.ObjectIntEntry<WeakReference<Object>>> iterator = iterable.iterator();
            return (Iterator<CollectionHelper.ObjectIntEntry<T>>)new Iterator<CollectionHelper.ObjectIntEntry<Object>>() {
                int nextInt;
                Object nextObject;
                CollectionHelper.ObjectIntEntry entry;
                final /* synthetic */ Iterator val$iterator;
                
                {
                    this.entry = new CollectionHelper.ObjectIntEntry<Object>() {
                        @Override
                        public Object getObject() {
                            return Iterator.this.nextObject;
                        }
                        
                        @Override
                        public int getInt() {
                            return Iterator.this.nextInt;
                        }
                    };
                }
                
                @Override
                public boolean hasNext() {
                    while (this.val$iterator.hasNext()) {
                        final CollectionHelper.ObjectIntEntry next = this.val$iterator.next();
                        this.nextObject = next.getObject().get();
                        if (this.nextObject != null) {
                            this.nextInt = next.getInt();
                            return true;
                        }
                    }
                    return false;
                }
                
                @Override
                public CollectionHelper.ObjectIntEntry<Object> next() {
                    return this.entry;
                }
            };
        };
    }
    
    public static <T> Iterable<CollectionHelper.ObjectFloatEntry<T>> wrapObjectInt(final Iterable<CollectionHelper.ObjectFloatEntry<WeakReference<T>>> iterable) {
        return () -> {
            final Iterator<CollectionHelper.ObjectFloatEntry<WeakReference<Object>>> iterator = iterable.iterator();
            return (Iterator<CollectionHelper.ObjectFloatEntry<T>>)new Iterator<CollectionHelper.ObjectFloatEntry<Object>>() {
                float nextFloat;
                Object nextObject;
                CollectionHelper.ObjectFloatEntry entry;
                final /* synthetic */ Iterator val$iterator;
                
                {
                    this.entry = new CollectionHelper.ObjectFloatEntry<Object>() {
                        @Override
                        public Object getKey() {
                            return Iterator.this.nextObject;
                        }
                        
                        @Override
                        public float getValue() {
                            return Iterator.this.nextFloat;
                        }
                    };
                }
                
                @Override
                public boolean hasNext() {
                    while (this.val$iterator.hasNext()) {
                        final CollectionHelper.ObjectFloatEntry next = this.val$iterator.next();
                        this.nextObject = next.getKey().get();
                        if (this.nextObject != null) {
                            this.nextFloat = next.getValue();
                            return true;
                        }
                    }
                    return false;
                }
                
                @Override
                public CollectionHelper.ObjectFloatEntry<Object> next() {
                    return this.entry;
                }
            };
        };
    }
    
    public static <T> Iterable<T> wrapWeakIterator(final Iterable<WeakReference<T>> iterable, final boolean removeStaleEntries) {
        return () -> new Iterator<Object>() {
            Iterator iterator;
            Object next;
            final /* synthetic */ Iterable val$iterable;
            final /* synthetic */ boolean val$removeStaleEntries;
            
            {
                this.iterator = this.val$iterable.iterator();
            }
            
            @Override
            public boolean hasNext() {
                while (this.iterator.hasNext()) {
                    this.next = this.iterator.next().get();
                    if (this.next != null) {
                        return true;
                    }
                    if (!this.val$removeStaleEntries) {
                        continue;
                    }
                    this.iterator.remove();
                }
                return false;
            }
            
            @Override
            public Object next() {
                return this.next;
            }
        };
    }
    
    static {
        queue = new ReferenceQueue<Object>();
    }
}
