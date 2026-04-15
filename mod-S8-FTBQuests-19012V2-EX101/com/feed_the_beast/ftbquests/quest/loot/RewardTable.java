// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.loot;

import com.feed_the_beast.ftbquests.integration.jei.FTBQuestsJEIHelper;
import java.util.Comparator;
import java.util.Collection;
import net.minecraft.util.text.TextFormatting;
import com.feed_the_beast.ftbquests.gui.GuiEditRewardTable;
import com.feed_the_beast.ftbquests.net.edit.MessageEditObject;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftblib.lib.icon.IconAnimation;
import com.feed_the_beast.ftblib.lib.gui.GuiIcons;
import com.feed_the_beast.ftblib.lib.icon.ItemIcon;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import java.io.File;
import com.feed_the_beast.ftbquests.gui.GuiRewardTables;
import com.feed_the_beast.ftblib.lib.client.ClientUtils;
import com.feed_the_beast.ftbquests.gui.tree.GuiQuestTree;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import net.minecraftforge.registries.IForgeRegistryEntry;
import com.feed_the_beast.ftblib.lib.io.Bits;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftbquests.quest.reward.Reward;
import com.feed_the_beast.ftbquests.quest.reward.RewardType;
import net.minecraft.nbt.NBTBase;
import com.feed_the_beast.ftbquests.quest.reward.FTBQuestsRewards;
import com.feed_the_beast.ftbquests.util.SNBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import com.feed_the_beast.ftbquests.quest.QuestObjectType;
import com.feed_the_beast.ftbquests.quest.Chapter;
import java.util.ArrayList;
import com.feed_the_beast.ftbquests.quest.Quest;
import java.util.List;
import com.feed_the_beast.ftbquests.quest.QuestFile;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;

public final class RewardTable extends QuestObjectBase
{
    public final QuestFile file;
    public final List<WeightedReward> rewards;
    public final Quest fakeQuest;
    public int emptyWeight;
    public int lootSize;
    public boolean hideTooltip;
    public boolean useTitle;
    public LootCrate lootCrate;
    
    public RewardTable(final QuestFile f) {
        this.file = f;
        this.rewards = new ArrayList<WeightedReward>();
        this.fakeQuest = new Quest(new Chapter(this.file));
        this.emptyWeight = 0;
        this.lootSize = 1;
        this.hideTooltip = false;
        this.useTitle = false;
        this.lootCrate = null;
    }
    
    @Override
    public QuestObjectType getObjectType() {
        return QuestObjectType.REWARD_TABLE;
    }
    
    @Override
    public QuestFile getQuestFile() {
        return this.file;
    }
    
    public int getTotalWeight(final boolean includeEmpty) {
        int w = includeEmpty ? this.emptyWeight : 0;
        for (final WeightedReward r : this.rewards) {
            w += r.weight;
        }
        return w;
    }
    
    @Override
    public void writeData(final NBTTagCompound nbt) {
        super.writeData(nbt);
        if (this.emptyWeight > 0) {
            nbt.func_74768_a("empty_weight", this.emptyWeight);
        }
        nbt.func_74768_a("loot_size", this.lootSize);
        if (this.hideTooltip) {
            nbt.func_74757_a("hide_tooltip", true);
        }
        if (this.useTitle) {
            nbt.func_74757_a("use_title", true);
        }
        final NBTTagList list = new NBTTagList();
        for (final WeightedReward reward : this.rewards) {
            final NBTTagCompound nbt2 = new SNBTTagCompound();
            reward.reward.writeData(nbt2);
            if (reward.reward.getType() != FTBQuestsRewards.ITEM) {
                nbt2.func_74778_a("type", reward.reward.getType().getTypeForNBT());
            }
            if (reward.weight > 1) {
                nbt2.func_74768_a("weight", reward.weight);
            }
            list.func_74742_a((NBTBase)nbt2);
        }
        nbt.func_74782_a("rewards", (NBTBase)list);
        if (this.lootCrate != null) {
            final NBTTagCompound nbt3 = new SNBTTagCompound();
            this.lootCrate.writeData(nbt3);
            nbt.func_74782_a("loot_crate", (NBTBase)nbt3);
        }
    }
    
    @Override
    public void readData(final NBTTagCompound nbt) {
        super.readData(nbt);
        this.emptyWeight = nbt.func_74762_e("empty_weight");
        this.lootSize = nbt.func_74762_e("loot_size");
        this.hideTooltip = nbt.func_74767_n("hide_tooltip");
        this.useTitle = nbt.func_74767_n("use_title");
        this.rewards.clear();
        final NBTTagList list = nbt.func_150295_c("rewards", 10);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final NBTTagCompound nbt2 = list.func_150305_b(i);
            final Reward reward = RewardType.createReward(this.fakeQuest, nbt2.func_74779_i("type"));
            if (reward != null) {
                reward.readData(nbt2);
                this.rewards.add(new WeightedReward(reward, nbt2.func_74762_e("weight")));
            }
        }
        this.lootCrate = null;
        if (nbt.func_74764_b("loot_crate")) {
            (this.lootCrate = new LootCrate(this)).readData(nbt.func_74775_l("loot_crate"));
        }
    }
    
    @Override
    public void writeNetData(final DataOut data) {
        super.writeNetData(data);
        data.writeVarInt(this.emptyWeight);
        data.writeVarInt(this.lootSize);
        int flags = 0;
        flags = Bits.setFlag(flags, 1, this.hideTooltip);
        flags = Bits.setFlag(flags, 2, this.useTitle);
        flags = Bits.setFlag(flags, 4, this.lootCrate != null);
        data.writeVarInt(flags);
        data.writeVarInt(this.rewards.size());
        for (final WeightedReward reward : this.rewards) {
            data.writeVarInt(RewardType.getRegistry().getID((IForgeRegistryEntry)reward.reward.getType()));
            reward.reward.writeNetData(data);
            data.writeVarInt(reward.weight);
        }
        if (this.lootCrate != null) {
            this.lootCrate.writeNetData(data);
        }
    }
    
    @Override
    public void readNetData(final DataIn data) {
        super.readNetData(data);
        this.emptyWeight = data.readVarInt();
        this.lootSize = data.readVarInt();
        final int flags = data.readVarInt();
        this.hideTooltip = Bits.getFlag(flags, 1);
        this.useTitle = Bits.getFlag(flags, 2);
        final boolean hasCrate = Bits.getFlag(flags, 4);
        this.rewards.clear();
        for (int s = data.readVarInt(), i = 0; i < s; ++i) {
            final RewardType type = (RewardType)RewardType.getRegistry().getValue(data.readVarInt());
            final Reward reward = type.provider.create(this.fakeQuest);
            reward.readNetData(data);
            final int w = data.readVarInt();
            this.rewards.add(new WeightedReward(reward, w));
        }
        this.lootCrate = null;
        if (hasCrate) {
            (this.lootCrate = new LootCrate(this)).readNetData(data);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getConfig(final ConfigGroup config) {
        super.getConfig(config);
        config.addInt("empty_weight", () -> this.emptyWeight, v -> this.emptyWeight = v, 0, 0, Integer.MAX_VALUE);
        config.addInt("loot_size", () -> this.lootSize, v -> this.lootSize = v, 1, 1, Integer.MAX_VALUE);
        config.addBool("hide_tooltip", () -> this.hideTooltip, v -> this.hideTooltip = v, false);
        config.addBool("use_title", () -> this.useTitle, v -> this.useTitle = v, false);
        if (this.lootCrate != null) {
            final ConfigGroup lc = config.getGroup("loot_crate");
            lc.setDisplayName((ITextComponent)new TextComponentTranslation("item.ftbquests.lootcrate.name", new Object[0]));
            this.lootCrate.getConfig(lc);
        }
    }
    
    @Override
    public void clearCachedData() {
        super.clearCachedData();
        for (final WeightedReward reward : this.rewards) {
            reward.reward.clearCachedData();
        }
    }
    
    @Override
    public void deleteSelf() {
        this.file.rewardTables.remove(this);
        super.deleteSelf();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void editedFromGUI() {
        final GuiQuestTree gui = (GuiQuestTree)ClientUtils.getCurrentGuiAs((Class)GuiQuestTree.class);
        if (gui != null && gui.getViewedQuest() != null) {
            gui.viewQuestPanel.refreshWidgets();
        }
        else {
            final GuiRewardTables gui2 = (GuiRewardTables)ClientUtils.getCurrentGuiAs((Class)GuiRewardTables.class);
            if (gui2 != null) {
                gui2.refreshWidgets();
            }
        }
    }
    
    @Override
    public void onCreated() {
        this.file.rewardTables.add(this);
    }
    
    @Override
    public File getFile() {
        return new File(this.file.getFolder(), "reward_tables/" + QuestObjectBase.getCodeString(this) + ".snbt");
    }
    
    @Override
    public Icon getAltIcon() {
        if (this.lootCrate != null) {
            return ItemIcon.getItemIcon(this.lootCrate.createStack());
        }
        if (this.rewards.isEmpty()) {
            return GuiIcons.DICE;
        }
        final List<Icon> icons = new ArrayList<Icon>();
        for (final WeightedReward reward : this.rewards) {
            icons.add(reward.reward.getIcon());
        }
        return IconAnimation.fromList((List)icons, false);
    }
    
    @Override
    public String getAltTitle() {
        if (this.rewards.size() == 1) {
            return this.rewards.get(0).reward.getTitle();
        }
        return I18n.func_135052_a("ftbquests.reward_table", new Object[0]);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onEditButtonClicked() {
        new GuiEditRewardTable(this, () -> new MessageEditObject(this).sendToServer()).openGui();
    }
    
    public void addMouseOverText(final List<String> list, final boolean includeWeight, final boolean includeEmpty) {
        if (this.hideTooltip) {
            return;
        }
        final int totalWeight = this.getTotalWeight(includeEmpty);
        if (includeWeight && includeEmpty && this.emptyWeight > 0) {
            list.add(TextFormatting.GRAY + "- " + I18n.func_135052_a("ftbquests.reward_table.nothing", new Object[0]) + TextFormatting.DARK_GRAY + " [" + WeightedReward.chanceString(this.emptyWeight, totalWeight) + "]");
        }
        List<WeightedReward> rewards1;
        if (this.rewards.size() > 1) {
            rewards1 = new ArrayList<WeightedReward>(this.rewards);
            rewards1.sort(null);
        }
        else {
            rewards1 = this.rewards;
        }
        for (int i = 0; i < rewards1.size(); ++i) {
            if (i == 10) {
                list.add(TextFormatting.GRAY + "- " + I18n.func_135052_a("ftbquests.reward_table.and_more", new Object[] { rewards1.size() - 10 }));
                return;
            }
            final WeightedReward r = rewards1.get(i);
            if (includeWeight) {
                list.add(TextFormatting.GRAY + "- " + r.reward.getTitle() + TextFormatting.DARK_GRAY + " [" + WeightedReward.chanceString(r.weight, totalWeight) + "]");
            }
            else {
                list.add(TextFormatting.GRAY + "- " + r.reward.getTitle());
            }
        }
    }
    
    @Override
    public int refreshJEI() {
        return FTBQuestsJEIHelper.LOOTCRATES;
    }
}
