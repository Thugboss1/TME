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

public class MessageDeleteTeamData extends MessageToClient
{
    public short team;
    
    public MessageDeleteTeamData() {
    }
    
    public MessageDeleteTeamData(final short t) {
        this.team = t;
    }
    
    public NetworkWrapper getWrapper() {
        return FTBQuestsNetHandler.GENERAL;
    }
    
    public void writeData(final DataOut data) {
        data.writeShort((int)this.team);
    }
    
    public void readData(final DataIn data) {
        this.team = data.readShort();
    }
    
    @SideOnly(Side.CLIENT)
    public void onMessage() {
        if (ClientQuestFile.exists() && ClientQuestFile.INSTANCE.removeData(this.team) == ClientQuestFile.INSTANCE.self) {
            ClientQuestFile.INSTANCE.self = null;
        }
    }
}
