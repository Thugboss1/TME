// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

public interface ISimpleBitSet
{
    boolean get(final int p0);
    
    void flip(final int p0);
    
    void set(final int p0);
    
    void set(final int p0, final boolean p1);
    
    void clear(final int p0);
    
    boolean isEmpty();
}
