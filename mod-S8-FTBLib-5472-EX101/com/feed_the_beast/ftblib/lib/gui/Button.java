// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui;

import javax.annotation.Nullable;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftblib.lib.icon.Icon;

public abstract class Button extends Widget
{
    protected String title;
    protected Icon icon;
    
    public Button(final Panel panel) {
        super(panel);
        this.title = "";
        this.icon = Icon.EMPTY;
        this.setSize(16, 16);
    }
    
    public Button(final Panel panel, final String t, final Icon i) {
        this(panel);
        this.icon = i;
        this.title = t;
    }
    
    @Override
    public String getTitle() {
        return this.title;
    }
    
    public Button setTitle(final String s) {
        this.title = s;
        return this;
    }
    
    public Button setIcon(final Icon i) {
        this.icon = i;
        return this;
    }
    
    public void drawBackground(final Theme theme, final int x, final int y, final int w, final int h) {
        theme.drawButton(x, y, w, h, this.getWidgetType());
    }
    
    public void drawIcon(final Theme theme, final int x, final int y, final int w, final int h) {
        this.icon.draw(x, y, w, h);
    }
    
    @Override
    public void draw(final Theme theme, final int x, final int y, final int w, final int h) {
        final int s = (h >= 16) ? 16 : 8;
        this.drawBackground(theme, x, y, w, h);
        this.drawIcon(theme, x + (w - s) / 2, y + (h - s) / 2, s, s);
    }
    
    @Override
    public boolean mousePressed(final MouseButton button) {
        if (this.isMouseOver()) {
            if (this.getWidgetType() != WidgetType.DISABLED) {
                this.onClicked(button);
            }
            return true;
        }
        return false;
    }
    
    public abstract void onClicked(final MouseButton p0);
    
    @Nullable
    @Override
    public Object getIngredientUnderMouse() {
        return new WrappedIngredient(this.icon.getIngredient()).tooltip();
    }
}
