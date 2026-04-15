// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.net;

import com.feed_the_beast.ftbquests.quest.task.Task;
import com.feed_the_beast.ftbquests.quest.QuestData;
import com.feed_the_beast.ftbquests.quest.ServerQuestFile;
import com.feed_the_beast.ftbquests.util.ServerQuestData;
import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftblib.lib.data.Universe;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import com.feed_the_beast.ftblib.lib.net.MessageToServer;

public class MessageSubmitTask extends MessageToServer
{
    private int task;
    
    public MessageSubmitTask() {
    }
    
    public MessageSubmitTask(final int t) {
        this.task = t;
    }
    
    public NetworkWrapper getWrapper() {
        return FTBQuestsNetHandler.GENERAL;
    }
    
    public void writeData(final DataOut data) {
        data.writeInt(this.task);
    }
    
    public void readData(final DataIn data) {
        this.task = data.readInt();
    }
    
    public void onMessage(final EntityPlayerMP player) {
        final ServerQuestData teamData = ServerQuestData.get(Universe.get().getPlayer((ICommandSender)player).team);
        final Task t = ServerQuestFile.INSTANCE.getTask(this.task);
        if (t != null && t.quest.canStartTasks(teamData)) {
            teamData.getTaskData(t).submitTask(player);
        }
    }
}
