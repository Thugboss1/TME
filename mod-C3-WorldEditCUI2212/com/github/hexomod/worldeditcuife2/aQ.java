// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import com.google.common.collect.UnmodifiableIterator;

public class aQ extends aE implements at
{
    public aQ(final K... widgets) {
        super(widgets);
    }
    
    @Override
    protected void d_() {
        super.d_();
        int width = 0;
        int height = 0;
        for (final K widget : this.t()) {
            width = Math.max(width, widget.j());
            height = Math.max(height, widget.k());
        }
        this.b(width, height);
    }
}
