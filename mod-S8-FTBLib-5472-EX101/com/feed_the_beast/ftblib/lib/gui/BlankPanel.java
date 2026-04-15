// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui;

public class BlankPanel extends Panel
{
    public String id;
    
    public BlankPanel(final Panel panel) {
        this(panel, "");
    }
    
    public BlankPanel(final Panel panel, final String _id) {
        super(panel);
        this.id = _id;
    }
    
    @Override
    public void clearWidgets() {
    }
    
    @Override
    public void addWidgets() {
    }
    
    @Override
    public void alignWidgets() {
    }
    
    @Override
    public String toString() {
        return this.id.isEmpty() ? super.toString() : this.id;
    }
}
