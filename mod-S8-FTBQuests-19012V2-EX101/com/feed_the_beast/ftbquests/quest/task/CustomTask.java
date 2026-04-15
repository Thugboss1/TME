// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.task;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftbquests.quest.QuestData;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftbquests.net.MessageSubmitTask;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftbquests.quest.Quest;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import java.util.function.Predicate;

public class CustomTask extends Task
{
    public static final Predicate<QuestObjectBase> PREDICATE;
    public Check check;
    public int checkTimer;
    public long maxProgress;
    public boolean enableButton;
    
    public CustomTask(final Quest quest) {
        super(quest);
        this.check = null;
        this.checkTimer = 1;
        this.maxProgress = 1L;
        this.enableButton = false;
    }
    
    @Override
    public TaskType getType() {
        return FTBQuestsTasks.CUSTOM;
    }
    
    @Override
    public long getMaxProgress() {
        return this.maxProgress;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onButtonClicked(final boolean canClick) {
        if (this.enableButton && canClick) {
            GuiHelper.playClickSound();
            new MessageSubmitTask(this.id).sendToServer();
        }
    }
    
    @Override
    public int autoSubmitOnPlayerTick() {
        return (this.check == null) ? 0 : this.checkTimer;
    }
    
    @Override
    public void writeNetData(final DataOut data) {
        super.writeNetData(data);
        data.writeVarInt(this.checkTimer);
        data.writeVarLong(this.maxProgress);
        data.writeBoolean(this.enableButton);
    }
    
    @Override
    public void readNetData(final DataIn data) {
        super.readNetData(data);
        this.checkTimer = data.readVarInt();
        this.maxProgress = data.readVarLong();
        this.enableButton = data.readBoolean();
    }
    
    @Override
    public TaskData createData(final QuestData data) {
        return new Data(this, data);
    }
    
    static {
        PREDICATE = (object -> object instanceof CustomTask);
    }
    
    public static class Data extends TaskData<CustomTask>
    {
        private Data(final CustomTask task, final QuestData data) {
            super(task, data);
        }
        
        @Override
        public void submitTask(final EntityPlayerMP player, final ItemStack item) {
            if (((CustomTask)this.task).check != null && !this.isComplete()) {
                ((CustomTask)this.task).check.check(this, player);
            }
        }
    }
    
    @FunctionalInterface
    public interface Check
    {
        void check(final Data p0, final EntityPlayerMP p1);
    }
}
