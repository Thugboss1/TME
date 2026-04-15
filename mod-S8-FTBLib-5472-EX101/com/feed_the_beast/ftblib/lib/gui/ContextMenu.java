// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui;

import com.feed_the_beast.ftblib.lib.icon.Color4I;
import net.minecraft.client.renderer.GlStateManager;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import java.util.Iterator;
import java.util.List;

public class ContextMenu extends Panel
{
    public final List<ContextMenuItem> items;
    public boolean hasIcons;
    
    public ContextMenu(final Panel panel, final List<ContextMenuItem> i) {
        super(panel);
        this.items = i;
        this.hasIcons = false;
        for (final ContextMenuItem item : this.items) {
            if (!item.icon.isEmpty()) {
                this.hasIcons = true;
                break;
            }
        }
    }
    
    @Override
    public void addWidgets() {
        for (final ContextMenuItem item : this.items) {
            this.add(item.createWidget(this));
        }
    }
    
    @Override
    public boolean mousePressed(final MouseButton button) {
        final boolean b = super.mousePressed(button);
        if (!b && !this.isMouseOver()) {
            this.closeContextMenu();
            return true;
        }
        return b;
    }
    
    @Override
    public void alignWidgets() {
        this.setWidth(0);
        for (final Widget widget : this.widgets) {
            this.setWidth(Math.max(this.width, widget.width));
        }
        for (final Widget widget : this.widgets) {
            widget.setX(3);
            widget.setWidth(this.width);
        }
        this.setWidth(this.width + 6);
        this.setHeight(this.align(new WidgetLayout.Vertical(3, 1, 3)));
    }
    
    @Override
    public void drawBackground(final Theme theme, final int x, final int y, final int w, final int h) {
        theme.drawContextMenuBackground(x, y, w, h);
    }
    
    @Override
    public void draw(final Theme theme, final int x, final int y, final int w, final int h) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.0f, 0.0f, 900.0f);
        super.draw(theme, x, y, w, h);
        GlStateManager.func_179121_F();
    }
    
    public static class CButton extends Button
    {
        public final ContextMenu contextMenu;
        public final ContextMenuItem item;
        
        public CButton(final ContextMenu panel, final ContextMenuItem i) {
            super(panel, i.title, i.icon);
            this.contextMenu = panel;
            this.item = i;
            this.setSize(panel.getGui().getTheme().getStringWidth(this.item.title) + (this.contextMenu.hasIcons ? 14 : 4), 12);
        }
        
        @Override
        public void addMouseOverText(final List<String> list) {
            this.item.addMouseOverText(list);
        }
        
        @Override
        public WidgetType getWidgetType() {
            return this.item.enabled.getAsBoolean() ? super.getWidgetType() : WidgetType.DISABLED;
        }
        
        @Override
        public void drawIcon(final Theme theme, final int x, final int y, final int w, final int h) {
            this.item.drawIcon(theme, x, y, w, h);
        }
        
        @Override
        public void draw(final Theme theme, final int x, final int y, final int w, final int h) {
            if (this.contextMenu.hasIcons) {
                this.drawIcon(theme, x + 1, y + 2, 8, 8);
                theme.drawString(this.getTitle(), x + 11, y + 2, theme.getContentColor(this.getWidgetType()), 2);
            }
            else {
                theme.drawString(this.getTitle(), x + 2, y + 2, theme.getContentColor(this.getWidgetType()), 2);
            }
        }
        
        @Override
        public void onClicked(final MouseButton button) {
            GuiHelper.playClickSound();
            if (this.item.yesNoText.isEmpty()) {
                this.item.onClicked(this.contextMenu, button);
            }
            else {
                this.getGui().openYesNo(this.item.yesNoText, "", () -> this.item.onClicked(this.contextMenu, button));
            }
        }
    }
    
    public static class CSeperator extends Button
    {
        public CSeperator(final Panel panel) {
            super(panel);
            this.setHeight(5);
        }
        
        @Override
        public void draw(final Theme theme, final int x, final int y, final int w, final int h) {
            Color4I.WHITE.withAlpha(130).draw(x + 2, y + 2, this.parent.width - 10, 1);
        }
        
        @Override
        public void onClicked(final MouseButton button) {
        }
    }
}
