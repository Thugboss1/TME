// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

public interface ITypeReference<T, R extends ITypeReference<T, R>>
{
    R set(final T p0);
    
    T get();
}
