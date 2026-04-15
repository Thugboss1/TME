// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.util.Iterator;

public class ac
{
    public static K a(final K widget, final J viewport, final int mx, final int my, final G mouseButton) {
        final K catcher = af.a(widget, viewport, (w, vp) -> w.a(vp, mx, my, mouseButton));
        a(widget, catcher);
        return catcher;
    }
    
    private static boolean a(final K root, final K clicked) {
        if (root instanceof P) {
            boolean clickedWidgetIsBelowMe = false;
            for (final K child : ((P)root).q()) {
                clickedWidgetIsBelowMe |= a(child, clicked);
            }
            if (clickedWidgetIsBelowMe) {
                return true;
            }
        }
        if (root == clicked) {
            if (root instanceof O && !((O)root).c_()) {
                ((O)root).a();
            }
            return true;
        }
        if (root instanceof O && ((O)root).c_()) {
            ((O)root).b();
        }
        return false;
    }
    
    private ac() {
    }
}
