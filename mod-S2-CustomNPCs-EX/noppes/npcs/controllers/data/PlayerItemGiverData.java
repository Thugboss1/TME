// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.controllers.data;

import noppes.npcs.roles.JobItemGiver;
import net.minecraft.nbt.NBTBase;
import java.util.Map;
import noppes.npcs.NBTTags;
import net.minecraft.nbt.NBTTagCompound;
import java.util.HashMap;

public class PlayerItemGiverData
{
    private HashMap<Integer, Long> itemgivers;
    private HashMap<Integer, Integer> chained;
    
    public PlayerItemGiverData() {
        this.itemgivers = new HashMap<Integer, Long>();
        this.chained = new HashMap<Integer, Integer>();
    }
    
    public void loadNBTData(final NBTTagCompound compound) {
        this.chained = NBTTags.getIntegerIntegerMap(compound.func_150295_c("ItemGiverChained", 10));
        this.itemgivers = NBTTags.getIntegerLongMap(compound.func_150295_c("ItemGiversList", 10));
    }
    
    public void saveNBTData(final NBTTagCompound compound) {
        compound.func_74782_a("ItemGiverChained", (NBTBase)NBTTags.nbtIntegerIntegerMap(this.chained));
        compound.func_74782_a("ItemGiversList", (NBTBase)NBTTags.nbtIntegerLongMap(this.itemgivers));
    }
    
    public boolean hasInteractedBefore(final JobItemGiver jobItemGiver) {
        return this.itemgivers.containsKey(jobItemGiver.itemGiverId);
    }
    
    public long getTime(final JobItemGiver jobItemGiver) {
        return this.itemgivers.get(jobItemGiver.itemGiverId);
    }
    
    public void setTime(final JobItemGiver jobItemGiver, final long day) {
        this.itemgivers.put(jobItemGiver.itemGiverId, day);
    }
    
    public int getItemIndex(final JobItemGiver jobItemGiver) {
        if (this.chained.containsKey(jobItemGiver.itemGiverId)) {
            return this.chained.get(jobItemGiver.itemGiverId);
        }
        return 0;
    }
    
    public void setItemIndex(final JobItemGiver jobItemGiver, final int i) {
        this.chained.put(jobItemGiver.itemGiverId, i);
    }
}
