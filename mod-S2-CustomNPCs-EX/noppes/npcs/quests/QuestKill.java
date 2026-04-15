// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.quests;

import net.minecraft.util.text.translation.I18n;
import noppes.npcs.api.CustomNPCsException;
import java.util.List;
import java.util.ArrayList;
import noppes.npcs.api.handler.data.IQuestObjective;
import java.util.Iterator;
import java.util.HashMap;
import noppes.npcs.controllers.data.PlayerQuestData;
import noppes.npcs.controllers.data.QuestData;
import noppes.npcs.controllers.data.PlayerData;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTBase;
import java.util.Map;
import noppes.npcs.NBTTags;
import net.minecraft.nbt.NBTTagCompound;
import java.util.TreeMap;

public class QuestKill extends QuestInterface
{
    public TreeMap<String, Integer> targets;
    
    public QuestKill() {
        this.targets = new TreeMap<String, Integer>();
    }
    
    @Override
    public void readEntityFromNBT(final NBTTagCompound compound) {
        this.targets = new TreeMap<String, Integer>(NBTTags.getStringIntegerMap(compound.func_150295_c("QuestDialogs", 10)));
    }
    
    @Override
    public void writeEntityToNBT(final NBTTagCompound compound) {
        compound.func_74782_a("QuestDialogs", (NBTBase)NBTTags.nbtStringIntegerMap(this.targets));
    }
    
    @Override
    public boolean isCompleted(final EntityPlayer player) {
        final PlayerQuestData playerdata = PlayerData.get(player).questData;
        final QuestData data = playerdata.activeQuests.get(this.questId);
        if (data == null) {
            return false;
        }
        final HashMap<String, Integer> killed = this.getKilled(data);
        if (killed.size() != this.targets.size()) {
            return false;
        }
        for (final String entity : killed.keySet()) {
            if (!this.targets.containsKey(entity) || this.targets.get(entity) > killed.get(entity)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public void handleComplete(final EntityPlayer player) {
    }
    
    public HashMap<String, Integer> getKilled(final QuestData data) {
        return NBTTags.getStringIntegerMap(data.extraData.func_150295_c("Killed", 10));
    }
    
    public void setKilled(final QuestData data, final HashMap<String, Integer> killed) {
        data.extraData.func_74782_a("Killed", (NBTBase)NBTTags.nbtStringIntegerMap(killed));
    }
    
    @Override
    public IQuestObjective[] getObjectives(final EntityPlayer player) {
        final List<IQuestObjective> list = new ArrayList<IQuestObjective>();
        for (final Map.Entry<String, Integer> entry : this.targets.entrySet()) {
            list.add(new QuestKillObjective(player, entry.getKey(), entry.getValue()));
        }
        return list.toArray(new IQuestObjective[list.size()]);
    }
    
    class QuestKillObjective implements IQuestObjective
    {
        private final EntityPlayer player;
        private final String entity;
        private final int amount;
        
        public QuestKillObjective(final EntityPlayer player, final String entity, final int amount) {
            this.player = player;
            this.entity = entity;
            this.amount = amount;
        }
        
        @Override
        public int getProgress() {
            final PlayerData data = PlayerData.get(this.player);
            final PlayerQuestData playerdata = data.questData;
            final QuestData questdata = playerdata.activeQuests.get(QuestKill.this.questId);
            final HashMap<String, Integer> killed = QuestKill.this.getKilled(questdata);
            if (!killed.containsKey(this.entity)) {
                return 0;
            }
            return killed.get(this.entity);
        }
        
        @Override
        public void setProgress(final int progress) {
            if (progress < 0 || progress > this.amount) {
                throw new CustomNPCsException("Progress has to be between 0 and " + this.amount, new Object[0]);
            }
            final PlayerData data = PlayerData.get(this.player);
            final PlayerQuestData playerdata = data.questData;
            final QuestData questdata = playerdata.activeQuests.get(QuestKill.this.questId);
            final HashMap<String, Integer> killed = QuestKill.this.getKilled(questdata);
            if (killed.containsKey(this.entity) && killed.get(this.entity) == progress) {
                return;
            }
            killed.put(this.entity, progress);
            QuestKill.this.setKilled(questdata, killed);
            data.questData.checkQuestCompletion(this.player, 2);
            data.questData.checkQuestCompletion(this.player, 4);
            data.updateClient = true;
        }
        
        @Override
        public int getMaxProgress() {
            return this.amount;
        }
        
        @Override
        public boolean isCompleted() {
            return this.getProgress() >= this.amount;
        }
        
        @Override
        public String getText() {
            final String name = "entity." + this.entity + ".name";
            String transName = I18n.func_74838_a(name);
            if (name.equals(transName)) {
                transName = this.entity;
            }
            return transName + ": " + this.getProgress() + "/" + this.getMaxProgress();
        }
    }
}
