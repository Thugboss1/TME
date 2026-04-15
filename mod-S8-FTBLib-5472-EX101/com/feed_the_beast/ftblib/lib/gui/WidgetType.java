// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui;

public enum WidgetType
{
    NORMAL, 
    MOUSE_OVER, 
    DISABLED;
    
    public static WidgetType mouseOver(final boolean mouseOver) {
        return mouseOver ? WidgetType.MOUSE_OVER : WidgetType.NORMAL;
    }
}
