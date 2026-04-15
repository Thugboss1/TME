// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui;

import javax.annotation.Nullable;
import com.feed_the_beast.ftblib.lib.config.ConfigValue;
import com.feed_the_beast.ftblib.lib.config.ConfigInt;
import com.feed_the_beast.ftblib.lib.gui.misc.GuiEditConfigValue;
import net.minecraft.util.text.TextFormatting;
import com.feed_the_beast.ftblib.lib.gui.misc.IConfigValueEditCallback;
import com.feed_the_beast.ftbquests.quest.reward.Reward;
import java.util.List;
import com.feed_the_beast.ftblib.lib.gui.IOpenableGui;
import com.feed_the_beast.ftbquests.quest.reward.RewardType;
import com.feed_the_beast.ftblib.lib.gui.ContextMenuItem;
import java.util.ArrayList;
import com.feed_the_beast.ftblib.lib.gui.misc.GuiEditConfig;
import com.feed_the_beast.ftblib.lib.config.IConfigCallback;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftblib.lib.gui.GuiIcons;
import com.feed_the_beast.ftblib.lib.gui.SimpleTextButton;
import com.feed_the_beast.ftblib.lib.gui.Theme;
import java.util.Iterator;
import com.feed_the_beast.ftbquests.quest.loot.WeightedReward;
import com.feed_the_beast.ftblib.lib.gui.WidgetVerticalSpace;
import com.feed_the_beast.ftblib.lib.gui.Widget;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import net.minecraft.client.resources.I18n;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftbquests.quest.loot.RewardTable;
import com.feed_the_beast.ftblib.lib.gui.misc.GuiButtonListBase;

public class GuiEditRewardTable extends GuiButtonListBase
{
    private final RewardTable originalTable;
    private final RewardTable rewardTable;
    private final Runnable callback;
    
    public GuiEditRewardTable(final RewardTable r, final Runnable c) {
        this.originalTable = r;
        this.rewardTable = new RewardTable(this.originalTable.file);
        final NBTTagCompound nbt = new NBTTagCompound();
        this.originalTable.writeData(nbt);
        this.rewardTable.readData(nbt);
        this.callback = c;
        this.setTitle(I18n.func_135052_a("ftbquests.reward_table", new Object[0]));
        this.setBorder(1, 1, 1);
    }
    
    public void addButtons(final Panel panel) {
        panel.add((Widget)new ButtonRewardTableSettings(panel));
        panel.add((Widget)new ButtonSaveRewardTable(panel));
        panel.add((Widget)new ButtonAddWeightedReward(panel));
        panel.add((Widget)new WidgetVerticalSpace(panel, 1));
        for (final WeightedReward r : this.rewardTable.rewards) {
            panel.add((Widget)new ButtonWeightedReward(panel, r));
        }
    }
    
    public Theme getTheme() {
        return FTBQuestsTheme.INSTANCE;
    }
    
    private class ButtonRewardTableSettings extends SimpleTextButton
    {
        private ButtonRewardTableSettings(final Panel panel) {
            super(panel, I18n.func_135052_a("gui.settings", new Object[0]), GuiIcons.SETTINGS);
            this.setHeight(12);
        }
        
        public void onClicked(final MouseButton button) {
            GuiHelper.playClickSound();
            final ConfigGroup group = ConfigGroup.newGroup("ftbquests");
            GuiEditRewardTable.this.rewardTable.getConfig(GuiEditRewardTable.this.rewardTable.createSubGroup(group));
            new GuiEditConfig(group, IConfigCallback.DEFAULT).openGui();
        }
    }
    
    private class ButtonSaveRewardTable extends SimpleTextButton
    {
        private ButtonSaveRewardTable(final Panel panel) {
            super(panel, I18n.func_135052_a("gui.accept", new Object[0]), GuiIcons.ACCEPT);
            this.setHeight(12);
        }
        
        public void onClicked(final MouseButton button) {
            GuiHelper.playClickSound();
            this.closeGui();
            final NBTTagCompound nbt = new NBTTagCompound();
            GuiEditRewardTable.this.rewardTable.writeData(nbt);
            GuiEditRewardTable.this.originalTable.readData(nbt);
            GuiEditRewardTable.this.callback.run();
        }
    }
    
    private class ButtonAddWeightedReward extends SimpleTextButton
    {
        private ButtonAddWeightedReward(final Panel panel) {
            super(panel, I18n.func_135052_a("gui.add", new Object[0]), GuiIcons.ADD);
            this.setHeight(12);
        }
        
        public void onClicked(final MouseButton button) {
            GuiHelper.playClickSound();
            final List<ContextMenuItem> contextMenu = new ArrayList<ContextMenuItem>();
            for (final RewardType type : RewardType.getRegistry()) {
                if (!type.getExcludeFromListRewards()) {
                    contextMenu.add(new ContextMenuItem(type.getDisplayName(), type.getIcon(), () -> {
                        GuiHelper.playClickSound();
                        type.getGuiProvider().openCreationGui((IOpenableGui)this, GuiEditRewardTable.this.rewardTable.fakeQuest, reward -> {
                            GuiEditRewardTable.this.rewardTable.rewards.add(new WeightedReward(reward, 1));
                            this.openGui();
                        });
                        return;
                    }));
                }
            }
            this.getGui().openContextMenu((List)contextMenu);
        }
    }
    
    private class ButtonWeightedReward extends SimpleTextButton implements IConfigValueEditCallback
    {
        private final WeightedReward reward;
        
        private ButtonWeightedReward(final Panel panel, final WeightedReward r) {
            super(panel, r.reward.getTitle(), r.reward.getIcon());
            this.reward = r;
        }
        
        public void addMouseOverText(final List<String> list) {
            super.addMouseOverText((List)list);
            this.reward.reward.addMouseOverText(list);
            list.add(I18n.func_135052_a("ftbquests.reward_table.weight", new Object[0]) + ": " + this.reward.weight + TextFormatting.DARK_GRAY + " [" + WeightedReward.chanceString(this.reward.weight, GuiEditRewardTable.this.rewardTable.getTotalWeight(true)) + "]");
        }
        
        public void onClicked(final MouseButton button) {
            GuiHelper.playClickSound();
            final List<ContextMenuItem> contextMenu = new ArrayList<ContextMenuItem>();
            contextMenu.add(new ContextMenuItem(I18n.func_135052_a("selectServer.edit", new Object[0]), GuiIcons.SETTINGS, () -> {
                final ConfigGroup group = ConfigGroup.newGroup("ftbquests");
                this.reward.reward.getConfig(this.reward.reward.createSubGroup(group));
                new GuiEditConfig(group, IConfigCallback.DEFAULT).openGui();
                return;
            }));
            contextMenu.add(new ContextMenuItem(I18n.func_135052_a("ftbquests.reward_table.set_weight", new Object[0]), GuiIcons.SETTINGS, () -> {
                new GuiEditConfigValue("value", (ConfigValue)new ConfigInt(this.reward.weight, 1, Integer.MAX_VALUE), (IConfigValueEditCallback)this);
                final GuiEditConfigValue guiEditConfigValue;
                guiEditConfigValue.openGui();
                return;
            }));
            contextMenu.add(new ContextMenuItem(I18n.func_135052_a("selectServer.delete", new Object[0]), GuiIcons.REMOVE, () -> {
                GuiEditRewardTable.this.rewardTable.rewards.remove(this.reward);
                GuiEditRewardTable.this.refreshWidgets();
                return;
            }).setYesNo(I18n.func_135052_a("delete_item", new Object[] { this.reward.reward.getTitle() })));
            GuiEditRewardTable.this.openContextMenu((List)contextMenu);
        }
        
        public void onCallback(final ConfigValue value, final boolean set) {
            this.openGui();
            if (set) {
                this.reward.weight = value.getInt();
            }
        }
        
        @Nullable
        public Object getIngredientUnderMouse() {
            return this.reward.reward.getIngredient();
        }
    }
}
