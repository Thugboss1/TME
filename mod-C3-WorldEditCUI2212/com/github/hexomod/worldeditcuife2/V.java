// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.util.Iterator;

public class V implements ar.a
{
    private final E a;
    private final int b;
    
    public V(final E axis, final int coordinate) {
        this.a = axis;
        this.b = coordinate;
    }
    
    @Override
    public void layout(final ar container) {
        for (final K widget : container.o()) {
            widget.a(this.a, this.b);
        }
    }
}
