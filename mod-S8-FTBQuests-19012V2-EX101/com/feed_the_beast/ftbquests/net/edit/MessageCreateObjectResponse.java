// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.net.edit;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftbquests.quest.Chapter;
import com.feed_the_beast.ftbquests.integration.jei.FTBQuestsJEIHelper;
import com.feed_the_beast.ftbquests.client.ClientQuestFile;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import javax.annotation.Nullable;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftbquests.quest.QuestObjectType;
import com.feed_the_beast.ftblib.lib.net.MessageToClient;

public class MessageCreateObjectResponse extends MessageToClient
{
    private int id;
    private int parent;
    private QuestObjectType type;
    private NBTTagCompound nbt;
    private NBTTagCompound extra;
    
    public MessageCreateObjectResponse() {
    }
    
    public MessageCreateObjectResponse(final QuestObjectBase o, @Nullable final NBTTagCompound e) {
        this.id = o.id;
        this.parent = o.getParentID();
        this.type = o.getObjectType();
        o.writeData(this.nbt = new NBTTagCompound());
        this.extra = e;
    }
    
    public NetworkWrapper getWrapper() {
        return FTBQuestsEditNetHandler.EDIT;
    }
    
    public void writeData(final DataOut data) {
        data.writeInt(this.id);
        data.writeInt(this.parent);
        QuestObjectType.NAME_MAP.write(data, (Object)this.type);
        data.writeNBT(this.nbt);
        data.writeNBT(this.extra);
    }
    
    public void readData(final DataIn data) {
        this.id = data.readInt();
        this.parent = data.readInt();
        this.type = (QuestObjectType)QuestObjectType.NAME_MAP.read(data);
        this.nbt = data.readNBT();
        this.extra = data.readNBT();
    }
    
    @SideOnly(Side.CLIENT)
    public void onMessage() {
        final QuestObjectBase object = ClientQuestFile.INSTANCE.create(this.type, this.parent, (this.extra == null) ? new NBTTagCompound() : this.extra);
        object.readData(this.nbt);
        object.id = this.id;
        object.onCreated();
        ClientQuestFile.INSTANCE.refreshIDMap();
        object.editedFromGUI();
        FTBQuestsJEIHelper.refresh(object);
        if (object instanceof Chapter) {
            ClientQuestFile.INSTANCE.questTreeGui.selectChapter((Chapter)object);
        }
    }
}
