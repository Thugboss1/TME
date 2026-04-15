// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

import javax.annotation.Nullable;

public interface MutableReference<T>
{
    @Nullable
    T get();
    
    void set(@Nullable final T p0);
    
    public static class Impl<T> implements MutableReference<T>
    {
        @Nullable
        private T t;
        
        public Impl(final T initialValue) {
            this.set(initialValue);
        }
        
        @Nullable
        @Override
        public T get() {
            return this.t;
        }
        
        @Override
        public void set(@Nullable final T t) {
            this.t = t;
        }
    }
}
