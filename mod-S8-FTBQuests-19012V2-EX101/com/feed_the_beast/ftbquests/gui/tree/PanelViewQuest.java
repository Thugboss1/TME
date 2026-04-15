// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui.tree;

import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import net.minecraft.client.renderer.GlStateManager;
import java.util.List;
import com.feed_the_beast.ftblib.lib.gui.ContextMenuItem;
import java.util.ArrayList;
import com.feed_the_beast.ftbquests.quest.QuestObject;
import java.util.Collection;
import java.util.Iterator;
import com.feed_the_beast.ftblib.lib.gui.ColorWidget;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import com.feed_the_beast.ftblib.lib.util.StringJoiner;
import com.feed_the_beast.ftblib.lib.gui.WidgetVerticalSpace;
import com.feed_the_beast.ftbquests.quest.QuestData;
import net.minecraft.util.text.TextFormatting;
import com.feed_the_beast.ftblib.lib.gui.WidgetLayout;
import com.feed_the_beast.ftblib.lib.gui.misc.CompactGridLayout;
import com.feed_the_beast.ftblib.lib.gui.Theme;
import com.feed_the_beast.ftblib.lib.gui.TextField;
import com.feed_the_beast.ftblib.lib.gui.SimpleButton;
import net.minecraft.util.math.MathHelper;
import com.feed_the_beast.ftbquests.quest.reward.RewardAutoClaim;
import com.feed_the_beast.ftbquests.quest.reward.Reward;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import com.feed_the_beast.ftbquests.quest.theme.property.ThemeProperties;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftbquests.quest.task.Task;
import com.feed_the_beast.ftblib.lib.gui.Widget;
import com.feed_the_beast.ftbquests.quest.theme.QuestTheme;
import com.feed_the_beast.ftblib.lib.gui.BlankPanel;
import com.feed_the_beast.ftblib.lib.gui.Button;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import com.feed_the_beast.ftbquests.quest.Quest;
import com.feed_the_beast.ftblib.lib.gui.Panel;

public class PanelViewQuest extends Panel
{
    public final GuiQuestTree gui;
    public Quest quest;
    public boolean hidePanel;
    private String title;
    private Icon icon;
    public Button buttonClose;
    public Button buttonOnScreen;
    public Button buttonOpenDependencies;
    public Button buttonOpenDependants;
    public BlankPanel panelContent;
    public BlankPanel panelTasks;
    public BlankPanel panelRewards;
    public BlankPanel panelText;
    
    public PanelViewQuest(final GuiQuestTree g) {
        super((Panel)g);
        this.quest = null;
        this.hidePanel = false;
        this.title = "";
        this.icon = (Icon)Icon.EMPTY;
        this.gui = g;
        this.setPosAndSize(-1, -1, 0, 0);
        this.setOnlyRenderWidgetsInside(true);
        this.setOnlyInteractWithWidgetsInside(true);
    }
    
    public void addWidgets() {
        this.setPosAndSize(-1, -1, 1, 1);
        if (this.quest == null || this.hidePanel) {
            return;
        }
        final QuestObjectBase prev = QuestTheme.currentObject;
        QuestTheme.currentObject = this.quest;
        this.setScrollX(0.0);
        this.setScrollY(0.0);
        this.title = this.quest.getTitle();
        this.icon = this.quest.getIcon();
        int w = Math.max(200, this.gui.getTheme().getStringWidth(this.title) + 50);
        this.add((Widget)(this.panelContent = new BlankPanel((Panel)this, "ContentPanel")));
        this.panelContent.add((Widget)(this.panelTasks = new BlankPanel((Panel)this.panelContent, "TasksPanel")));
        this.panelContent.add((Widget)(this.panelRewards = new BlankPanel((Panel)this.panelContent, "RewardsPanel")));
        this.panelContent.add((Widget)(this.panelText = new BlankPanel((Panel)this.panelContent, "TextPanel")));
        final boolean canEdit = this.gui.file.canEdit();
        final int bsize = 18;
        for (final Task task : this.quest.tasks) {
            final ButtonTask b = new ButtonTask((Panel)this.panelTasks, task);
            this.panelTasks.add((Widget)b);
            b.setSize(bsize, bsize);
        }
        if (!canEdit && this.panelTasks.widgets.isEmpty()) {
            final TextFieldDisabledButton noTasks = new TextFieldDisabledButton((Panel)this.panelTasks, I18n.func_135052_a("ftbquests.gui.no_tasks", new Object[0]));
            noTasks.setSize(noTasks.width + 8, bsize);
            noTasks.setColor((Color4I)ThemeProperties.DISABLED_TEXT_COLOR.get(this.quest));
            this.panelTasks.add((Widget)noTasks);
        }
        for (final Reward reward : this.quest.rewards) {
            if (canEdit || reward.getAutoClaimType() != RewardAutoClaim.INVISIBLE) {
                final ButtonReward b2 = new ButtonReward((Panel)this.panelRewards, reward);
                this.panelRewards.add((Widget)b2);
                b2.setSize(bsize, bsize);
            }
        }
        if (!canEdit && this.panelRewards.widgets.isEmpty()) {
            final TextFieldDisabledButton noRewards = new TextFieldDisabledButton((Panel)this.panelRewards, I18n.func_135052_a("ftbquests.gui.no_rewards", new Object[0]));
            noRewards.setSize(noRewards.width + 8, bsize);
            noRewards.setColor((Color4I)ThemeProperties.DISABLED_TEXT_COLOR.get(this.quest));
            this.panelRewards.add((Widget)noRewards);
        }
        if (this.gui.file.canEdit()) {
            this.panelTasks.add((Widget)new ButtonAddTask((Panel)this.panelTasks, this.quest));
            this.panelRewards.add((Widget)new ButtonAddReward((Panel)this.panelRewards, this.quest));
        }
        final Color4I borderColor = ThemeProperties.WIDGET_BORDER.get(this.gui.selectedChapter);
        int ww = 0;
        for (final Widget widget : this.panelTasks.widgets) {
            ww = Math.max(ww, widget.width);
        }
        for (final Widget widget : this.panelRewards.widgets) {
            ww = Math.max(ww, widget.width);
        }
        ww = MathHelper.func_76125_a(ww, 70, 140);
        w = Math.max(w, ww * 2 + 10);
        w = Math.max(w, this.quest.minWidth);
        if (ThemeProperties.FULL_SCREEN_QUEST.get(this.quest) == 1) {
            w = this.gui.width - 1;
        }
        if (w % 2 == 0) {
            ++w;
        }
        this.setWidth(w);
        this.panelContent.setPosAndSize(0, 16, w, 0);
        final int w2 = this.panelContent.width / 2;
        this.add((Widget)(this.buttonClose = (Button)new ButtonCloseViewQuest(this)));
        this.buttonClose.setPosAndSize(w - 14, 2, 12, 12);
        this.add((Widget)(this.buttonOnScreen = (Button)new ButtonPinViewQuest(this)));
        this.buttonOnScreen.setPosAndSize(w - 26, 2, 12, 12);
        if (this.quest.dependencies.isEmpty()) {
            this.add((Widget)(this.buttonOpenDependencies = (Button)new SimpleButton((Panel)this, I18n.func_135052_a("ftbquests.gui.no_dependencies", new Object[0]), Icon.getIcon("ftbquests:textures/gui/arrow_left.png").withTint(borderColor), (widget, button) -> {})));
        }
        else {
            this.add((Widget)(this.buttonOpenDependencies = (Button)new SimpleButton((Panel)this, I18n.func_135052_a("ftbquests.gui.view_dependencies", new Object[0]), Icon.getIcon("ftbquests:textures/gui/arrow_left.png").withTint(borderColor), (widget, button) -> this.showList(this.quest.dependencies))));
        }
        if (this.quest.getDependants().isEmpty()) {
            this.add((Widget)(this.buttonOpenDependants = (Button)new SimpleButton((Panel)this, I18n.func_135052_a("ftbquests.gui.no_dependants", new Object[0]), Icon.getIcon("ftbquests:textures/gui/arrow_right.png").withTint(borderColor), (widget, button) -> {})));
        }
        else {
            this.add((Widget)(this.buttonOpenDependants = (Button)new SimpleButton((Panel)this, I18n.func_135052_a("ftbquests.gui.view_dependants", new Object[0]), Icon.getIcon("ftbquests:textures/gui/arrow_right.png").withTint(borderColor), (widget, button) -> this.showList(this.quest.getDependants()))));
        }
        this.buttonOpenDependencies.setPosAndSize(0, 17, 13, 13);
        this.buttonOpenDependants.setPosAndSize(w - 13, 17, 13, 13);
        final TextField textFieldTasks = new TextField(this.panelContent) {
            public TextField resize(final Theme theme) {
                return this;
            }
        };
        textFieldTasks.setPosAndSize(2, 2, w2 - 3, 13);
        textFieldTasks.addFlags(36);
        textFieldTasks.setText(I18n.func_135052_a("ftbquests.tasks", new Object[0]));
        textFieldTasks.setColor((Color4I)ThemeProperties.TASKS_TEXT_COLOR.get(this.quest));
        this.panelContent.add((Widget)textFieldTasks);
        final TextField textFieldRewards = new TextField(this.panelContent) {
            public TextField resize(final Theme theme) {
                return this;
            }
        };
        textFieldRewards.setPosAndSize(w2 + 2, 2, w2 - 3, 13);
        textFieldRewards.addFlags(36);
        textFieldRewards.setText(I18n.func_135052_a("ftbquests.rewards", new Object[0]));
        textFieldRewards.setColor((Color4I)ThemeProperties.REWARDS_TEXT_COLOR.get(this.quest));
        this.panelContent.add((Widget)textFieldRewards);
        this.panelTasks.setPosAndSize(2, 16, w2 - 3, 0);
        this.panelRewards.setPosAndSize(w2 + 2, 16, w2 - 3, 0);
        final int at = this.panelTasks.align((WidgetLayout)new CompactGridLayout(bsize + 2));
        final int ar = this.panelRewards.align((WidgetLayout)new CompactGridLayout(bsize + 2));
        final int h = Math.max(at, ar);
        this.panelTasks.setHeight(h);
        this.panelRewards.setHeight(h);
        final int tox = (this.panelTasks.width - this.panelTasks.getContentWidth()) / 2;
        final int rox = (this.panelRewards.width - this.panelRewards.getContentWidth()) / 2;
        final int toy = (this.panelTasks.height - this.panelTasks.getContentHeight()) / 2;
        final int roy = (this.panelRewards.height - this.panelRewards.getContentHeight()) / 2;
        for (final Widget widget2 : this.panelTasks.widgets) {
            widget2.setX(widget2.posX + tox);
            widget2.setY(widget2.posY + toy);
        }
        for (final Widget widget2 : this.panelRewards.widgets) {
            widget2.setX(widget2.posX + rox);
            widget2.setY(widget2.posY + roy);
        }
        this.panelText.setPosAndSize(3, 16 + h + 12, this.panelContent.width - 6, 0);
        final String desc = this.quest.getSubtitle();
        if (!desc.isEmpty()) {
            this.panelText.add((Widget)new TextField((Panel)this.panelText).addFlags(4).setMaxWidth(this.panelText.width).setSpacing(9).setText(TextFormatting.ITALIC + TextFormatting.GRAY.toString() + desc));
        }
        final boolean showText = !this.quest.hideTextUntilComplete || (this.gui.file.self != null && this.quest.isComplete(this.gui.file.self));
        if (showText && this.quest.getDescription().length > 0) {
            if (!desc.isEmpty()) {
                this.panelText.add((Widget)new WidgetVerticalSpace((Panel)this.panelText, 7));
            }
            this.panelText.add((Widget)new TextField((Panel)this.panelText).setMaxWidth(this.panelText.width).setSpacing(9).setText(StringUtils.addFormatting(StringJoiner.with('\n').joinStrings(this.quest.getDescription()))));
        }
        if (showText && !this.quest.guidePage.isEmpty()) {
            if (!desc.isEmpty()) {
                this.panelText.add((Widget)new WidgetVerticalSpace((Panel)this.panelText, 7));
            }
            this.panelText.add((Widget)new ButtonOpenInGuide((Panel)this.panelText, this.quest));
        }
        if (this.panelText.widgets.isEmpty()) {
            this.panelContent.add(new ColorWidget((Panel)this.panelContent, borderColor, (Color4I)null).setPosAndSize(w2, 0, 1, h + 40));
            this.panelText.setHeight(0);
            this.setHeight(Math.min(this.panelContent.getContentHeight(), this.parent.height - 10));
        }
        else {
            this.panelContent.add(new ColorWidget((Panel)this.panelContent, borderColor, (Color4I)null).setPosAndSize(w2, 0, 1, 16 + h + 6));
            this.panelContent.add(new ColorWidget((Panel)this.panelContent, borderColor, (Color4I)null).setPosAndSize(1, 16 + h + 6, this.panelContent.width - 2, 1));
            this.panelText.setHeight(this.panelText.align((WidgetLayout)new WidgetLayout.Vertical(0, 0, 1)));
            this.setHeight(Math.min(this.panelContent.getContentHeight() + 20, this.parent.height - 10));
        }
        if (ThemeProperties.FULL_SCREEN_QUEST.get(this.quest) == 1) {
            this.height = this.gui.height;
        }
        this.setPos((this.parent.width - this.width) / 2, (this.parent.height - this.height) / 2);
        this.panelContent.setHeight(this.height - 17);
        QuestTheme.currentObject = prev;
    }
    
    private void showList(final Collection<QuestObject> c) {
        int hidden = 0;
        final List<ContextMenuItem> contextMenu = new ArrayList<ContextMenuItem>();
        for (final QuestObject object : c) {
            if (this.gui.file.canEdit() || object.isVisible(this.gui.file.self)) {
                contextMenu.add(new ContextMenuItem(object.getTitle(), (Icon)Icon.EMPTY, () -> this.gui.open(object, true)));
            }
            else {
                ++hidden;
            }
        }
        if (hidden > 0) {
            if (hidden == c.size()) {
                contextMenu.add(new ContextMenuItem(hidden + " hidden quests", (Icon)Icon.EMPTY, () -> {}).setEnabled(false));
            }
            else {
                contextMenu.add(new ContextMenuItem("+ " + hidden + " hidden quests", (Icon)Icon.EMPTY, () -> {}).setEnabled(false));
            }
        }
        this.getGui().openContextMenu((List)contextMenu);
    }
    
    public void alignWidgets() {
    }
    
    public void draw(final Theme theme, final int x, final int y, final int w, final int h) {
        if (this.quest != null && !this.hidePanel) {
            final QuestObjectBase prev = QuestTheme.currentObject;
            QuestTheme.currentObject = this.quest;
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(0.0f, 0.0f, 500.0f);
            super.draw(theme, x, y, w, h);
            GlStateManager.func_179121_F();
            QuestTheme.currentObject = prev;
        }
    }
    
    public void drawBackground(final Theme theme, final int x, final int y, final int w, final int h) {
        final Color4I borderColor = ThemeProperties.QUEST_VIEW_BORDER.get();
        Color4I.DARK_GRAY.withAlpha(120).draw(this.gui.getX(), this.gui.getY(), this.gui.width, this.gui.height);
        final Icon background = ThemeProperties.QUEST_VIEW_BACKGROUND.get();
        background.draw(x, y, w, h);
        theme.drawString(this.title, x + w / 2, y + 4, (Color4I)ThemeProperties.QUEST_VIEW_TITLE.get(), 4);
        this.icon.draw(x + 2, y + 2, 12, 12);
        borderColor.draw(x + 1, y + 15, w - 2, 1);
    }
    
    public boolean mousePressed(final MouseButton button) {
        return super.mousePressed(button) || this.isMouseOver();
    }
}
