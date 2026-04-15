// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.util.Iterator;

public class X implements ar.a
{
    private final E a;
    private final int b;
    private final int c;
    
    public X(final E axis) {
        this(axis, 10, 5);
    }
    
    public X(final E axis, final int padding, final int gap) {
        this.a = axis;
        this.b = padding;
        this.c = gap;
    }
    
    @Override
    public void layout(final ar container) {
        int coord = this.b;
        for (final K widget : container.o()) {
            widget.a(this.a, coord);
            coord += widget.b(this.a) + this.c;
        }
    }
}
