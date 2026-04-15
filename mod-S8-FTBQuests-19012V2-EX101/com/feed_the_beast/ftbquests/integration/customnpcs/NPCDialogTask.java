// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.integration.customnpcs;

import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.controllers.data.PlayerData;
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

public class NPCDialogTask extends Task
{
    public int npcDialog;
    
    public NPCDialogTask(final Quest quest) {
        super(quest);
        this.npcDialog = 0;
    }
    
    @Override
    public TaskType getType() {
        return CustomNPCsIntegration.DIALOG_TASK;
    }
    
    @Override
    public void writeData(final NBTTagCompound nbt) {
        super.writeData(nbt);
        nbt.func_74768_a("npc_dialog", this.npcDialog);
    }
    
    @Override
    public void readData(final NBTTagCompound nbt) {
        super.readData(nbt);
        this.npcDialog = nbt.func_74762_e("npc_dialog");
    }
    
    @Override
    public void writeNetData(final DataOut data) {
        super.writeNetData(data);
        data.writeVarInt(this.npcDialog);
    }
    
    @Override
    public void readNetData(final DataIn data) {
        super.readNetData(data);
        this.npcDialog = data.readVarInt();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getConfig(final ConfigGroup config) {
        super.getConfig(config);
        config.addInt("id", () -> this.npcDialog, v -> this.npcDialog = v, 0, 0, Integer.MAX_VALUE);
    }
    
    @Override
    public TaskData createData(final QuestData data) {
        return new Data(this, data);
    }
    
    public static class Data extends BooleanTaskData<NPCDialogTask>
    {
        private Data(final NPCDialogTask task, final QuestData data) {
            super(task, data);
        }
        
        @Override
        public boolean canSubmit(final EntityPlayerMP player) {
            final PlayerData data = (((NPCDialogTask)this.task).npcDialog > 0) ? PlayerData.get((EntityPlayer)player) : null;
            return data != null && data.dialogData.dialogsRead.contains(((NPCDialogTask)this.task).npcDialog);
        }
    }
}
