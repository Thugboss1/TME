// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.augment;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

public interface IAugmentableItem
{
    int getUsedAugmentSlots();
    
    int getTotalAugmentSlots();
    
    boolean isAugmentAcceptable(final ItemStack p0, final int p1);
    
    void setAugment(final ItemStack p0, final int p1);
    
    ItemStack getAugment(final int p0);
    
    ItemStack[] getAllAugments();
    
    ItemStack[] setAllAugments(final ItemStack[] p0);
    
    ItemStack removeAugment(final int p0);
    
    int getNextAvailableSlot();
    
    boolean isAugmented();
    
    NBTTagCompound getSyncNBT();
    
    void readSyncNBT(final NBTTagCompound p0);
}
