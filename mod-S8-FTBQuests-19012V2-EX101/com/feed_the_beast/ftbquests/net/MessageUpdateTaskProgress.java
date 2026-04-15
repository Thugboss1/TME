// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.net;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftbquests.client.ClientQuestData;
import com.feed_the_beast.ftbquests.quest.task.Task;
import com.feed_the_beast.ftbquests.client.ClientQuestFile;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import com.feed_the_beast.ftblib.lib.net.MessageToClient;

public class MessageUpdateTaskProgress extends MessageToClient
{
    private short team;
    private int task;
    private long progress;
    
    public MessageUpdateTaskProgress() {
    }
    
    public MessageUpdateTaskProgress(final short t, final int k, final long p) {
        this.team = t;
        this.task = k;
        this.progress = p;
    }
    
    public NetworkWrapper getWrapper() {
        return FTBQuestsNetHandler.GENERAL;
    }
    
    public void writeData(final DataOut data) {
        data.writeShort((int)this.team);
        data.writeInt(this.task);
        data.writeVarLong(this.progress);
    }
    
    public void readData(final DataIn data) {
        this.team = data.readShort();
        this.task = data.readInt();
        this.progress = data.readVarLong();
    }
    
    @SideOnly(Side.CLIENT)
    public void onMessage() {
        final Task qtask = ClientQuestFile.INSTANCE.getTask(this.task);
        if (qtask != null) {
            final ClientQuestData data = ClientQuestFile.INSTANCE.getData(this.team);
            if (data != null) {
                ClientQuestFile.INSTANCE.clearCachedProgress();
                data.getTaskData(qtask).setProgress(this.progress);
            }
        }
    }
}
