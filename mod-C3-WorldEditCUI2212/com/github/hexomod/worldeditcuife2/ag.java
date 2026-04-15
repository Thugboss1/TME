// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.util.Iterator;

public class ag
{
    public static void a(final K widget, final J viewport, final boolean force) {
        boolean rigidChildRevalidated = false;
        if (widget instanceof P) {
            for (final K child : ((P)widget).q()) {
                if (child instanceof Q) {
                    rigidChildRevalidated |= a((Q)child, force);
                }
            }
        }
        boolean thisRevalidated = false;
        if (widget instanceof Q) {
            thisRevalidated = ((Q)widget).a(force || rigidChildRevalidated);
        }
        else if (widget instanceof M) {
            thisRevalidated = ((M)widget).a(viewport, force || rigidChildRevalidated);
        }
        if (widget instanceof P) {
            a((P)widget, viewport, force || thisRevalidated);
        }
    }
    
    private static boolean a(final Q from, final boolean force) {
        boolean childRevalidated = false;
        if (from instanceof P) {
            for (final K child : ((P)from).q()) {
                if (child instanceof Q) {
                    childRevalidated |= a((Q)child, force);
                }
            }
        }
        return from.a(force || childRevalidated);
    }
    
    private static void a(final P from, final J viewport, final boolean force) {
        if (viewport == null) {
            return;
        }
        for (final K child : from.q()) {
            if (!(child instanceof Q)) {
                a(child, from.a(viewport, child), force);
            }
            else {
                if (!(child instanceof P)) {
                    continue;
                }
                a((P)child, from.a(viewport, child), force);
            }
        }
    }
    
    private ag() {
    }
}
