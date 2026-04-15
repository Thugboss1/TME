// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.util.Iterator;
import org.apache.commons.lang3.Validate;

public class W implements ar.a
{
    private final E a;
    private final int b;
    
    public W(final E axis) {
        this.a = axis;
        this.b = -1;
    }
    
    public W(final E axis, final int extent) {
        Validate.isTrue(extent >= 0, "Width/height of widget must not be negative", new Object[0]);
        this.a = axis;
        this.b = extent;
    }
    
    @Override
    public void layout(final ar container) {
        if (this.b == -1) {
            Validate.validState(container instanceof M, "The fit layout manager without a fixed extent doesn't make any sense in a non-flexible container; did you create a container of the wrong type?", new Object[0]);
        }
        container.o().stream().forEach(w -> Validate.validState(w instanceof M, "The fit layout manager can only deal with flexible widgets, but '%s' isn't one", new Object[] { w }));
        final int effectiveExtent = (this.b == -1) ? container.b(this.a) : this.b;
        for (final K widget : container.o()) {
            ((M)widget).b(this.a, effectiveExtent);
        }
    }
}
