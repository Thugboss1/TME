// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.quests;

import noppes.npcs.api.handler.data.IQuestObjective;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;

public abstract class QuestInterface
{
    public int questId;
    
    public abstract void writeEntityToNBT(final NBTTagCompound p0);
    
    public abstract void readEntityFromNBT(final NBTTagCompound p0);
    
    public abstract boolean isCompleted(final EntityPlayer p0);
    
    public abstract void handleComplete(final EntityPlayer p0);
    
    public abstract IQuestObjective[] getObjectives(final EntityPlayer p0);
}
