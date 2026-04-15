// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.net.edit;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import com.feed_the_beast.ftbquests.integration.jei.FTBQuestsJEIHelper;
import com.feed_the_beast.ftbquests.client.ClientQuestFile;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import com.feed_the_beast.ftblib.lib.net.MessageToClient;

public class MessageDeleteObjectResponse extends MessageToClient
{
    private int id;
    
    public MessageDeleteObjectResponse() {
    }
    
    public MessageDeleteObjectResponse(final int i) {
        this.id = i;
    }
    
    public NetworkWrapper getWrapper() {
        return FTBQuestsEditNetHandler.EDIT;
    }
    
    public void writeData(final DataOut data) {
        data.writeInt(this.id);
    }
    
    public void readData(final DataIn data) {
        this.id = data.readInt();
    }
    
    @SideOnly(Side.CLIENT)
    public void onMessage() {
        if (ClientQuestFile.exists()) {
            final QuestObjectBase object = ClientQuestFile.INSTANCE.getBase(this.id);
            if (object != null) {
                object.deleteChildren();
                object.deleteSelf();
                ClientQuestFile.INSTANCE.refreshIDMap();
                object.editedFromGUI();
                FTBQuestsJEIHelper.refresh(object);
            }
        }
    }
}
