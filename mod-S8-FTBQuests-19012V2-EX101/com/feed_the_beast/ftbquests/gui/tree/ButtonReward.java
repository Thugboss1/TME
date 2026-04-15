// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui.tree;

import com.feed_the_beast.ftblib.lib.icon.Color4I;
import com.feed_the_beast.ftbquests.quest.theme.property.ThemeProperties;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import com.feed_the_beast.ftblib.lib.gui.GuiIcons;
import net.minecraft.client.renderer.GlStateManager;
import com.feed_the_beast.ftblib.lib.gui.Theme;
import javax.annotation.Nullable;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import com.feed_the_beast.ftblib.lib.gui.IOpenableGui;
import com.feed_the_beast.ftblib.lib.gui.ContextMenuItem;
import java.util.ArrayList;
import com.feed_the_beast.ftbquests.quest.QuestData;
import com.feed_the_beast.ftbquests.client.ClientQuestFile;
import com.feed_the_beast.ftblib.lib.gui.WidgetType;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import net.minecraft.item.ItemStack;
import com.feed_the_beast.ftblib.lib.gui.WrappedIngredient;
import net.minecraft.util.text.TextFormatting;
import java.util.List;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import com.feed_the_beast.ftbquests.quest.reward.Reward;
import com.feed_the_beast.ftblib.lib.gui.Button;

public class ButtonReward extends Button
{
    public final GuiQuestTree treeGui;
    public final Reward reward;
    
    public ButtonReward(final Panel panel, final Reward r) {
        super(panel, r.getTitle(), r.getIcon());
        this.treeGui = (GuiQuestTree)panel.getGui();
        this.reward = r;
        this.setSize(18, 18);
    }
    
    public void addMouseOverText(final List<String> list) {
        if (isShiftKeyDown() && isCtrlKeyDown()) {
            list.add(TextFormatting.DARK_GRAY + this.reward.toString());
        }
        if (this.reward.isTeamReward()) {
            if (this.reward.addTitleInMouseOverText()) {
                list.add(this.getTitle());
            }
            final Object object = this.getIngredientUnderMouse();
            if (object instanceof WrappedIngredient && ((WrappedIngredient)object).tooltip) {
                final Object ingredient = WrappedIngredient.unwrap(object);
                if (ingredient instanceof ItemStack && !((ItemStack)ingredient).func_190926_b()) {
                    GuiHelper.addStackTooltip((ItemStack)ingredient, (List)list);
                }
            }
            list.add("");
            this.reward.addMouseOverText(list);
            list.add(TextFormatting.BLUE.toString() + TextFormatting.UNDERLINE + I18n.func_135052_a("ftbquests.reward.team_reward", new Object[0]));
        }
        else {
            if (this.reward.addTitleInMouseOverText()) {
                list.add(this.getTitle());
            }
            this.reward.addMouseOverText(list);
        }
    }
    
    public boolean mousePressed(final MouseButton button) {
        if (this.isMouseOver()) {
            if (button.isRight() || this.getWidgetType() != WidgetType.DISABLED) {
                this.onClicked(button);
            }
            return true;
        }
        return false;
    }
    
    public WidgetType getWidgetType() {
        if (!ClientQuestFile.existsWithTeam() || !this.reward.quest.isComplete(ClientQuestFile.INSTANCE.self)) {
            return WidgetType.DISABLED;
        }
        return super.getWidgetType();
    }
    
    public void onClicked(final MouseButton button) {
        if (button.isLeft()) {
            if (ClientQuestFile.existsWithTeam()) {
                this.reward.onButtonClicked(this.reward.quest.isComplete(ClientQuestFile.INSTANCE.self) && !ClientQuestFile.INSTANCE.self.isRewardClaimedSelf(this.reward));
            }
        }
        else if (button.isRight() && ClientQuestFile.exists() && ClientQuestFile.INSTANCE.canEdit()) {
            GuiHelper.playClickSound();
            final List<ContextMenuItem> contextMenu = new ArrayList<ContextMenuItem>();
            GuiQuestTree.addObjectMenuItems(contextMenu, (IOpenableGui)this.getGui(), this.reward);
            this.getGui().openContextMenu((List)contextMenu);
        }
    }
    
    @Nullable
    public Object getIngredientUnderMouse() {
        return this.reward.getIngredient();
    }
    
    public void drawBackground(final Theme theme, final int x, final int y, final int w, final int h) {
        if (this.isMouseOver()) {
            super.drawBackground(theme, x, y, w, h);
        }
    }
    
    public void draw(final Theme theme, final int x, final int y, final int w, final int h) {
        final int bs = (h >= 32) ? 32 : 16;
        this.drawBackground(theme, x, y, w, h);
        this.drawIcon(theme, x + (w - bs) / 2, y + (h - bs) / 2, bs, bs);
        if (this.treeGui.file.self == null || this.treeGui.contextMenu != null) {
            return;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.0f, 0.0f, 500.0f);
        boolean completed = false;
        if (!ClientQuestFile.existsWithTeam()) {
            GuiIcons.CLOSE.draw(x + w - 9, y + 1, 8, 8);
        }
        else if (this.treeGui.file.self.isRewardClaimedSelf(this.reward)) {
            ThemeProperties.CHECK_ICON.get().draw(x + w - 9, y + 1, 8, 8);
            completed = true;
        }
        else if (this.reward.quest.isComplete(this.treeGui.file.self)) {
            ThemeProperties.ALERT_ICON.get().draw(x + w - 9, y + 1, 8, 8);
        }
        GlStateManager.func_179121_F();
        if (!completed) {
            final String s = this.reward.getButtonText();
            if (!s.isEmpty()) {
                GlStateManager.func_179094_E();
                GlStateManager.func_179109_b(x + 19.0f - theme.getStringWidth(s) / 2.0f, y + 15.0f, 500.0f);
                GlStateManager.func_179152_a(0.5f, 0.5f, 1.0f);
                theme.drawString(s, 0, 0, Color4I.WHITE, 2);
                GlStateManager.func_179121_F();
            }
        }
    }
}
