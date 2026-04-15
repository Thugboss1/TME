// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui.widget;

import xaero.common.gui.widget.render.TextWidgetRenderer;
import xaero.common.gui.widget.loader.TextWidgetLoader;
import xaero.common.gui.widget.init.ButtonWidgetInitializer;
import xaero.common.gui.widget.loader.ButtonWidgetLoader;
import xaero.common.gui.widget.render.ImageWidgetRenderer;
import xaero.common.gui.widget.loader.ImageWidgetLoader;
import xaero.common.gui.widget.init.WidgetInitializer;
import xaero.common.gui.widget.render.WidgetRenderer;
import xaero.common.gui.widget.loader.WidgetLoader;

public enum WidgetType
{
    IMAGE((WidgetLoader)new ImageWidgetLoader(), (WidgetRenderer)new ImageWidgetRenderer(), (WidgetInitializer)null), 
    BUTTON((WidgetLoader)new ButtonWidgetLoader(), (WidgetRenderer)null, (WidgetInitializer)new ButtonWidgetInitializer()), 
    TEXT((WidgetLoader)new TextWidgetLoader(), (WidgetRenderer)new TextWidgetRenderer(), (WidgetInitializer)null);
    
    public final WidgetLoader widgetLoader;
    public final WidgetRenderer widgetRenderer;
    public final WidgetInitializer widgetInit;
    
    private WidgetType(final WidgetLoader widgetLoader, final WidgetRenderer widgetRenderer, final WidgetInitializer widgetInit) {
        this.widgetLoader = widgetLoader;
        this.widgetRenderer = widgetRenderer;
        this.widgetInit = widgetInit;
    }
}
