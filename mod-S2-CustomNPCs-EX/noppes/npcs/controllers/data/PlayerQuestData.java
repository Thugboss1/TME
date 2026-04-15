// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.controllers.data;

import noppes.npcs.quests.QuestInterface;
import noppes.npcs.EventHooks;
import noppes.npcs.Server;
import noppes.npcs.constants.EnumPacketClient;
import net.minecraft.entity.player.EntityPlayerMP;
import noppes.npcs.constants.EnumQuestCompletion;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import noppes.npcs.controllers.QuestController;
import net.minecraft.nbt.NBTTagCompound;
import java.util.HashMap;

public class PlayerQuestData
{
    public HashMap<Integer, QuestData> activeQuests;
    public HashMap<Integer, Long> finishedQuests;
    
    public PlayerQuestData() {
        this.activeQuests = new HashMap<Integer, QuestData>();
        this.finishedQuests = new HashMap<Integer, Long>();
    }
    
    public void loadNBTData(final NBTTagCompound mainCompound) {
        if (mainCompound == null) {
            return;
        }
        final NBTTagCompound compound = mainCompound.func_74775_l("QuestData");
        final NBTTagList list = compound.func_150295_c("CompletedQuests", 10);
        if (list != null) {
            final HashMap<Integer, Long> finishedQuests = new HashMap<Integer, Long>();
            for (int i = 0; i < list.func_74745_c(); ++i) {
                final NBTTagCompound nbttagcompound = list.func_150305_b(i);
                finishedQuests.put(nbttagcompound.func_74762_e("Quest"), nbttagcompound.func_74763_f("Date"));
            }
            this.finishedQuests = finishedQuests;
        }
        final NBTTagList list2 = compound.func_150295_c("ActiveQuests", 10);
        if (list2 != null) {
            final HashMap<Integer, QuestData> activeQuests = new HashMap<Integer, QuestData>();
            for (int j = 0; j < list2.func_74745_c(); ++j) {
                final NBTTagCompound nbttagcompound2 = list2.func_150305_b(j);
                final int id = nbttagcompound2.func_74762_e("Quest");
                final Quest quest = QuestController.instance.quests.get(id);
                if (quest != null) {
                    final QuestData data = new QuestData(quest);
                    data.readEntityFromNBT(nbttagcompound2);
                    activeQuests.put(id, data);
                }
            }
            this.activeQuests = activeQuests;
        }
    }
    
    public void saveNBTData(final NBTTagCompound maincompound) {
        final NBTTagCompound compound = new NBTTagCompound();
        final NBTTagList list = new NBTTagList();
        for (final int quest : this.finishedQuests.keySet()) {
            final NBTTagCompound nbttagcompound = new NBTTagCompound();
            nbttagcompound.func_74768_a("Quest", quest);
            nbttagcompound.func_74772_a("Date", (long)this.finishedQuests.get(quest));
            list.func_74742_a((NBTBase)nbttagcompound);
        }
        compound.func_74782_a("CompletedQuests", (NBTBase)list);
        final NBTTagList list2 = new NBTTagList();
        for (final int quest2 : this.activeQuests.keySet()) {
            final NBTTagCompound nbttagcompound2 = new NBTTagCompound();
            nbttagcompound2.func_74768_a("Quest", quest2);
            this.activeQuests.get(quest2).writeEntityToNBT(nbttagcompound2);
            list2.func_74742_a((NBTBase)nbttagcompound2);
        }
        compound.func_74782_a("ActiveQuests", (NBTBase)list2);
        maincompound.func_74782_a("QuestData", (NBTBase)compound);
    }
    
    public QuestData getQuestCompletion(final EntityPlayer player, final EntityNPCInterface npc) {
        for (final QuestData data : this.activeQuests.values()) {
            final Quest quest = data.quest;
            if (quest != null && quest.completion == EnumQuestCompletion.Npc && quest.completerNpc.equals(npc.func_70005_c_()) && quest.questInterface.isCompleted(player)) {
                return data;
            }
        }
        return null;
    }
    
    public boolean checkQuestCompletion(final EntityPlayer player, final int type) {
        boolean bo = false;
        for (final QuestData data : this.activeQuests.values()) {
            if (data.quest.type != type && type >= 0) {
                continue;
            }
            final QuestInterface inter = data.quest.questInterface;
            if (inter.isCompleted(player)) {
                if (data.isCompleted) {
                    continue;
                }
                if (!data.quest.complete(player, data)) {
                    Server.sendData((EntityPlayerMP)player, EnumPacketClient.MESSAGE, "quest.completed", data.quest.title, 2);
                    Server.sendData((EntityPlayerMP)player, EnumPacketClient.CHAT, "quest.completed", ": ", data.quest.title);
                }
                data.isCompleted = true;
                bo = true;
                EventHooks.onQuestFinished(PlayerData.get(player).scriptData, data.quest);
            }
            else {
                data.isCompleted = false;
            }
        }
        return bo;
    }
}
