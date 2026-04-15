// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui;

import com.feed_the_beast.ftblib.lib.icon.Icon;
import com.feed_the_beast.ftbquests.quest.theme.property.ThemeProperties;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import com.feed_the_beast.ftblib.lib.gui.WidgetType;
import com.feed_the_beast.ftblib.lib.gui.Theme;

public class FTBQuestsTheme extends Theme
{
    public static final FTBQuestsTheme INSTANCE;
    
    public Color4I getContentColor(final WidgetType type) {
        if (type == WidgetType.DISABLED) {
            return ThemeProperties.DISABLED_TEXT_COLOR.get();
        }
        if (type == WidgetType.MOUSE_OVER) {
            return ThemeProperties.HOVER_TEXT_COLOR.get();
        }
        return ThemeProperties.TEXT_COLOR.get();
    }
    
    public void drawGui(final int x, final int y, final int w, final int h, final WidgetType type) {
        ThemeProperties.BACKGROUND.get().draw(x, y, w, h);
    }
    
    public void drawButton(final int x, final int y, final int w, final int h, final WidgetType type) {
        if (type == WidgetType.DISABLED) {
            ThemeProperties.DISABLED_BUTTON.get().draw(x, y, w, h);
        }
        else if (type == WidgetType.MOUSE_OVER) {
            ThemeProperties.HOVER_BUTTON.get().draw(x, y, w, h);
        }
        else {
            ThemeProperties.BUTTON.get().draw(x, y, w, h);
        }
    }
    
    public void drawContainerSlot(final int x, final int y, final int w, final int h) {
        ThemeProperties.CONTAINER_SLOT.get().draw(x, y, w, h);
    }
    
    public void drawPanelBackground(final int x, final int y, final int w, final int h) {
        ThemeProperties.PANEL.get().draw(x, y, w, h);
    }
    
    public void drawContextMenuBackground(final int x, final int y, final int w, final int h) {
        ThemeProperties.CONTEXT_MENU.get().draw(x, y, w, h);
    }
    
    public void drawScrollBarBackground(final int x, final int y, final int w, final int h, final WidgetType type) {
        ThemeProperties.SCROLL_BAR_BACKGROUND.get().draw(x, y, w, h);
    }
    
    public void drawScrollBar(final int x, final int y, final int w, final int h, final WidgetType type, final boolean vertical) {
        ThemeProperties.SCROLL_BAR.get().draw(x, y, w, h);
    }
    
    public void drawTextBox(final int x, final int y, final int w, final int h) {
        ThemeProperties.TEXT_BOX.get().draw(x, y, w, h);
    }
    
    static {
        INSTANCE = new FTBQuestsTheme();
    }
}
