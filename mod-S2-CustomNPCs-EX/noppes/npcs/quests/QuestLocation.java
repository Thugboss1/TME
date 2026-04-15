// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.quests;

import net.minecraft.util.text.translation.I18n;
import noppes.npcs.api.CustomNPCsException;
import java.util.List;
import java.util.ArrayList;
import noppes.npcs.api.handler.data.IQuestObjective;
import noppes.npcs.controllers.data.PlayerQuestData;
import noppes.npcs.controllers.data.QuestData;
import noppes.npcs.controllers.data.PlayerData;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;

public class QuestLocation extends QuestInterface
{
    public String location;
    public String location2;
    public String location3;
    
    public QuestLocation() {
        this.location = "";
        this.location2 = "";
        this.location3 = "";
    }
    
    @Override
    public void readEntityFromNBT(final NBTTagCompound compound) {
        this.location = compound.func_74779_i("QuestLocation");
        this.location2 = compound.func_74779_i("QuestLocation2");
        this.location3 = compound.func_74779_i("QuestLocation3");
    }
    
    @Override
    public void writeEntityToNBT(final NBTTagCompound compound) {
        compound.func_74778_a("QuestLocation", this.location);
        compound.func_74778_a("QuestLocation2", this.location2);
        compound.func_74778_a("QuestLocation3", this.location3);
    }
    
    @Override
    public boolean isCompleted(final EntityPlayer player) {
        final PlayerQuestData playerdata = PlayerData.get(player).questData;
        final QuestData data = playerdata.activeQuests.get(this.questId);
        return data != null && this.getFound(data, 0);
    }
    
    @Override
    public void handleComplete(final EntityPlayer player) {
    }
    
    public boolean getFound(final QuestData data, final int i) {
        if (i == 1) {
            return data.extraData.func_74767_n("LocationFound");
        }
        if (i == 2) {
            return data.extraData.func_74767_n("Location2Found");
        }
        if (i == 3) {
            return data.extraData.func_74767_n("Location3Found");
        }
        return (this.location.isEmpty() || data.extraData.func_74767_n("LocationFound")) && (this.location2.isEmpty() || data.extraData.func_74767_n("Location2Found")) && (this.location3.isEmpty() || data.extraData.func_74767_n("Location3Found"));
    }
    
    public boolean setFound(final QuestData data, final String location) {
        if (location.equalsIgnoreCase(this.location) && !data.extraData.func_74767_n("LocationFound")) {
            data.extraData.func_74757_a("LocationFound", true);
            return true;
        }
        if (location.equalsIgnoreCase(this.location2) && !data.extraData.func_74767_n("LocationFound2")) {
            data.extraData.func_74757_a("Location2Found", true);
            return true;
        }
        if (location.equalsIgnoreCase(this.location3) && !data.extraData.func_74767_n("LocationFound3")) {
            data.extraData.func_74757_a("Location3Found", true);
            return true;
        }
        return false;
    }
    
    @Override
    public IQuestObjective[] getObjectives(final EntityPlayer player) {
        final List<IQuestObjective> list = new ArrayList<IQuestObjective>();
        if (!this.location.isEmpty()) {
            list.add(new QuestLocationObjective(player, this.location, "LocationFound"));
        }
        if (!this.location2.isEmpty()) {
            list.add(new QuestLocationObjective(player, this.location2, "Location2Found"));
        }
        if (!this.location3.isEmpty()) {
            list.add(new QuestLocationObjective(player, this.location3, "Location3Found"));
        }
        return list.toArray(new IQuestObjective[list.size()]);
    }
    
    class QuestLocationObjective implements IQuestObjective
    {
        private final EntityPlayer player;
        private final String location;
        private final String nbtName;
        
        public QuestLocationObjective(final EntityPlayer player, final String location, final String nbtName) {
            this.player = player;
            this.location = location;
            this.nbtName = nbtName;
        }
        
        @Override
        public int getProgress() {
            return this.isCompleted() ? 1 : 0;
        }
        
        @Override
        public void setProgress(final int progress) {
            if (progress < 0 || progress > 1) {
                throw new CustomNPCsException("Progress has to be 0 or 1", new Object[0]);
            }
            final PlayerData data = PlayerData.get(this.player);
            final QuestData questData = data.questData.activeQuests.get(QuestLocation.this.questId);
            final boolean completed = questData.extraData.func_74767_n(this.nbtName);
            if ((completed && progress == 1) || (!completed && progress == 0)) {
                return;
            }
            questData.extraData.func_74757_a(this.nbtName, progress == 1);
            data.questData.checkQuestCompletion(this.player, 3);
            data.updateClient = true;
        }
        
        @Override
        public int getMaxProgress() {
            return 1;
        }
        
        @Override
        public boolean isCompleted() {
            final PlayerData data = PlayerData.get(this.player);
            final QuestData questData = data.questData.activeQuests.get(QuestLocation.this.questId);
            return questData.extraData.func_74767_n(this.nbtName);
        }
        
        @Override
        public String getText() {
            final String found = I18n.func_74838_a("quest.found");
            final String notfound = I18n.func_74838_a("quest.notfound");
            return this.location + ": " + (this.isCompleted() ? found : notfound);
        }
    }
}
