// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

import javax.annotation.Nullable;

public interface NullableKey<T>
{
    public static final NullableKey<?> NULL = new NullableKey<Object>() {
        @Override
        public Object get() {
            return null;
        }
        
        @Override
        public boolean isNull() {
            return true;
        }
    };
    
    default <T extends NullableKey<T>> NullableKey<T> getKey(final T t) {
        if (t == null) {
            return (NullableKey<T>)NullableKey.NULL;
        }
        return t;
    }
    
    @Nullable
    default T get() {
        return (T)this;
    }
    
    default boolean isNull() {
        return false;
    }
}
