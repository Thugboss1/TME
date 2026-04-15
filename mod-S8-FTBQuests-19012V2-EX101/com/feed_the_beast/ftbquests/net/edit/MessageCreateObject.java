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
import javax.annotation.Nullable;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftbquests.quest.QuestObjectType;
import com.feed_the_beast.ftblib.lib.net.MessageToServer;

public class MessageCreateObject extends MessageToServer
{
    private int parent;
    private QuestObjectType type;
    private NBTTagCompound nbt;
    private NBTTagCompound extra;
    
    public MessageCreateObject() {
    }
    
    public MessageCreateObject(final QuestObjectBase o, @Nullable final NBTTagCompound e) {
        this.parent = o.getParentID();
        this.type = o.getObjectType();
        o.writeData(this.nbt = new NBTTagCompound());
        this.extra = e;
    }
    
    public NetworkWrapper getWrapper() {
        return FTBQuestsEditNetHandler.EDIT;
    }
    
    public void writeData(final DataOut data) {
        data.writeInt(this.parent);
        QuestObjectType.NAME_MAP.write(data, (Object)this.type);
        data.writeNBT(this.nbt);
        data.writeNBT(this.extra);
    }
    
    public void readData(final DataIn data) {
        this.parent = data.readInt();
        this.type = (QuestObjectType)QuestObjectType.NAME_MAP.read(data);
        this.nbt = data.readNBT();
        this.extra = data.readNBT();
    }
    
    public void onMessage(final EntityPlayerMP player) {
        if (FTBQuests.canEdit((EntityPlayer)player)) {
            final QuestObjectBase object = ServerQuestFile.INSTANCE.create(this.type, this.parent, (this.extra == null) ? new NBTTagCompound() : this.extra);
            object.readData(this.nbt);
            object.id = ServerQuestFile.INSTANCE.newID();
            object.onCreated();
            ServerQuestFile.INSTANCE.refreshIDMap();
            ServerQuestFile.INSTANCE.clearCachedData();
            ServerQuestFile.INSTANCE.save();
            new MessageCreateObjectResponse(object, this.extra).sendToAll();
        }
    }
}
