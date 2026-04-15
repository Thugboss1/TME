// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.net.edit;

import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import com.feed_the_beast.ftbquests.quest.Quest;
import com.feed_the_beast.ftbquests.quest.ServerQuestFile;
import net.minecraft.entity.player.EntityPlayer;
import com.feed_the_beast.ftbquests.FTBQuests;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import net.minecraftforge.registries.IForgeRegistryEntry;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import com.feed_the_beast.ftbquests.quest.task.Task;
import com.feed_the_beast.ftbquests.quest.Chapter;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftbquests.quest.task.TaskType;
import com.feed_the_beast.ftblib.lib.net.MessageToServer;

public class MessageCreateTaskAt extends MessageToServer
{
    private int chapter;
    private double x;
    private double y;
    private TaskType type;
    private NBTTagCompound nbt;
    
    public MessageCreateTaskAt() {
    }
    
    public MessageCreateTaskAt(final Chapter c, final double _x, final double _y, final Task task) {
        this.chapter = c.id;
        this.x = _x;
        this.y = _y;
        this.type = task.getType();
        task.writeData(this.nbt = new NBTTagCompound());
    }
    
    public NetworkWrapper getWrapper() {
        return FTBQuestsEditNetHandler.EDIT;
    }
    
    public void writeData(final DataOut data) {
        data.writeInt(this.chapter);
        data.writeDouble(this.x);
        data.writeDouble(this.y);
        data.writeVarInt(TaskType.getRegistry().getID((IForgeRegistryEntry)this.type));
        data.writeNBT(this.nbt);
    }
    
    public void readData(final DataIn data) {
        this.chapter = data.readInt();
        this.x = data.readDouble();
        this.y = data.readDouble();
        this.type = (TaskType)TaskType.getRegistry().getValue(data.readVarInt());
        this.nbt = data.readNBT();
    }
    
    public void onMessage(final EntityPlayerMP player) {
        if (FTBQuests.canEdit((EntityPlayer)player)) {
            final Chapter c = ServerQuestFile.INSTANCE.getChapter(this.chapter);
            if (c != null) {
                final Quest quest = new Quest(c);
                quest.x = this.x;
                quest.y = this.y;
                quest.id = ServerQuestFile.INSTANCE.newID();
                quest.onCreated();
                new MessageCreateObjectResponse(quest, null).sendToAll();
                final Task task = this.type.provider.create(quest);
                task.id = ServerQuestFile.INSTANCE.newID();
                task.readData(this.nbt);
                task.onCreated();
                final NBTTagCompound extra = new NBTTagCompound();
                extra.func_74778_a("type", this.type.getTypeForNBT());
                new MessageCreateObjectResponse(task, extra).sendToAll();
                ServerQuestFile.INSTANCE.refreshIDMap();
                ServerQuestFile.INSTANCE.clearCachedData();
                ServerQuestFile.INSTANCE.save();
            }
        }
    }
}
