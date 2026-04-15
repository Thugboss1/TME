// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui.tree;

import com.feed_the_beast.ftblib.lib.gui.WidgetLayout;
import com.feed_the_beast.ftblib.lib.gui.Widget;
import com.feed_the_beast.ftblib.lib.gui.Panel;

public class PanelOtherButtonsBottom extends PanelOtherButtons
{
    public PanelOtherButtonsBottom(final Panel panel) {
        super(panel);
    }
    
    public void addWidgets() {
        this.add((Widget)new ButtonAutopin(this));
        this.add((Widget)new ButtonSupport(this));
        if (this.treeGui.file.canEdit()) {
            this.add((Widget)new ButtonEditSettings(this));
        }
    }
    
    public void alignWidgets() {
        this.setHeight(this.align(WidgetLayout.VERTICAL));
        this.setPos(this.treeGui.width - this.width, this.treeGui.height - this.height - 1);
    }
}
