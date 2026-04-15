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
import com.feed_the_beast.ftblib.lib.util.misc.NameMap;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftbquests.quest.task.TaskType;
import com.feed_the_beast.ftbquests.quest.Quest;
import com.feed_the_beast.ftbquests.util.NumberMode;
import com.feed_the_beast.ftbquests.quest.task.Task;

public class NPCFactionTask extends Task
{
    public int npcFaction;
    public int requiredPoints;
    public NumberMode mode;
    
    public NPCFactionTask(final Quest quest) {
        super(quest);
        this.npcFaction = 0;
        this.requiredPoints = 1;
        this.mode = NumberMode.GREATER_THAN_OR_EQUAL;
    }
    
    @Override
    public TaskType getType() {
        return CustomNPCsIntegration.FACTION_TASK;
    }
    
    @Override
    public void writeData(final NBTTagCompound nbt) {
        super.writeData(nbt);
        nbt.func_74768_a("npc_faction", this.npcFaction);
        nbt.func_74768_a("required_points", this.requiredPoints);
        nbt.func_74778_a("point_mode", this.mode.getId());
    }
    
    @Override
    public void readData(final NBTTagCompound nbt) {
        super.readData(nbt);
        this.npcFaction = nbt.func_74762_e("npc_faction");
        this.requiredPoints = nbt.func_74762_e("required_points");
        this.mode = (NumberMode)NumberMode.NAME_MAP.get(nbt.func_74779_i("point_mode"));
    }
    
    @Override
    public void writeNetData(final DataOut data) {
        super.writeNetData(data);
        data.writeVarInt(this.npcFaction);
        data.writeVarInt(this.requiredPoints);
        NumberMode.NAME_MAP.write(data, (Object)this.mode);
    }
    
    @Override
    public void readNetData(final DataIn data) {
        super.readNetData(data);
        this.npcFaction = data.readVarInt();
        this.requiredPoints = data.readVarInt();
        this.mode = (NumberMode)NumberMode.NAME_MAP.read(data);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getConfig(final ConfigGroup config) {
        super.getConfig(config);
        config.addInt("id", () -> this.npcFaction, v -> this.npcFaction = v, 0, 0, Integer.MAX_VALUE);
        config.addInt("required_points", () -> this.requiredPoints, v -> this.requiredPoints = v, 1, 0, Integer.MAX_VALUE);
        config.addEnum("mode", () -> this.mode, v -> this.mode = v, (NameMap)NumberMode.NAME_MAP);
    }
    
    @Override
    public TaskData createData(final QuestData data) {
        return new Data(this, data);
    }
    
    public static class Data extends BooleanTaskData<NPCFactionTask>
    {
        private Data(final NPCFactionTask task, final QuestData data) {
            super(task, data);
        }
        
        @Override
        public boolean canSubmit(final EntityPlayerMP player) {
            final PlayerData data = (((NPCFactionTask)this.task).npcFaction > 0) ? PlayerData.get((EntityPlayer)player) : null;
            return data != null && data.factionData.factionData.containsKey(((NPCFactionTask)this.task).npcFaction) && ((NPCFactionTask)this.task).mode.check(data.factionData.getFactionPoints((EntityPlayer)player, ((NPCFactionTask)this.task).npcFaction), ((NPCFactionTask)this.task).requiredPoints);
        }
    }
}
