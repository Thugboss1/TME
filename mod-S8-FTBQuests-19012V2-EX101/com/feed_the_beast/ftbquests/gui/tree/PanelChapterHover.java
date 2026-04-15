// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui.tree;

import net.minecraft.client.renderer.GlStateManager;
import com.feed_the_beast.ftblib.lib.gui.Theme;
import java.util.Iterator;
import com.feed_the_beast.ftblib.lib.gui.WidgetLayout;
import com.feed_the_beast.ftblib.lib.gui.Widget;
import com.feed_the_beast.ftbquests.quest.QuestData;
import com.feed_the_beast.ftbquests.quest.Chapter;
import com.feed_the_beast.ftblib.lib.gui.Panel;

public class PanelChapterHover extends Panel
{
    public final GuiQuestTree treeGui;
    public ButtonChapter chapter;
    public int type;
    
    public PanelChapterHover(final Panel panel) {
        super(panel);
        this.chapter = null;
        this.type = -1;
        this.treeGui = (GuiQuestTree)panel.getGui();
        this.setPosAndSize(-1, -1, 0, 0);
    }
    
    public void addWidgets() {
        if (this.chapter != null) {
            this.type = 0;
            for (final Chapter c : this.treeGui.file.chapters) {
                if (c.group == this.chapter.chapter && (this.treeGui.file.canEdit() || c.isVisible(this.treeGui.file.self))) {
                    if (this.widgets.isEmpty()) {
                        this.type = 1;
                        this.add((Widget)new ButtonExpandedChapter(this, this.chapter.chapter));
                    }
                    final ButtonExpandedChapter b = new ButtonExpandedChapter(this, c);
                    b.setX(20);
                    this.add((Widget)b);
                }
            }
            if (this.type == 0) {
                this.add((Widget)new ButtonExpandedChapter(this, this.chapter.chapter));
            }
            this.setHeight(this.align(WidgetLayout.VERTICAL));
            this.setWidth(Math.max(20, this.getContentWidth()));
            for (final Widget widget : this.widgets) {
                widget.setWidth(this.width - widget.posX);
            }
            this.setX(this.chapter.getX());
        }
        else {
            this.setPosAndSize(this.type = -1, -1, 0, 0);
        }
    }
    
    public int getY() {
        if (this.chapter != null) {
            this.treeGui.chapterPanel.setOffset(true);
            final int y = Math.min(this.chapter.getY() - 1, this.treeGui.height - this.height - 1);
            this.treeGui.chapterPanel.setOffset(false);
            return y;
        }
        return -1;
    }
    
    public void alignWidgets() {
    }
    
    public void drawBackground(final Theme theme, final int x, final int y, final int w, final int h) {
    }
    
    public void draw(final Theme theme, final int x, final int y, final int w, final int h) {
        if (this.type != -1) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(0.0f, 0.0f, 500.0f);
            super.draw(theme, x, y, w, h);
            GlStateManager.func_179121_F();
        }
    }
    
    public void tick() {
        if (!this.isMouseOverAnyWidget()) {
            ButtonChapter c = null;
            for (final Widget widget : this.treeGui.chapterPanel.widgets) {
                if (widget instanceof ButtonChapter && widget.isMouseOver()) {
                    c = (ButtonChapter)widget;
                }
            }
            if (this.chapter != c) {
                this.chapter = c;
                this.refreshWidgets();
            }
        }
        super.tick();
    }
}
