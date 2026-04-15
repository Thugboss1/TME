// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

public final class ID<T>
{
    public final T object;
    private final int hash;
    
    public ID(final T object) {
        this.object = object;
        this.hash = System.identityHashCode(object);
    }
    
    @Override
    public int hashCode() {
        return this.hash;
    }
    
    @Override
    public boolean equals(final Object other) {
        return other != null && other.getClass() == ID.class && this.hash == other.hashCode() && this.object == ((ID)other).object;
    }
}
