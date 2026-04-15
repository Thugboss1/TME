// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.integration.gamestages;

import net.minecraft.entity.player.EntityPlayer;
import net.darkhax.gamestages.GameStageHelper;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftbquests.quest.task.BooleanTaskData;
import com.feed_the_beast.ftbquests.quest.task.TaskData;
import com.feed_the_beast.ftbquests.quest.QuestData;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.resources.I18n;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftbquests.quest.task.TaskType;
import com.feed_the_beast.ftbquests.quest.Quest;
import com.feed_the_beast.ftbquests.quest.task.Task;

public class GameStageTask extends Task
{
    public String stage;
    
    public GameStageTask(final Quest quest) {
        super(quest);
        this.stage = "";
    }
    
    @Override
    public TaskType getType() {
        return GameStagesIntegration.GAMESTAGE_TASK;
    }
    
    @Override
    public void writeData(final NBTTagCompound nbt) {
        super.writeData(nbt);
        nbt.func_74778_a("stage", this.stage);
    }
    
    @Override
    public void readData(final NBTTagCompound nbt) {
        super.readData(nbt);
        this.stage = nbt.func_74779_i("stage");
    }
    
    @Override
    public void writeNetData(final DataOut data) {
        super.writeNetData(data);
        data.writeString(this.stage);
    }
    
    @Override
    public void readNetData(final DataIn data) {
        super.readNetData(data);
        this.stage = data.readString();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getConfig(final ConfigGroup config) {
        super.getConfig(config);
        config.addString("stage", () -> this.stage, v -> this.stage = v, "").setDisplayName((ITextComponent)new TextComponentTranslation("ftbquests.task.ftbquests.gamestage", new Object[0]));
    }
    
    @Override
    public String getAltTitle() {
        return I18n.func_135052_a("ftbquests.task.ftbquests.gamestage", new Object[0]) + ": " + TextFormatting.YELLOW + this.stage;
    }
    
    @Override
    public TaskData createData(final QuestData data) {
        return new Data(this, data);
    }
    
    public static class Data extends BooleanTaskData<GameStageTask>
    {
        private Data(final GameStageTask task, final QuestData data) {
            super(task, data);
        }
        
        @Override
        public boolean canSubmit(final EntityPlayerMP player) {
            return GameStageHelper.hasStage((EntityPlayer)player, ((GameStageTask)this.task).stage);
        }
    }
}
