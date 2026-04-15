// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.util.List;
import java.util.ArrayList;

public class aa
{
    public static void a(final P widget, final int shift) {
        final O oldFocusedWidget = a(widget);
        if (oldFocusedWidget == null) {
            return;
        }
        final List<O> list = new ArrayList<O>();
        ai.a(widget, ai.a.PRE_ORDER, w -> {
            if (w instanceof O) {
                list.add(w);
            }
            return;
        });
        final int oldFocusIdx = list.indexOf(oldFocusedWidget);
        final int newFocusIdx = (oldFocusIdx + shift + list.size()) % list.size();
        final O newFocusedWidget = list.get(newFocusIdx);
        oldFocusedWidget.b();
        newFocusedWidget.a();
    }
    
    private static O a(final P widget) {
        final N focusedChild = widget.b_();
        if (focusedChild instanceof O) {
            return (O)focusedChild;
        }
        if (focusedChild instanceof P) {
            return a((P)focusedChild);
        }
        return null;
    }
    
    private aa() {
    }
}
