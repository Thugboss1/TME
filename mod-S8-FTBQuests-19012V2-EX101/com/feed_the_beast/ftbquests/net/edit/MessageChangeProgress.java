// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.net.edit;

import com.feed_the_beast.ftbquests.quest.QuestData;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import com.feed_the_beast.ftbquests.quest.ServerQuestFile;
import net.minecraft.entity.player.EntityPlayer;
import com.feed_the_beast.ftbquests.FTBQuests;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import com.feed_the_beast.ftbquests.quest.ChangeProgress;
import com.feed_the_beast.ftblib.lib.net.MessageToServer;

public class MessageChangeProgress extends MessageToServer
{
    private short team;
    private int id;
    private ChangeProgress type;
    
    public MessageChangeProgress() {
    }
    
    public MessageChangeProgress(final short t, final int i, final ChangeProgress ty) {
        this.team = t;
        this.id = i;
        this.type = ty;
    }
    
    public NetworkWrapper getWrapper() {
        return FTBQuestsEditNetHandler.EDIT;
    }
    
    public void writeData(final DataOut data) {
        data.writeShort((int)this.team);
        data.writeInt(this.id);
        ChangeProgress.NAME_MAP.write(data, (Object)this.type);
    }
    
    public void readData(final DataIn data) {
        this.team = data.readShort();
        this.id = data.readInt();
        this.type = (ChangeProgress)ChangeProgress.NAME_MAP.read(data);
    }
    
    public void onMessage(final EntityPlayerMP player) {
        if (FTBQuests.canEdit((EntityPlayer)player)) {
            final QuestObjectBase object = ServerQuestFile.INSTANCE.getBase(this.id);
            if (object != null) {
                final QuestData t = ServerQuestFile.INSTANCE.getData(this.team);
                if (t != null) {
                    object.forceProgress(t, this.type, false);
                }
            }
        }
    }
}
