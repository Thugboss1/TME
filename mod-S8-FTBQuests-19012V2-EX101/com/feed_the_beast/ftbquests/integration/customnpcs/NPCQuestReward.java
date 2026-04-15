// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.integration.customnpcs;

import noppes.npcs.controllers.PlayerQuestController;
import noppes.npcs.controllers.data.QuestData;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.controllers.data.PlayerData;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftbquests.quest.reward.RewardType;
import com.feed_the_beast.ftbquests.quest.Quest;
import com.feed_the_beast.ftbquests.quest.reward.Reward;

public class NPCQuestReward extends Reward
{
    public int npcQuest;
    
    public NPCQuestReward(final Quest quest) {
        super(quest);
        this.npcQuest = 0;
    }
    
    @Override
    public RewardType getType() {
        return CustomNPCsIntegration.QUEST_REWARD;
    }
    
    @Override
    public void writeData(final NBTTagCompound nbt) {
        super.writeData(nbt);
        nbt.func_74768_a("npc_quest", this.npcQuest);
    }
    
    @Override
    public void readData(final NBTTagCompound nbt) {
        super.readData(nbt);
        this.npcQuest = nbt.func_74762_e("npc_quest");
    }
    
    @Override
    public void writeNetData(final DataOut data) {
        super.writeNetData(data);
        data.writeVarInt(this.npcQuest);
    }
    
    @Override
    public void readNetData(final DataIn data) {
        super.readNetData(data);
        this.npcQuest = data.readVarInt();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getConfig(final ConfigGroup config) {
        super.getConfig(config);
        config.addInt("id", () -> this.npcQuest, v -> this.npcQuest = v, 0, 0, Integer.MAX_VALUE);
    }
    
    @Override
    public void claim(final EntityPlayerMP player, final boolean notify) {
        final PlayerData data = PlayerData.get((EntityPlayer)player);
        final QuestData qd = (data == null) ? null : data.questData.activeQuests.get(this.npcQuest);
        if (qd != null) {
            PlayerQuestController.setQuestFinished(qd.quest, (EntityPlayer)player);
        }
    }
}
