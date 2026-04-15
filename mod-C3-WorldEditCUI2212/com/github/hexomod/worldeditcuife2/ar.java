// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.util.Iterator;
import java.util.Arrays;
import java.util.List;

public interface ar extends K
{
    ar a(final a p0);
    
    List<K> o();
    
    default ar a(final K... widgets) {
        return this.a(Arrays.asList(widgets));
    }
    
    ar a(final Iterable<K> p0);
    
    default ar b(final K... widgets) {
        return this.b(Arrays.asList(widgets));
    }
    
    ar b(final Iterable<K> p0);
    
    ar r();
    
    default N s() {
        for (final K widget : this.o()) {
            if (widget instanceof N && ((N)widget).c_()) {
                return (N)widget;
            }
        }
        return null;
    }
    
    public interface a
    {
        void layout(final ar p0);
    }
}
