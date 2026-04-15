// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.net.edit;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftbquests.integration.jei.FTBQuestsJEIHelper;
import com.feed_the_beast.ftbquests.client.ClientQuestFile;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftblib.lib.net.MessageToClient;

public class MessageEditObjectResponse extends MessageToClient
{
    private int id;
    private NBTTagCompound nbt;
    
    public MessageEditObjectResponse() {
    }
    
    public MessageEditObjectResponse(final QuestObjectBase o) {
        this.id = o.id;
        o.writeData(this.nbt = new NBTTagCompound());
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
    
    @SideOnly(Side.CLIENT)
    public void onMessage() {
        ClientQuestFile.INSTANCE.clearCachedData();
        final QuestObjectBase object = ClientQuestFile.INSTANCE.getBase(this.id);
        if (object != null) {
            object.readData(this.nbt);
            object.editedFromGUI();
            FTBQuestsJEIHelper.refresh(object);
        }
    }
}
