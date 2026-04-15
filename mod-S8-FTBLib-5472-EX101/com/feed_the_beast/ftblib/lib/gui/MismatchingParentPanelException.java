// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui;

public class MismatchingParentPanelException extends IllegalArgumentException
{
    public final Panel panel;
    public final Widget widget;
    
    public MismatchingParentPanelException(final Panel p, final Widget w) {
        super("Widget's parent panel [" + w.parent + "] doesn't match the panel it was added to! [" + p + "]");
        this.panel = p;
        this.widget = w;
    }
}
