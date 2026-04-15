// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.smit01;

import com.feed_the_beast.ftblib.lib.gui.Widget;
import com.feed_the_beast.ftblib.lib.gui.ContextMenuItem;
import java.util.List;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import com.feed_the_beast.ftblib.lib.gui.ContextMenu;

public class CustomContextMenu extends ContextMenu
{
    public CustomContextMenu(final Panel panel, final List<ContextMenuItem> i) {
        super(panel, (List)i);
    }
    
    public void alignWidgets() {
        this.setWidth(0);
        int heightWidgets = 0;
        for (int i = 0; i < this.widgets.size(); ++i) {
            final Widget widget = this.widgets.get(i);
            this.setWidth(Math.max(this.width, widget.width));
            widget.setX(3);
            widget.setWidth(this.width);
            widget.setY(widget.height * i);
            heightWidgets += widget.height;
        }
        this.setWidth(this.width + 6);
        this.setHeight(Math.min(220, heightWidgets));
    }
    
    public boolean mouseScrolled(final int scroll) {
        this.setOffset(true);
        for (int i = this.widgets.size() - 1; i >= 0; --i) {
            final Widget widget = this.widgets.get(i);
            if (widget.isEnabled() && widget.mouseScrolled(scroll)) {
                this.setOffset(false);
                return true;
            }
        }
        this.setOffset(false);
        this.scrollPanel(scroll);
        return true;
    }
}
