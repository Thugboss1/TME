// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.net.edit;

import com.feed_the_beast.ftbquests.quest.Quest;
import com.feed_the_beast.ftbquests.quest.ServerQuestFile;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import com.feed_the_beast.ftblib.lib.net.MessageToServer;

public class MessageMoveQuest extends MessageToServer
{
    private int id;
    private int chapter;
    private double x;
    private double y;
    
    public MessageMoveQuest() {
    }
    
    public MessageMoveQuest(final int i, final int c, final double _x, final double _y) {
        this.id = i;
        this.chapter = c;
        this.x = _x;
        this.y = _y;
    }
    
    public NetworkWrapper getWrapper() {
        return FTBQuestsEditNetHandler.EDIT;
    }
    
    public void writeData(final DataOut data) {
        data.writeInt(this.id);
        data.writeInt(this.chapter);
        data.writeDouble(this.x);
        data.writeDouble(this.y);
    }
    
    public void readData(final DataIn data) {
        this.id = data.readInt();
        this.chapter = data.readInt();
        this.x = data.readDouble();
        this.y = data.readDouble();
    }
    
    public void onMessage(final EntityPlayerMP player) {
        final Quest quest = ServerQuestFile.INSTANCE.getQuest(this.id);
        if (quest != null) {
            quest.moved(this.x, this.y, this.chapter);
            ServerQuestFile.INSTANCE.save();
            new MessageMoveQuestResponse(this.id, this.chapter, this.x, this.y).sendToAll();
        }
    }
}
