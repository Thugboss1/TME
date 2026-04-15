// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

import java.util.concurrent.atomic.AtomicInteger;

public class UnKey
{
    static final AtomicInteger hashcode;
    
    @Override
    public boolean equals(final Object obj) {
        return false;
    }
    
    @Override
    public int hashCode() {
        return UnKey.hashcode.getAndIncrement();
    }
    
    static {
        hashcode = new AtomicInteger();
    }
}
