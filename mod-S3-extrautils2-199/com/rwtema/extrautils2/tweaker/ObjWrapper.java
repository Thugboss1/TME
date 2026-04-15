// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tweaker;

import java.util.Objects;

public class ObjWrapper<T>
{
    public final T object;
    
    public ObjWrapper(final T object) {
        this.object = object;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ObjWrapper<?> that = (ObjWrapper<?>)o;
        return Objects.equals(this.object, that.object);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.object);
    }
    
    public T getInternal() {
        return this.object;
    }
}
