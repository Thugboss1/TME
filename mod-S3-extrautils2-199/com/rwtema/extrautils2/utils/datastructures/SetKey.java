// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

import java.util.Collection;
import com.google.common.collect.ImmutableSet;
import java.util.Set;

public class SetKey<T>
{
    final Set<T> base;
    
    public SetKey(final Set<T> base) {
        this.base = (Set<T>)ImmutableSet.copyOf((Collection)base);
    }
    
    @SafeVarargs
    public static <T> SetKey<T> of(final T... elements) {
        return new SetKey<T>((Set<T>)ImmutableSet.copyOf((Object[])elements));
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SetKey)) {
            return false;
        }
        final SetKey<?> setKey = (SetKey<?>)o;
        return this.base.equals(setKey.base);
    }
    
    @Override
    public int hashCode() {
        return this.base.hashCode();
    }
}
