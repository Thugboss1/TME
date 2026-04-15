// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui.tree;

import net.minecraft.client.renderer.GlStateManager;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import com.feed_the_beast.ftblib.lib.gui.Theme;
import net.minecraft.client.Minecraft;
import com.feed_the_beast.ftbquests.quest.QuestData;
import javax.annotation.Nullable;
import com.feed_the_beast.ftbquests.quest.task.Task;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import java.util.Collection;
import com.feed_the_beast.ftbquests.quest.reward.Reward;
import com.feed_the_beast.ftbquests.texteditor.TextEditorFrame;
import com.feed_the_beast.ftblib.lib.gui.GuiIcons;
import net.minecraft.util.text.TextFormatting;
import com.feed_the_beast.ftbquests.net.edit.MessageEditObject;
import com.feed_the_beast.ftbquests.quest.ChapterImage;
import com.feed_the_beast.ftbquests.client.ClientQuestFile;
import java.util.List;
import com.feed_the_beast.ftblib.lib.gui.IOpenableGui;
import com.feed_the_beast.ftbquests.net.edit.MessageCreateObject;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftbquests.quest.reward.RewardType;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import com.feed_the_beast.ftbquests.quest.Movable;
import com.feed_the_beast.ftbquests.quest.theme.property.ThemeProperties;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftblib.lib.gui.ContextMenuItem;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import java.util.Iterator;
import com.feed_the_beast.ftblib.lib.gui.Widget;
import com.feed_the_beast.ftbquests.quest.QuestObject;
import java.util.ArrayList;
import com.feed_the_beast.ftblib.lib.client.PixelBuffer;
import com.feed_the_beast.ftbquests.quest.QuestShape;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import com.feed_the_beast.ftbquests.quest.Quest;
import com.feed_the_beast.ftblib.lib.gui.Button;

public class ButtonQuest extends Button
{
    public GuiQuestTree treeGui;
    public Quest quest;
    public ButtonQuest[] dependencies;
    
    public ButtonQuest(final Panel panel, final Quest q) {
        super(panel, q.getTitle(), q.getIcon());
        this.dependencies = null;
        this.treeGui = (GuiQuestTree)panel.getGui();
        this.setSize(20, 20);
        this.quest = q;
    }
    
    public boolean checkMouseOver(final int mouseX, final int mouseY) {
        return !this.treeGui.movingObjects && !this.treeGui.viewQuestPanel.isMouseOver() && !this.treeGui.chapterHoverPanel.isMouseOverAnyWidget() && super.checkMouseOver(mouseX, mouseY);
    }
    
    public void updateMouseOver(final int mouseX, final int mouseY) {
        super.updateMouseOver(mouseX, mouseY);
        if (this.treeGui.questPanel.mouseOverQuest != null && this.treeGui.questPanel.mouseOverQuest != this) {
            this.isMouseOver = false;
        }
        if (this.isMouseOver) {
            final QuestShape shape = QuestShape.get(this.quest.getShape());
            final int ax = this.getX();
            final int ay = this.getY();
            final double relX = (mouseX - ax) / (double)this.width;
            final double relY = (mouseY - ay) / (double)this.height;
            final PixelBuffer pixelBuffer = shape.getShapePixels();
            final int rx = (int)(relX * pixelBuffer.getWidth());
            final int ry = (int)(relY * pixelBuffer.getHeight());
            if (rx < 0 || ry < 0 || rx >= pixelBuffer.getWidth() || ry >= pixelBuffer.getHeight()) {
                this.isMouseOver = false;
            }
            else {
                final int a = pixelBuffer.getRGB(rx, ry) >> 24 & 0xFF;
                if (a < 5) {
                    this.isMouseOver = false;
                }
            }
        }
        if (this.isMouseOver && this.treeGui.questPanel.mouseOverQuest == null) {
            this.treeGui.questPanel.mouseOverQuest = this;
        }
    }
    
    public ButtonQuest[] getDependencies() {
        if (this.dependencies == null) {
            final ArrayList<ButtonQuest> list = new ArrayList<ButtonQuest>();
            for (final QuestObject dependency : this.quest.dependencies) {
                if (!dependency.invalid && dependency instanceof Quest) {
                    for (final Widget widget : this.treeGui.questPanel.widgets) {
                        if (widget instanceof ButtonQuest && dependency == ((ButtonQuest)widget).quest) {
                            list.add((ButtonQuest)widget);
                        }
                    }
                }
            }
            this.dependencies = list.toArray(new ButtonQuest[0]);
        }
        return this.dependencies;
    }
    
    public void onClicked(final MouseButton button) {
        GuiHelper.playClickSound();
        if (this.treeGui.file.canEdit() && button.isRight()) {
            final List<ContextMenuItem> contextMenu = new ArrayList<ContextMenuItem>();
            if (!this.treeGui.selectedObjects.isEmpty()) {
                if (!this.treeGui.selectedObjects.contains(this.quest)) {
                    contextMenu.add(new ContextMenuItem(I18n.func_135052_a("ftbquests.gui.add_dependencies", new Object[0]), (Icon)ThemeProperties.ADD_ICON.get(), () -> {
                        this.treeGui.selectedObjects.iterator();
                        final Iterator iterator;
                        while (iterator.hasNext()) {
                            final Movable q = iterator.next();
                            if (q instanceof Quest) {
                                this.editDependency(this.quest, (QuestObject)q, true);
                            }
                        }
                        return;
                    }));
                    contextMenu.add(new ContextMenuItem(I18n.func_135052_a("ftbquests.gui.remove_dependencies", new Object[0]), (Icon)ThemeProperties.DELETE_ICON.get(), () -> {
                        this.treeGui.selectedObjects.iterator();
                        final Iterator iterator2;
                        while (iterator2.hasNext()) {
                            final Movable q2 = iterator2.next();
                            if (q2 instanceof Quest) {
                                this.editDependency(this.quest, (QuestObject)q2, false);
                            }
                        }
                        return;
                    }));
                    contextMenu.add(new ContextMenuItem(I18n.func_135052_a("ftbquests.gui.add_dependencies_self", new Object[0]), (Icon)ThemeProperties.ADD_ICON.get(), () -> {
                        this.treeGui.selectedObjects.iterator();
                        final Iterator iterator3;
                        while (iterator3.hasNext()) {
                            final Movable q3 = iterator3.next();
                            if (q3 instanceof Quest) {
                                this.editDependency((Quest)q3, this.quest, true);
                            }
                        }
                        return;
                    }));
                    contextMenu.add(new ContextMenuItem(I18n.func_135052_a("ftbquests.gui.remove_dependencies_self", new Object[0]), (Icon)ThemeProperties.DELETE_ICON.get(), () -> {
                        this.treeGui.selectedObjects.iterator();
                        final Iterator iterator4;
                        while (iterator4.hasNext()) {
                            final Movable q4 = iterator4.next();
                            if (q4 instanceof Quest) {
                                this.editDependency((Quest)q4, this.quest, false);
                            }
                        }
                        return;
                    }));
                }
                else {
                    contextMenu.add(new ContextMenuItem(I18n.func_135052_a("ftbquests.gui.add_reward_all", new Object[0]), (Icon)ThemeProperties.ADD_ICON.get(this.quest), () -> {
                        final List<ContextMenuItem> contextMenu2 = new ArrayList<ContextMenuItem>();
                        RewardType.getRegistry().iterator();
                        final Iterator iterator5;
                        while (iterator5.hasNext()) {
                            final RewardType type = iterator5.next();
                            contextMenu2.add(new ContextMenuItem(type.getDisplayName(), type.getIcon(), () -> {
                                GuiHelper.playClickSound();
                                type.getGuiProvider().openCreationGui((IOpenableGui)this, this.quest, reward -> {
                                    this.treeGui.selectedObjects.iterator();
                                    final Iterator iterator6;
                                    while (iterator6.hasNext()) {
                                        final Movable movable = iterator6.next();
                                        if (movable instanceof Quest) {
                                            final Reward r = type.provider.create((Quest)movable);
                                            final NBTTagCompound nbt1 = new NBTTagCompound();
                                            reward.writeData(nbt1);
                                            r.readData(nbt1);
                                            final NBTTagCompound extra = new NBTTagCompound();
                                            extra.func_74778_a("type", type.getTypeForNBT());
                                            new MessageCreateObject(r, extra).sendToServer();
                                        }
                                    }
                                });
                                return;
                            }));
                        }
                        this.getGui().openContextMenu((List)contextMenu2);
                        return;
                    }));
                    contextMenu.add(new ContextMenuItem(I18n.func_135052_a("selectServer.delete", new Object[0]), (Icon)ThemeProperties.DELETE_ICON.get(this.quest), () -> {
                        this.treeGui.selectedObjects.forEach(q -> {
                            if (q instanceof Quest) {
                                ClientQuestFile.INSTANCE.deleteObject(((Quest)q).id);
                            }
                            else if (q instanceof ChapterImage) {
                                ((ChapterImage)q).chapter.images.remove(q);
                                new MessageEditObject(((ChapterImage)q).chapter).sendToServer();
                            }
                            return;
                        });
                        this.treeGui.selectedObjects.clear();
                        return;
                    }).setYesNo(I18n.func_135052_a("delete_item", new Object[] { I18n.func_135052_a("ftbquests.quests", new Object[0]) + " [" + this.treeGui.selectedObjects.size() + "]" })));
                }
                contextMenu.add(ContextMenuItem.SEPARATOR);
                contextMenu.add(new ContextMenuItem(TextFormatting.GRAY + "Ctrl+A to select all quests", GuiIcons.INFO, (Runnable)null));
                contextMenu.add(new ContextMenuItem(TextFormatting.GRAY + "Ctrl+D to deselect all quests", GuiIcons.INFO, (Runnable)null));
                contextMenu.add(new ContextMenuItem(TextFormatting.GRAY + "Ctrl+Arrow Key to move selected quests", GuiIcons.INFO, (Runnable)null));
            }
            else {
                contextMenu.add(new ContextMenuItem(I18n.func_135052_a("gui.move", new Object[0]), (Icon)ThemeProperties.MOVE_UP_ICON.get(this.quest), () -> {
                    this.treeGui.movingObjects = true;
                    this.treeGui.selectedObjects.clear();
                    this.treeGui.toggleSelected(this.quest);
                    return;
                }) {
                    public void addMouseOverText(final List<String> list) {
                        list.add(TextFormatting.DARK_GRAY + I18n.func_135052_a("ftbquests.gui.move_tooltip", new Object[0]));
                    }
                });
                contextMenu.add(new ContextMenuItem(I18n.func_135052_a("ftbquests.gui.edit_text", new Object[0]), GuiIcons.INFO, () -> TextEditorFrame.open(this.quest)));
                contextMenu.add(ContextMenuItem.SEPARATOR);
                GuiQuestTree.addObjectMenuItems(contextMenu, (IOpenableGui)this.getGui(), this.quest);
            }
            this.getGui().openContextMenu((List)contextMenu);
        }
        else if (button.isLeft()) {
            if (isCtrlKeyDown() && this.treeGui.file.canEdit()) {
                if (this.treeGui.getViewedQuest() != null) {
                    this.treeGui.closeQuest();
                }
                this.treeGui.toggleSelected(this.quest);
            }
            else if (!this.quest.guidePage.isEmpty() && this.quest.tasks.isEmpty() && this.quest.rewards.isEmpty() && this.quest.getDescription().length == 0) {
                this.handleClick("guide", this.quest.guidePage);
            }
            else if (this.quest.customClick.isEmpty() || !this.handleClick(this.quest.customClick)) {
                this.treeGui.open(this.quest, false);
            }
        }
        else if (this.treeGui.file.canEdit() && button.isMiddle()) {
            if (!this.treeGui.selectedObjects.contains(this.quest)) {
                this.treeGui.toggleSelected(this.quest);
            }
            this.treeGui.movingObjects = true;
        }
        else if (button.isRight()) {
            this.treeGui.movingObjects = false;
            if (this.treeGui.getViewedQuest() != this.quest) {
                this.treeGui.viewQuestPanel.hidePanel = true;
                this.treeGui.viewQuest(this.quest);
            }
            else {
                this.treeGui.closeQuest();
            }
        }
    }
    
    private void editDependency(final Quest quest, final QuestObject object, final boolean add) {
        final List<QuestObject> prevDeps = new ArrayList<QuestObject>(quest.dependencies);
        if (add != quest.hasDependency(object)) {
            if (add) {
                quest.dependencies.add(object);
            }
            else {
                quest.dependencies.remove(object);
            }
        }
        if (quest.verifyDependencies(false)) {
            new MessageEditObject(quest).sendToServer();
            this.treeGui.questPanel.refreshWidgets();
        }
        else {
            quest.dependencies.clear();
            quest.dependencies.addAll(prevDeps);
            GuiQuestTree.displayError((ITextComponent)new TextComponentTranslation("ftbquests.gui.looping_dependencies", new Object[0]));
        }
    }
    
    @Nullable
    public Object getIngredientUnderMouse() {
        return (this.quest.tasks.size() == 1) ? this.quest.tasks.get(0).getIngredient() : null;
    }
    
    public void addMouseOverText(final List<String> list) {
        String title = this.getTitle();
        if (this.treeGui.file.self != null) {
            final int p = this.quest.getRelativeProgress(this.treeGui.file.self);
            if (p > 0 && p < 100) {
                title = title + " " + TextFormatting.DARK_GRAY + p + "%";
            }
        }
        list.add(title);
        final String description = this.quest.getSubtitle();
        if (!description.isEmpty()) {
            list.add(TextFormatting.GRAY + description);
        }
        final int r = this.quest.getUnclaimedRewards(Minecraft.func_71410_x().field_71439_g.func_110124_au(), this.treeGui.file.self, true);
        if (r > 0) {
            list.add(I18n.func_135052_a("ftbquests.gui.collect_rewards", new Object[] { TextFormatting.GOLD.toString() + r }));
        }
        if (this.quest.optional) {
            list.add(TextFormatting.GRAY + "[" + I18n.func_135052_a("ftbquests.quest.optional", new Object[0]) + "]");
        }
    }
    
    public void draw(final Theme theme, final int x, final int y, final int w, final int h) {
        Color4I outlineColor = Color4I.WHITE.withAlpha(150);
        Icon qicon = (Icon)Icon.EMPTY;
        final boolean cantStart = !this.quest.canStartTasks(this.treeGui.file.self);
        if (!cantStart) {
            final int progress = this.quest.getRelativeProgress(this.treeGui.file.self);
            if (progress >= 100) {
                boolean hasRewards = false;
                for (final Reward reward : this.quest.rewards) {
                    if (!this.treeGui.file.self.isRewardClaimedSelf(reward)) {
                        hasRewards = true;
                        break;
                    }
                }
                if (hasRewards) {
                    qicon = ThemeProperties.ALERT_ICON.get(this.quest);
                }
                else {
                    qicon = ThemeProperties.CHECK_ICON.get(this.quest);
                }
                outlineColor = ThemeProperties.QUEST_COMPLETED_COLOR.get(this.quest);
            }
            else if (progress > 0) {
                outlineColor = ThemeProperties.QUEST_STARTED_COLOR.get(this.quest);
            }
        }
        else {
            outlineColor = Color4I.GRAY;
        }
        final QuestShape shape = QuestShape.get(this.quest.getShape());
        shape.shape.withColor(Color4I.DARK_GRAY).draw(x, y, w, h);
        shape.background.withColor(Color4I.WHITE.withAlpha(150)).draw(x, y, w, h);
        shape.outline.withColor(outlineColor).draw(x, y, w, h);
        if (!this.icon.isEmpty()) {
            final double s = w * 2.0 / 3.0;
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(x + (w - s) / 2.0, y + (h - s) / 2.0, 0.0);
            GlStateManager.func_179139_a(s, s, 1.0);
            this.icon.draw(0, 0, 1, 1);
            GlStateManager.func_179121_F();
        }
        GlStateManager.func_179141_d();
        GlStateManager.func_179092_a(516, 0.1f);
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        if (this.quest == this.treeGui.viewQuestPanel.quest || this.treeGui.selectedObjects.contains(this.quest)) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(0.0, 0.0, 500.0);
            final Color4I col = Color4I.WHITE.withAlpha((int)(190.0 + Math.sin(System.currentTimeMillis() * 0.003) * 50.0));
            shape.outline.withColor(col).draw(x, y, w, h);
            shape.background.withColor(col).draw(x, y, w, h);
            GlStateManager.func_179121_F();
        }
        if (cantStart) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(0.0, 0.0, 500.0);
            shape.shape.withColor(Color4I.BLACK.withAlpha(100)).draw(x, y, w, h);
            GlStateManager.func_179121_F();
        }
        if (this.isMouseOver()) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(0.0, 0.0, 500.0);
            shape.shape.withColor(Color4I.WHITE.withAlpha(100)).draw(x, y, w, h);
            GlStateManager.func_179121_F();
        }
        if (!qicon.isEmpty()) {
            final double s = w / 2.0;
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(x + w - s, (double)y, 500.0);
            GlStateManager.func_179139_a(s, s, 1.0);
            qicon.draw(0, 0, 1, 1);
            GlStateManager.func_179121_F();
        }
    }
}
