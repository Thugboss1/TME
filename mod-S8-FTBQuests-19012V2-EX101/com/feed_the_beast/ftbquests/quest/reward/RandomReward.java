// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.reward;

import com.feed_the_beast.ftblib.lib.icon.Icon;
import java.util.UUID;
import java.util.Random;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import com.feed_the_beast.ftblib.lib.config.ConfigValue;
import java.util.function.Predicate;
import com.feed_the_beast.ftbquests.util.ConfigQuestObject;
import com.feed_the_beast.ftbquests.quest.QuestObjectType;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagList;
import com.feed_the_beast.ftbquests.quest.QuestFile;
import com.feed_the_beast.ftbquests.quest.loot.WeightedReward;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftbquests.quest.Quest;
import com.feed_the_beast.ftbquests.quest.loot.RewardTable;

public class RandomReward extends Reward
{
    public RewardTable table;
    
    public RandomReward(final Quest parent) {
        super(parent);
        this.table = null;
    }
    
    @Override
    public RewardType getType() {
        return FTBQuestsRewards.RANDOM;
    }
    
    @Override
    public void writeData(final NBTTagCompound nbt) {
        super.writeData(nbt);
        if (this.getTable() != null) {
            nbt.func_74768_a("table", this.getQuestFile().rewardTables.indexOf(this.getTable()));
        }
    }
    
    @Override
    public void readData(final NBTTagCompound nbt) {
        super.readData(nbt);
        final int index = nbt.func_74764_b("table") ? nbt.func_74762_e("table") : -1;
        final QuestFile file = this.getQuestFile();
        if (index >= 0 && index < file.rewardTables.size()) {
            this.table = file.rewardTables.get(index);
        }
        else {
            this.table = new RewardTable(file);
            final NBTTagList list = nbt.func_150295_c("rewards", 10);
            for (int i = 0; i < list.func_74745_c(); ++i) {
                final NBTTagCompound nbt2 = list.func_150305_b(i);
                final Reward reward = RewardType.createReward(this.table.fakeQuest, nbt2.func_74779_i("type"));
                if (reward != null) {
                    reward.readData(nbt2);
                    this.table.rewards.add(new WeightedReward(reward, nbt2.func_74762_e("weight")));
                }
            }
            this.table.id = file.newID();
            if (file.isClient()) {
                this.table.title = this.getUnformattedTitle() + " " + this.toString();
            }
            file.rewardTables.add(this.table);
        }
    }
    
    @Nullable
    public RewardTable getTable() {
        if (this.table != null && this.table.invalid) {
            this.table = null;
        }
        return this.table;
    }
    
    @Override
    public void writeNetData(final DataOut data) {
        super.writeNetData(data);
        data.writeInt((this.getTable() == null) ? 0 : this.getTable().id);
    }
    
    @Override
    public void readNetData(final DataIn data) {
        super.readNetData(data);
        this.table = this.getQuestFile().getRewardTable(data.readInt());
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getConfig(final ConfigGroup config) {
        super.getConfig(config);
        config.add("table", (ConfigValue)new ConfigQuestObject(this.getQuestFile(), QuestObjectBase.getID(this.getTable()), QuestObjectType.REWARD_TABLE) {
            @Override
            public void setObject(final int object) {
                RandomReward.this.table = this.file.getRewardTable(object);
            }
        }, (ConfigValue)new ConfigQuestObject(this.getQuestFile(), 0, QuestObjectType.REWARD_TABLE)).setDisplayName((ITextComponent)new TextComponentTranslation("ftbquests.reward_table", new Object[0]));
    }
    
    @Override
    public void claim(final EntityPlayerMP player, final boolean notify) {
        if (this.getTable() == null) {
            return;
        }
        final int totalWeight = this.getTable().getTotalWeight(false);
        if (totalWeight <= 0) {
            return;
        }
        final int number = player.field_70170_p.field_73012_v.nextInt(totalWeight) + 1;
        int currentWeight = 0;
        for (final WeightedReward reward : this.getTable().rewards) {
            currentWeight += reward.weight;
            if (currentWeight >= number) {
                reward.reward.claim(player, notify);
            }
        }
    }
    
    @Override
    public boolean automatedClaimPre(final TileEntity tileEntity, final List<ItemStack> items, final Random random, final UUID playerId, @Nullable final EntityPlayerMP player) {
        return false;
    }
    
    @Override
    public void automatedClaimPost(final TileEntity tileEntity, final UUID playerId, @Nullable final EntityPlayerMP player) {
    }
    
    @Override
    public Icon getAltIcon() {
        return (this.getTable() == null) ? super.getAltIcon() : this.getTable().getIcon();
    }
    
    @Override
    public String getAltTitle() {
        return (this.getTable() == null) ? super.getAltTitle() : (this.getTable().useTitle ? this.getTable().getTitle() : super.getAltTitle());
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addMouseOverText(final List<String> list) {
        if (this.getTable() != null) {
            this.getTable().addMouseOverText(list, true, false);
        }
    }
    
    @Override
    public boolean getExcludeFromClaimAll() {
        return false;
    }
    
    @Nullable
    @Override
    public Object getIngredient() {
        return (this.getTable() != null && this.getTable().lootCrate != null) ? this.getTable().lootCrate.createStack() : null;
    }
}
