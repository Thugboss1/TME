// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui.widget;

public enum ClickAction
{
    NOTHING((WidgetClickHandler)null), 
    URL((WidgetClickHandler)new WidgetUrlClickHandler());
    
    public final WidgetClickHandler clickHandler;
    
    private ClickAction(final WidgetClickHandler clickHandler) {
        this.clickHandler = clickHandler;
    }
}
