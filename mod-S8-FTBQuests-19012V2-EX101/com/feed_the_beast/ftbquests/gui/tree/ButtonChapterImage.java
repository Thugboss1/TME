// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui.tree;

import net.minecraft.command.ICommandSender;
import net.minecraft.client.renderer.GlStateManager;
import com.feed_the_beast.ftblib.lib.gui.Theme;
import java.util.Iterator;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftbquests.net.edit.MessageEditObject;
import net.minecraft.util.text.TextFormatting;
import java.util.List;
import com.feed_the_beast.ftbquests.quest.Movable;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import com.feed_the_beast.ftblib.lib.gui.misc.GuiEditConfig;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.feed_the_beast.ftbquests.quest.theme.property.ThemeProperties;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftblib.lib.gui.ContextMenuItem;
import java.util.ArrayList;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import com.feed_the_beast.ftbquests.quest.ChapterImage;
import com.feed_the_beast.ftblib.lib.gui.Button;

public class ButtonChapterImage extends Button
{
    public GuiQuestTree treeGui;
    public ChapterImage chapterImage;
    
    public ButtonChapterImage(final Panel panel, final ChapterImage i) {
        super(panel, "", i.image);
        this.treeGui = (GuiQuestTree)panel.getGui();
        this.setSize(20, 20);
        this.chapterImage = i;
    }
    
    public boolean checkMouseOver(final int mouseX, final int mouseY) {
        return this.treeGui.questPanel.mouseOverQuest == null && !this.treeGui.movingObjects && !this.treeGui.viewQuestPanel.isMouseOver() && !this.treeGui.chapterHoverPanel.isMouseOverAnyWidget() && (!this.chapterImage.click.isEmpty() || this.treeGui.file.canEdit()) && super.checkMouseOver(mouseX, mouseY);
    }
    
    public boolean mousePressed(final MouseButton button) {
        if (this.isMouseOver() && (!this.chapterImage.click.isEmpty() || (this.treeGui.file.canEdit() && !button.isLeft()))) {
            this.onClicked(button);
            return true;
        }
        return false;
    }
    
    public void onClicked(final MouseButton button) {
        if (this.treeGui.file.canEdit() && button.isRight()) {
            final List<ContextMenuItem> contextMenu = new ArrayList<ContextMenuItem>();
            contextMenu.add(new ContextMenuItem(I18n.func_135052_a("selectServer.edit", new Object[0]), (Icon)ThemeProperties.EDIT_ICON.get(), () -> {
                final ConfigGroup group = ConfigGroup.newGroup("ftbquests");
                this.chapterImage.getConfig(group.getGroup("chapter").getGroup("image"));
                new GuiEditConfig(group, (group1, sender) -> new MessageEditObject(this.chapterImage.chapter).sendToServer()).openGui();
                return;
            }));
            contextMenu.add(new ContextMenuItem(I18n.func_135052_a("gui.move", new Object[0]), (Icon)ThemeProperties.MOVE_UP_ICON.get(this.chapterImage.chapter), () -> {
                this.treeGui.movingObjects = true;
                this.treeGui.selectedObjects.clear();
                this.treeGui.toggleSelected(this.chapterImage);
                return;
            }) {
                public void addMouseOverText(final List<String> list) {
                    list.add(TextFormatting.DARK_GRAY + I18n.func_135052_a("ftbquests.gui.move_tooltip", new Object[0]));
                }
            });
            contextMenu.add(new ContextMenuItem(I18n.func_135052_a("selectServer.delete", new Object[0]), (Icon)ThemeProperties.DELETE_ICON.get(), () -> {
                this.chapterImage.chapter.images.remove(this.chapterImage);
                new MessageEditObject(this.chapterImage.chapter).sendToServer();
                return;
            }).setYesNo(I18n.func_135052_a("delete_item", new Object[] { this.chapterImage.image.toString() })));
            this.getGui().openContextMenu((List)contextMenu);
        }
        else if (button.isLeft()) {
            if (!this.chapterImage.click.isEmpty()) {
                GuiHelper.playClickSound();
                this.handleClick(this.chapterImage.click);
            }
        }
        else if (this.treeGui.file.canEdit() && button.isMiddle()) {
            if (!this.treeGui.selectedObjects.contains(this.chapterImage)) {
                this.treeGui.toggleSelected(this.chapterImage);
            }
            this.treeGui.movingObjects = true;
        }
    }
    
    public void addMouseOverText(final List<String> list) {
        for (final String s : this.chapterImage.hover) {
            if (s.startsWith("{") && s.endsWith("}")) {
                list.add(I18n.func_135052_a(s.substring(1, s.length() - 1), new Object[0]));
            }
            else {
                list.add(s);
            }
        }
    }
    
    public boolean shouldDraw() {
        return false;
    }
    
    public void draw(final Theme theme, final int x, final int y, final int w, final int h) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)(int)(x + w / 2.0), (float)(int)(y + h / 2.0), 0.0f);
        GlStateManager.func_179114_b((float)this.chapterImage.rotation, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179139_a(w / 2.0, h / 2.0, 1.0);
        this.chapterImage.image.draw(-1, -1, 2, 2);
        GlStateManager.func_179121_F();
    }
}
