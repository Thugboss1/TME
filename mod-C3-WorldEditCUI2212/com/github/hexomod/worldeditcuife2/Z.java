// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.util.Iterator;

public class Z
{
    public static void a(final K widget, final J viewport, final int mx, final int my) {
        widget.a(viewport, mx, my);
        if (widget instanceof P) {
            final P parent = (P)widget;
            final N focusedChild = parent.b_();
            for (final K child : parent.q()) {
                if (child != focusedChild) {
                    a(child, parent.a(viewport, child), mx, my);
                }
            }
            if (focusedChild != null) {
                a(focusedChild, parent.a(viewport, focusedChild), mx, my);
            }
        }
    }
    
    private Z() {
    }
}
