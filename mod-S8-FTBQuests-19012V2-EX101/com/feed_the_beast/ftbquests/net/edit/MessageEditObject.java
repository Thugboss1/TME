// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.net.edit;

import com.feed_the_beast.ftbquests.quest.ServerQuestFile;
import net.minecraft.entity.player.EntityPlayer;
import com.feed_the_beast.ftbquests.FTBQuests;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import com.feed_the_beast.ftbquests.client.ClientQuestFile;
import com.feed_the_beast.ftbquests.integration.jei.FTBQuestsJEIHelper;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftblib.lib.net.MessageToServer;

public class MessageEditObject extends MessageToServer
{
    private int id;
    private NBTTagCompound nbt;
    
    public MessageEditObject() {
    }
    
    public MessageEditObject(final QuestObjectBase o) {
        this.id = o.id;
        o.writeData(this.nbt = new NBTTagCompound());
        FTBQuestsJEIHelper.refresh(o);
        ClientQuestFile.INSTANCE.clearCachedData();
        o.editedFromGUI();
    }
    
    public NetworkWrapper getWrapper() {
        return FTBQuestsEditNetHandler.EDIT;
    }
    
    public void writeData(final DataOut data) {
        data.writeInt(this.id);
        data.writeNBT(this.nbt);
    }
    
    public void readData(final DataIn data) {
        this.id = data.readInt();
        this.nbt = data.readNBT();
    }
    
    public void onMessage(final EntityPlayerMP player) {
        if (FTBQuests.canEdit((EntityPlayer)player)) {
            final QuestObjectBase object = ServerQuestFile.INSTANCE.getBase(this.id);
            if (object != null) {
                object.readData(this.nbt);
                ServerQuestFile.INSTANCE.clearCachedData();
                ServerQuestFile.INSTANCE.save();
                new MessageEditObjectResponse(object).sendToAll();
            }
        }
    }
}
