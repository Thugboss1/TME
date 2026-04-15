// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui;

public class WidgetVerticalSpace extends Widget
{
    public WidgetVerticalSpace(final Panel p, final int h) {
        super(p);
        this.setSize(1, h);
    }
    
    @Override
    public boolean isEnabled() {
        return false;
    }
    
    @Override
    public boolean shouldDraw() {
        return false;
    }
}
