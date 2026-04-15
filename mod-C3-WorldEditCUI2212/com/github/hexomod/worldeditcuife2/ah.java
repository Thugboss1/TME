// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.util.Iterator;

public class ah
{
    public static void a(final K widget) {
        widget.n();
        if (widget instanceof P) {
            for (final K child : ((P)widget).q()) {
                a(child);
            }
        }
    }
    
    private ah() {
    }
}
