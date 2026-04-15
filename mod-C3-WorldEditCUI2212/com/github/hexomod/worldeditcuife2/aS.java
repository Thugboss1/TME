// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.util.List;
import org.apache.commons.lang3.Validate;

public class aS extends aR
{
    private final ax a;
    
    public aS(final ax scrollbar) {
        super(new K[0]);
        Validate.notNull((Object)scrollbar, "Scrollbar cannot be null in a scrollable container", new Object[0]);
        Validate.isTrue(scrollbar.a() == null, "One scrollbar cannot be used in multiple scrollable containers", new Object[0]);
        (this.a = scrollbar).a(this);
    }
    
    public aS(final ax scrollbar, final K... widgets) {
        super(widgets);
        Validate.notNull((Object)scrollbar, "Scrollbar cannot be null in a scrollable container", new Object[0]);
        Validate.isTrue(scrollbar.a() == null, "One scrollbar cannot be used in multiple scrollable containers", new Object[0]);
        (this.a = scrollbar).a(this);
    }
    
    @Override
    public List<K> q() {
        return al.a(super.q(), this.a);
    }
    
    @Override
    public J a(final J viewport, final K child) {
        final J sub = super.a(viewport, child);
        if (child == this.a || child == this.d) {
            return sub;
        }
        H widgetOffset = sub.b();
        widgetOffset = widgetOffset.b(widgetOffset.b() - this.a.b());
        return sub.a(widgetOffset);
    }
    
    @Override
    public boolean a(final J viewport, final int mx, final int my, final int delta) {
        if (super.a(viewport, mx, my, delta)) {
            return true;
        }
        if (this.c(viewport, mx, my)) {
            this.a.e(-delta);
            return true;
        }
        return false;
    }
    
    @Override
    public boolean a(final char typedChar, final int keyCode) {
        if (super.a(typedChar, keyCode)) {
            return true;
        }
        switch (keyCode) {
            case 200: {
                this.a.e(-4);
                return true;
            }
            case 208: {
                this.a.e(4);
                return true;
            }
            default: {
                return false;
            }
        }
    }
}
