// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.net.edit;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftbquests.quest.QuestData;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import com.feed_the_beast.ftbquests.client.ClientQuestFile;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import com.feed_the_beast.ftbquests.quest.ChangeProgress;
import com.feed_the_beast.ftblib.lib.net.MessageToClient;

public class MessageChangeProgressResponse extends MessageToClient
{
    private short team;
    private int id;
    private ChangeProgress type;
    private boolean notifications;
    
    public MessageChangeProgressResponse() {
    }
    
    public MessageChangeProgressResponse(final short t, final int i, final ChangeProgress ty, final boolean n) {
        this.team = t;
        this.id = i;
        this.type = ty;
        this.notifications = n;
    }
    
    public NetworkWrapper getWrapper() {
        return FTBQuestsEditNetHandler.EDIT;
    }
    
    public void writeData(final DataOut data) {
        data.writeShort((int)this.team);
        data.writeInt(this.id);
        ChangeProgress.NAME_MAP.write(data, (Object)this.type);
        data.writeBoolean(this.notifications);
    }
    
    public void readData(final DataIn data) {
        this.team = data.readShort();
        this.id = data.readInt();
        this.type = (ChangeProgress)ChangeProgress.NAME_MAP.read(data);
        this.notifications = data.readBoolean();
    }
    
    @SideOnly(Side.CLIENT)
    public void onMessage() {
        final QuestObjectBase object = ClientQuestFile.INSTANCE.getBase(this.id);
        if (object != null) {
            final QuestData t = ClientQuestFile.INSTANCE.getData(this.team);
            if (t != null) {
                object.forceProgress(t, this.type, this.notifications);
            }
        }
    }
}
