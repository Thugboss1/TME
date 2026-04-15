// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui;

import java.util.List;
import com.feed_the_beast.ftblib.lib.icon.Icon;

public abstract class SimpleTextButton extends Button
{
    public SimpleTextButton(final Panel panel, final String txt, final Icon icon) {
        super(panel, txt, icon);
        this.setWidth(panel.getGui().getTheme().getStringWidth(txt) + (this.hasIcon() ? 28 : 8));
        this.setHeight(20);
    }
    
    @Override
    public SimpleTextButton setTitle(final String txt) {
        super.setTitle(txt);
        this.setWidth(this.getGui().getTheme().getStringWidth(this.getTitle()) + (this.hasIcon() ? 28 : 8));
        return this;
    }
    
    public boolean renderTitleInCenter() {
        return false;
    }
    
    @Override
    public Object getIngredientUnderMouse() {
        return this.icon.getIngredient();
    }
    
    public boolean hasIcon() {
        return !this.icon.isEmpty();
    }
    
    @Override
    public void addMouseOverText(final List<String> list) {
        if (this.getGui().getTheme().getStringWidth(this.getTitle()) + (this.hasIcon() ? 28 : 8) > this.width) {
            list.add(this.getTitle());
        }
    }
    
    @Override
    public void draw(final Theme theme, final int x, final int y, final int w, final int h) {
        this.drawBackground(theme, x, y, w, h);
        final int s = (h >= 16) ? 16 : 8;
        final int off = (h - s) / 2;
        String title = this.getTitle();
        int textX = x;
        final int textY = y + (h - theme.getFontHeight() + 1) / 2;
        int sw = theme.getStringWidth(title);
        final int mw = w - (this.hasIcon() ? (off + s) : 0) - 6;
        if (sw > mw) {
            sw = mw;
            title = theme.trimStringToWidth(title, mw);
        }
        if (this.renderTitleInCenter()) {
            textX += (mw - sw + 6) / 2;
        }
        else {
            textX += 4;
        }
        if (this.hasIcon()) {
            this.drawIcon(theme, x + off, y + off, s, s);
            textX += off + s;
        }
        theme.drawString(title, textX, textY, theme.getContentColor(this.getWidgetType()), 2);
    }
}
