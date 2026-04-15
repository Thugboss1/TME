// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.integration.kubejs;

import com.feed_the_beast.ftbquests.quest.Quest;
import com.feed_the_beast.ftbquests.quest.QuestObject;
import com.feed_the_beast.ftbquests.quest.ChangeProgress;
import com.feed_the_beast.ftbquests.quest.task.Task;
import net.minecraft.entity.Entity;
import com.feed_the_beast.ftbquests.quest.QuestData;
import javax.annotation.Nullable;
import com.feed_the_beast.ftbquests.quest.QuestFile;
import com.feed_the_beast.ftbquests.net.MessageSyncEditingMode;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftblib.lib.util.NBTUtils;
import dev.latvian.kubejs.documentation.P;
import dev.latvian.kubejs.documentation.Info;
import net.minecraft.entity.player.EntityPlayer;
import com.feed_the_beast.ftbquests.FTBQuests;
import dev.latvian.kubejs.player.PlayerDataJS;
import dev.latvian.kubejs.documentation.DisplayName;

@DisplayName("FTB Quests Player Data")
public class FTBQuestsKubeJSPlayerData
{
    private final PlayerDataJS playerData;
    
    public FTBQuestsKubeJSPlayerData(final PlayerDataJS p) {
        this.playerData = p;
    }
    
    @Info("Returns true if player is in editing mode")
    public boolean getCanEdit() {
        final EntityPlayer p = this.playerData.getPlayerEntity();
        return p != null && FTBQuests.canEdit(p);
    }
    
    @Info("Sets editing mode for player")
    public void setCanEdit(@P("canEdit") final boolean canEdit) {
        final EntityPlayer p = this.playerData.getPlayerEntity();
        if (p != null) {
            NBTUtils.getPersistedData(p, canEdit).func_74757_a("ftbquests_editing_mode", canEdit);
            if (p instanceof EntityPlayerMP) {
                new MessageSyncEditingMode(canEdit).sendTo((EntityPlayerMP)p);
            }
        }
    }
    
    @Nullable
    public QuestFile getFile() {
        return FTBQuests.PROXY.getQuestFile(this.playerData.getOverworld().minecraftWorld);
    }
    
    @Nullable
    public QuestData getData() {
        final QuestFile file = this.getFile();
        final EntityPlayer player = this.playerData.getPlayerEntity();
        return (file == null || player == null) ? null : file.getData((Entity)player);
    }
    
    public void addProgress(@P("id") final Object id, @P("progress") final long progress) {
        final QuestData data = this.getData();
        if (data == null) {
            return;
        }
        final Task task = data.getFile().getTask(data.getFile().getID(id));
        if (task != null) {
            data.getTaskData(task).addProgress(progress);
        }
    }
    
    public void complete(@P("id") final Object id) {
        final QuestData data = this.getData();
        if (data == null) {
            return;
        }
        final QuestObject object = data.getFile().get(data.getFile().getID(id));
        if (object != null) {
            object.forceProgress(data, ChangeProgress.COMPLETE, false);
        }
    }
    
    public void reset(@P("id") final Object id) {
        final QuestData data = this.getData();
        if (data == null) {
            return;
        }
        final QuestObject object = data.getFile().get(data.getFile().getID(id));
        if (object != null) {
            object.forceProgress(data, ChangeProgress.RESET, false);
        }
    }
    
    public boolean isCompleted(@P("id") final Object id) {
        final QuestData data = this.getData();
        if (data == null) {
            return false;
        }
        final QuestObject object = data.getFile().get(data.getFile().getID(id));
        return object != null && object.isComplete(data);
    }
    
    public boolean isStarted(@P("id") final Object id) {
        final QuestData data = this.getData();
        if (data == null) {
            return false;
        }
        final QuestObject object = data.getFile().get(data.getFile().getID(id));
        return object != null && object.isStarted(data);
    }
    
    public boolean canStartQuest(@P("id") final Object id) {
        final QuestData data = this.getData();
        if (data == null) {
            return false;
        }
        final Quest quest = data.getFile().getQuest(data.getFile().getID(id));
        return quest != null && quest.canStartTasks(data);
    }
    
    public int getProgress(@P("id") final Object id) {
        final QuestData data = this.getData();
        if (data == null) {
            return 0;
        }
        final QuestObject object = data.getFile().get(data.getFile().getID(id));
        return (object != null) ? object.getRelativeProgress(data) : 0;
    }
}
