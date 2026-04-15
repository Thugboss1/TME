// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.net;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftbquests.client.ClientQuestFile;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import com.feed_the_beast.ftblib.lib.net.MessageToClient;

public class MessageTogglePinnedResponse extends MessageToClient
{
    private int id;
    
    public MessageTogglePinnedResponse() {
    }
    
    public MessageTogglePinnedResponse(final int i) {
        this.id = i;
    }
    
    public NetworkWrapper getWrapper() {
        return FTBQuestsNetHandler.GENERAL;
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
            if (ClientQuestFile.INSTANCE.pinnedQuests.contains(this.id)) {
                ClientQuestFile.INSTANCE.pinnedQuests.rem(this.id);
            }
            else {
                ClientQuestFile.INSTANCE.pinnedQuests.add(this.id);
            }
            ClientQuestFile.INSTANCE.questTreeGui.otherButtonsBottomPanel.refreshWidgets();
            if (ClientQuestFile.INSTANCE.questTreeGui.viewQuestPanel != null) {
                ClientQuestFile.INSTANCE.questTreeGui.viewQuestPanel.refreshWidgets();
            }
        }
    }
}
