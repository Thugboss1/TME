// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.util.Iterator;
import java.util.function.BiFunction;

class af
{
    public static K a(final K widget, final J viewport, final BiFunction<K, J, Boolean> eventHandler) {
        if (widget instanceof P) {
            final P parent = (P)widget;
            final N focusedChild = parent.b_();
            if (focusedChild != null) {
                final K catcher = a(focusedChild, a(parent, viewport, focusedChild), eventHandler);
                if (catcher != null) {
                    return catcher;
                }
            }
            for (final K child : parent.q()) {
                if (child != focusedChild) {
                    final K catcher2 = a(child, a(parent, viewport, child), eventHandler);
                    if (catcher2 != null) {
                        return catcher2;
                    }
                    continue;
                }
            }
        }
        if (eventHandler.apply(widget, viewport)) {
            return widget;
        }
        return null;
    }
    
    private static J a(final P parent, final J parentViewport, final K child) {
        return (parentViewport == null) ? null : parent.a(parentViewport, child);
    }
    
    private af() {
    }
}
