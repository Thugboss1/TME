// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.controllers.data;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;

public class QuestData
{
    public Quest quest;
    public boolean isCompleted;
    public NBTTagCompound extraData;
    
    public QuestData(final Quest quest) {
        this.extraData = new NBTTagCompound();
        this.quest = quest;
    }
    
    public void writeEntityToNBT(final NBTTagCompound nbttagcompound) {
        nbttagcompound.func_74757_a("QuestCompleted", this.isCompleted);
        nbttagcompound.func_74782_a("ExtraData", (NBTBase)this.extraData);
    }
    
    public void readEntityFromNBT(final NBTTagCompound nbttagcompound) {
        this.isCompleted = nbttagcompound.func_74767_n("QuestCompleted");
        this.extraData = nbttagcompound.func_74775_l("ExtraData");
    }
}
