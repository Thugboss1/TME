// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui.tree;

import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import com.feed_the_beast.ftbquests.quest.theme.property.ThemeProperties;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import com.feed_the_beast.ftblib.lib.gui.Theme;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import com.feed_the_beast.ftblib.lib.gui.Button;

public abstract class ButtonTab extends Button
{
    public final GuiQuestTree treeGui;
    
    public ButtonTab(final Panel panel, final String title, final Icon icon) {
        super(panel, title, icon);
        this.treeGui = (GuiQuestTree)panel.getGui();
        this.setSize(20, 18);
    }
    
    public void draw(final Theme theme, final int x, final int y, final int w, final int h) {
        this.icon.draw(x + (w - 16) / 2, y + (h - 16) / 2, 16, 16);
        if (this.isMouseOver()) {
            final Color4I backgroundColor = ThemeProperties.WIDGET_BACKGROUND.get(this.treeGui.selectedChapter);
            backgroundColor.draw(x + 1, y, w - 2, h);
        }
    }
}
