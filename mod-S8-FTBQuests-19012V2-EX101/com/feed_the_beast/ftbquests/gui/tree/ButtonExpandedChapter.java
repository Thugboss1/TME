// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui.tree;

import javax.annotation.Nullable;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import com.feed_the_beast.ftblib.lib.gui.WidgetType;
import com.feed_the_beast.ftblib.lib.gui.Theme;
import java.util.Collection;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import com.feed_the_beast.ftblib.lib.gui.IOpenableGui;
import com.feed_the_beast.ftbquests.net.edit.MessageMoveChapter;
import com.feed_the_beast.ftbquests.quest.theme.property.ThemeProperties;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftblib.lib.gui.ContextMenuItem;
import com.feed_the_beast.ftbquests.quest.QuestObject;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import java.util.Iterator;
import com.feed_the_beast.ftbquests.client.FTBQuestsClient;
import java.util.ArrayList;
import net.minecraft.util.text.TextFormatting;
import com.feed_the_beast.ftbquests.quest.QuestData;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import java.util.List;
import com.feed_the_beast.ftbquests.quest.Chapter;
import com.feed_the_beast.ftblib.lib.gui.SimpleTextButton;

public class ButtonExpandedChapter extends SimpleTextButton
{
    public final GuiQuestTree treeGui;
    public final Chapter chapter;
    public List<String> description;
    
    public ButtonExpandedChapter(final Panel panel, final Chapter c) {
        super(panel, c.getTitle(), c.getIcon());
        this.treeGui = (GuiQuestTree)this.getGui();
        this.chapter = c;
        if (this.treeGui.file.self != null) {
            final int p = c.getRelativeProgress(this.treeGui.file.self);
            if (p > 0 && p < 100) {
                this.setTitle(this.getTitle() + " " + TextFormatting.DARK_GREEN + p + "%");
            }
        }
        this.description = new ArrayList<String>();
        for (final String v : this.chapter.subtitle) {
            this.description.add(TextFormatting.GRAY + FTBQuestsClient.addI18nAndColors(v));
        }
    }
    
    public boolean checkMouseOver(final int mouseX, final int mouseY) {
        return !this.treeGui.viewQuestPanel.isMouseOver() && super.checkMouseOver(mouseX, mouseY);
    }
    
    public void onClicked(final MouseButton button) {
        if (this.treeGui.file.canEdit() || !this.chapter.quests.isEmpty()) {
            GuiHelper.playClickSound();
            if (this.treeGui.selectedChapter != this.chapter) {
                this.treeGui.open(this.chapter, false);
            }
        }
        if (this.treeGui.file.canEdit() && button.isRight()) {
            final List<ContextMenuItem> contextMenu = new ArrayList<ContextMenuItem>();
            contextMenu.add(new ContextMenuItem(I18n.func_135052_a("gui.move", new Object[0]), (Icon)ThemeProperties.MOVE_UP_ICON.get(), () -> new MessageMoveChapter(this.chapter.id, true).sendToServer()).setEnabled(() -> this.chapter.getIndex() > 0).setCloseMenu(false));
            contextMenu.add(new ContextMenuItem(I18n.func_135052_a("gui.move", new Object[0]), (Icon)ThemeProperties.MOVE_DOWN_ICON.get(), () -> new MessageMoveChapter(this.chapter.id, false).sendToServer()).setEnabled(() -> this.chapter.getIndex() < this.treeGui.file.chapters.size() - 1).setCloseMenu(false));
            contextMenu.add(ContextMenuItem.SEPARATOR);
            GuiQuestTree.addObjectMenuItems(contextMenu, (IOpenableGui)this.treeGui, this.chapter);
            this.treeGui.openContextMenu((List)contextMenu);
        }
    }
    
    public void addMouseOverText(final List<String> list) {
        list.addAll(this.description);
    }
    
    public void drawBackground(final Theme theme, final int x, final int y, final int w, final int h) {
        theme.drawGui(x, y, w, h, WidgetType.NORMAL);
        if (this.isMouseOver()) {
            ThemeProperties.WIDGET_BACKGROUND.get().draw(x, y, w - 1, h);
        }
        if (this.parent.widgets.size() > 1) {
            if (this.parent.widgets.get(0) == this) {
                theme.drawButton(x, y, w, h, WidgetType.NORMAL);
            }
            else {
                final Color4I borderColor = ThemeProperties.WIDGET_BORDER.get(this.treeGui.selectedChapter);
                borderColor.draw(x + w - 1, y, 1, h);
                if (this.parent.widgets.get(this.parent.widgets.size() - 1) == this) {
                    borderColor.draw(x, y + h - 1, w - 1, h);
                }
            }
        }
        else {
            GuiHelper.drawHollowRect(x, y, w, h, (Color4I)ThemeProperties.WIDGET_BORDER.get(), false);
        }
    }
    
    public void draw(final Theme theme, final int x, final int y, final int w, final int h) {
        super.draw(theme, x, y, w, h);
        final int w2 = 20;
        if (this.chapter.hasUnclaimedRewards(Minecraft.func_71410_x().field_71439_g.func_110124_au(), this.treeGui.file.self, true)) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(0.0f, 0.0f, 450.0f);
            ThemeProperties.ALERT_ICON.get().draw(x + w2 - 7, y + 3, 6, 6);
            GlStateManager.func_179121_F();
        }
        else if (this.chapter.isComplete(this.treeGui.file.self)) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(0.0f, 0.0f, 450.0f);
            ThemeProperties.CHECK_ICON.get().draw(x + w2 - 8, y + 2, 8, 8);
            GlStateManager.func_179121_F();
        }
    }
    
    @Nullable
    public Object getIngredientUnderMouse() {
        return this.icon.getIngredient();
    }
}
