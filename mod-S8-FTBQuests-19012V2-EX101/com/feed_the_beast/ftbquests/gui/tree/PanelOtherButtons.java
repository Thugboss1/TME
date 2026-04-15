// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui.tree;

import com.feed_the_beast.ftblib.lib.gui.Panel;

public abstract class PanelOtherButtons extends Panel
{
    public final GuiQuestTree treeGui;
    
    public PanelOtherButtons(final Panel panel) {
        super(panel);
        this.treeGui = (GuiQuestTree)panel.getGui();
        this.setWidth(20);
    }
}
