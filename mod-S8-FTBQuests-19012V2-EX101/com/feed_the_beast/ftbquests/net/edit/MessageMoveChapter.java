// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.net.edit;

import com.feed_the_beast.ftbquests.quest.Chapter;
import com.feed_the_beast.ftbquests.quest.ServerQuestFile;
import net.minecraft.entity.player.EntityPlayer;
import com.feed_the_beast.ftbquests.FTBQuests;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import com.feed_the_beast.ftblib.lib.net.MessageToServer;

public class MessageMoveChapter extends MessageToServer
{
    private int id;
    private boolean left;
    
    public MessageMoveChapter() {
    }
    
    public MessageMoveChapter(final int i, final boolean l) {
        this.id = i;
        this.left = l;
    }
    
    public NetworkWrapper getWrapper() {
        return FTBQuestsEditNetHandler.EDIT;
    }
    
    public void writeData(final DataOut data) {
        data.writeInt(this.id);
        data.writeBoolean(this.left);
    }
    
    public void readData(final DataIn data) {
        this.id = data.readInt();
        this.left = data.readBoolean();
    }
    
    public void onMessage(final EntityPlayerMP player) {
        if (FTBQuests.canEdit((EntityPlayer)player)) {
            final Chapter chapter = ServerQuestFile.INSTANCE.getChapter(this.id);
            if (chapter != null) {
                final int index = ServerQuestFile.INSTANCE.chapters.indexOf(chapter);
                if (index != -1 && this.left) {
                    if (index <= 0) {
                        return;
                    }
                }
                else if (index >= ServerQuestFile.INSTANCE.chapters.size() - 1) {
                    return;
                }
                ServerQuestFile.INSTANCE.chapters.remove(index);
                ServerQuestFile.INSTANCE.chapters.add(this.left ? (index - 1) : (index + 1), chapter);
                ServerQuestFile.INSTANCE.refreshIDMap();
                ServerQuestFile.INSTANCE.clearCachedData();
                new MessageMoveChapterResponse(this.id, this.left).sendToAll();
                ServerQuestFile.INSTANCE.save();
            }
        }
    }
}
