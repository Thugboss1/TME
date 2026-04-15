// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.task;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftbquests.quest.QuestData;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftblib.lib.util.misc.NameMap;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftbquests.quest.Quest;
import net.minecraft.stats.StatList;
import net.minecraft.stats.StatBase;

public class StatTask extends Task
{
    public StatBase stat;
    public int value;
    
    public static StatBase get(final String id) {
        final StatBase stat = StatList.func_151177_a(id);
        return (stat == null) ? StatList.field_188070_B : stat;
    }
    
    public StatTask(final Quest quest) {
        super(quest);
        this.stat = StatList.field_188070_B;
        this.value = 1;
    }
    
    @Override
    public TaskType getType() {
        return FTBQuestsTasks.STAT;
    }
    
    @Override
    public long getMaxProgress() {
        return this.value;
    }
    
    @Override
    public String getMaxProgressString() {
        return Integer.toString(this.value);
    }
    
    @Override
    public void writeData(final NBTTagCompound nbt) {
        super.writeData(nbt);
        nbt.func_74778_a("stat", this.stat.field_75975_e);
        nbt.func_74768_a("value", this.value);
    }
    
    @Override
    public void readData(final NBTTagCompound nbt) {
        super.readData(nbt);
        this.stat = get(nbt.func_74779_i("stat"));
        this.value = nbt.func_74762_e("value");
    }
    
    @Override
    public void writeNetData(final DataOut data) {
        super.writeNetData(data);
        data.writeString(this.stat.field_75975_e);
        data.writeVarInt(this.value);
    }
    
    @Override
    public void readNetData(final DataIn data) {
        super.readNetData(data);
        this.stat = get(data.readString());
        this.value = data.readVarInt();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getConfig(final ConfigGroup config) {
        super.getConfig(config);
        config.addEnum("stat", () -> this.stat, v -> this.stat = v, NameMap.createWithName((Object)StatList.field_188070_B, (sender, s) -> s.func_150951_e(), (Object[])StatList.field_188094_c.toArray(new StatBase[0])));
        config.addInt("value", () -> this.value, v -> this.value = v, 1, 1, Integer.MAX_VALUE);
    }
    
    @Override
    public String getAltTitle() {
        return this.stat.func_150951_e().func_150260_c();
    }
    
    @Override
    public boolean consumesResources() {
        return true;
    }
    
    @Override
    public int autoSubmitOnPlayerTick() {
        return 3;
    }
    
    @Override
    public TaskData createData(final QuestData data) {
        return new Data(this, data);
    }
    
    public static class Data extends TaskData<StatTask>
    {
        private Data(final StatTask task, final QuestData data) {
            super(task, data);
        }
        
        @Override
        public String getProgressString() {
            return Integer.toString((int)this.progress);
        }
        
        @Override
        public void submitTask(final EntityPlayerMP player, final ItemStack item) {
            if (this.isComplete()) {
                return;
            }
            final int set = Math.min(((StatTask)this.task).value, player.func_147099_x().func_77444_a(((StatTask)this.task).stat));
            if (set > this.progress) {
                this.setProgress(set);
            }
        }
    }
}
