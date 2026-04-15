// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui.tree;

import com.feed_the_beast.ftblib.lib.gui.WidgetLayout;
import java.util.Iterator;
import com.feed_the_beast.ftbquests.quest.QuestData;
import com.feed_the_beast.ftbquests.quest.Chapter;
import com.feed_the_beast.ftblib.lib.gui.ColorWidget;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import com.feed_the_beast.ftbquests.quest.theme.property.ThemeProperties;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import com.feed_the_beast.ftblib.lib.gui.Widget;
import net.minecraftforge.fml.common.Loader;
import com.feed_the_beast.ftblib.lib.gui.Panel;

public class PanelChapters extends Panel
{
    public final GuiQuestTree treeGui;
    
    public PanelChapters(final Panel panel) {
        super(panel);
        this.treeGui = (GuiQuestTree)panel.getGui();
        this.setPosAndSize(0, 1, 20, 0);
    }
    
    public void addWidgets() {
        if (Loader.isModLoaded("ftbmoney")) {
            this.add((Widget)new ButtonOpenShop(this));
            final Color4I borderColor = ThemeProperties.WIDGET_BORDER.get(this.treeGui.selectedChapter);
            this.add(new ColorWidget((Panel)this, borderColor, (Color4I)null).setPosAndSize(1, 0, this.width - 2, 1));
        }
        final boolean canEdit = this.treeGui.file.canEdit();
        for (final Chapter chapter : this.treeGui.file.chapters) {
            if ((chapter.group == null || chapter.group.invalid) && (canEdit || chapter.isVisible(this.treeGui.file.self))) {
                this.add((Widget)new ButtonChapter(this, chapter));
            }
        }
        if (canEdit) {
            this.add((Widget)new ButtonAddChapter(this));
        }
    }
    
    public void alignWidgets() {
        this.setHeight(this.treeGui.height - 2);
        this.align(WidgetLayout.VERTICAL);
    }
}
