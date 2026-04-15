// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.integration.customnpcs;

import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.controllers.PlayerQuestController;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftbquests.quest.task.BooleanTaskData;
import com.feed_the_beast.ftbquests.quest.task.TaskData;
import com.feed_the_beast.ftbquests.quest.QuestData;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftbquests.quest.task.TaskType;
import com.feed_the_beast.ftbquests.quest.Quest;
import com.feed_the_beast.ftbquests.quest.task.Task;

public class NPCQuestTask extends Task
{
    public int npcQuest;
    public boolean checkActive;
    
    public NPCQuestTask(final Quest quest) {
        super(quest);
        this.npcQuest = 0;
        this.checkActive = false;
    }
    
    @Override
    public TaskType getType() {
        return CustomNPCsIntegration.QUEST_TASK;
    }
    
    @Override
    public void writeData(final NBTTagCompound nbt) {
        super.writeData(nbt);
        nbt.func_74768_a("npc_quest", this.npcQuest);
        nbt.func_74757_a("check_active", this.checkActive);
    }
    
    @Override
    public void readData(final NBTTagCompound nbt) {
        super.readData(nbt);
        this.npcQuest = nbt.func_74762_e("npc_quest");
        this.checkActive = nbt.func_74767_n("check_active");
    }
    
    @Override
    public void writeNetData(final DataOut data) {
        super.writeNetData(data);
        data.writeVarInt(this.npcQuest);
        data.writeBoolean(this.checkActive);
    }
    
    @Override
    public void readNetData(final DataIn data) {
        super.readNetData(data);
        this.npcQuest = data.readVarInt();
        this.checkActive = data.readBoolean();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getConfig(final ConfigGroup config) {
        super.getConfig(config);
        config.addInt("id", () -> this.npcQuest, v -> this.npcQuest = v, 0, 0, Integer.MAX_VALUE);
        config.addBool("check_active", () -> this.checkActive, v -> this.checkActive = v, false);
    }
    
    @Override
    public TaskData createData(final QuestData data) {
        return new Data(this, data);
    }
    
    public static class Data extends BooleanTaskData<NPCQuestTask>
    {
        private Data(final NPCQuestTask task, final QuestData data) {
            super(task, data);
        }
        
        @Override
        public boolean canSubmit(final EntityPlayerMP player) {
            return ((NPCQuestTask)this.task).npcQuest > 0 && (((NPCQuestTask)this.task).checkActive ? PlayerQuestController.isQuestActive((EntityPlayer)player, ((NPCQuestTask)this.task).npcQuest) : PlayerQuestController.isQuestFinished((EntityPlayer)player, ((NPCQuestTask)this.task).npcQuest));
        }
    }
}
