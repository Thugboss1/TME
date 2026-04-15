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

public class QuestManual extends QuestInterface
{
    public TreeMap<String, Integer> manuals;
    
    public QuestManual() {
        this.manuals = new TreeMap<String, Integer>();
    }
    
    @Override
    public void readEntityFromNBT(final NBTTagCompound compound) {
        this.manuals = new TreeMap<String, Integer>(NBTTags.getStringIntegerMap(compound.func_150295_c("QuestManual", 10)));
    }
    
    @Override
    public void writeEntityToNBT(final NBTTagCompound compound) {
        compound.func_74782_a("QuestManual", (NBTBase)NBTTags.nbtStringIntegerMap(this.manuals));
    }
    
    @Override
    public boolean isCompleted(final EntityPlayer player) {
        final PlayerQuestData playerdata = PlayerData.get(player).questData;
        final QuestData data = playerdata.activeQuests.get(this.questId);
        if (data == null) {
            return false;
        }
        final HashMap<String, Integer> manual = this.getManual(data);
        if (manual.size() != this.manuals.size()) {
            return false;
        }
        for (final String entity : manual.keySet()) {
            if (!this.manuals.containsKey(entity) || this.manuals.get(entity) > manual.get(entity)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public void handleComplete(final EntityPlayer player) {
    }
    
    public HashMap<String, Integer> getManual(final QuestData data) {
        return NBTTags.getStringIntegerMap(data.extraData.func_150295_c("Manual", 10));
    }
    
    public void setManual(final QuestData data, final HashMap<String, Integer> manual) {
        data.extraData.func_74782_a("Manual", (NBTBase)NBTTags.nbtStringIntegerMap(manual));
    }
    
    @Override
    public IQuestObjective[] getObjectives(final EntityPlayer player) {
        final List<IQuestObjective> list = new ArrayList<IQuestObjective>();
        for (final Map.Entry<String, Integer> entry : this.manuals.entrySet()) {
            list.add(new QuestManualObjective(player, entry.getKey(), entry.getValue()));
        }
        return list.toArray(new IQuestObjective[list.size()]);
    }
    
    class QuestManualObjective implements IQuestObjective
    {
        private final EntityPlayer player;
        private final String entity;
        private final int amount;
        
        public QuestManualObjective(final EntityPlayer player, final String entity, final int amount) {
            this.player = player;
            this.entity = entity;
            this.amount = amount;
        }
        
        @Override
        public int getProgress() {
            final PlayerData data = PlayerData.get(this.player);
            final PlayerQuestData playerdata = data.questData;
            final QuestData questdata = playerdata.activeQuests.get(QuestManual.this.questId);
            final HashMap<String, Integer> manual = QuestManual.this.getManual(questdata);
            if (!manual.containsKey(this.entity)) {
                return 0;
            }
            return manual.get(this.entity);
        }
        
        @Override
        public void setProgress(final int progress) {
            if (progress < 0 || progress > this.amount) {
                throw new CustomNPCsException("Progress has to be between 0 and " + this.amount, new Object[0]);
            }
            final PlayerData data = PlayerData.get(this.player);
            final PlayerQuestData playerdata = data.questData;
            final QuestData questdata = playerdata.activeQuests.get(QuestManual.this.questId);
            final HashMap<String, Integer> manual = QuestManual.this.getManual(questdata);
            if (manual.containsKey(this.entity) && manual.get(this.entity) == progress) {
                return;
            }
            manual.put(this.entity, progress);
            QuestManual.this.setManual(questdata, manual);
            data.questData.checkQuestCompletion(this.player, 5);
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
            return I18n.func_74838_a(this.entity) + ": " + this.getProgress() + "/" + this.getMaxProgress();
        }
    }
}
