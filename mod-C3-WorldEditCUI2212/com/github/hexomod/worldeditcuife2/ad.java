// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

public class ad
{
    public static void a(final K widget, final J viewport, final int mx, final int my, final G mouseButton) {
        af.a(widget, viewport, (w, vp) -> {
            w.b(vp, mx, my, mouseButton);
            return Boolean.valueOf(false);
        });
    }
    
    private ad() {
    }
}
