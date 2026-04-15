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

public class MessageSyncEditingMode extends MessageToClient
{
    public boolean editingMode;
    
    public MessageSyncEditingMode() {
    }
    
    public MessageSyncEditingMode(final boolean e) {
        this.editingMode = e;
    }
    
    public NetworkWrapper getWrapper() {
        return FTBQuestsNetHandler.GENERAL;
    }
    
    public void writeData(final DataOut data) {
        data.writeBoolean(this.editingMode);
    }
    
    public void readData(final DataIn data) {
        this.editingMode = data.readBoolean();
    }
    
    @SideOnly(Side.CLIENT)
    public void onMessage() {
        if (ClientQuestFile.exists() && ClientQuestFile.INSTANCE.editingMode != this.editingMode) {
            ClientQuestFile.INSTANCE.editingMode = this.editingMode;
            ClientQuestFile.INSTANCE.refreshGui();
        }
    }
}
