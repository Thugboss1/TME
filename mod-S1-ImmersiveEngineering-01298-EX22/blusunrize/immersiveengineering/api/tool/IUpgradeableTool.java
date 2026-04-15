// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.tool;

import net.minecraft.inventory.Slot;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

public interface IUpgradeableTool
{
    NBTTagCompound getUpgrades(final ItemStack p0);
    
    void clearUpgrades(final ItemStack p0);
    
    void finishUpgradeRecalculation(final ItemStack p0);
    
    void recalculateUpgrades(final ItemStack p0);
    
    boolean canTakeFromWorkbench(final ItemStack p0);
    
    void removeFromWorkbench(final EntityPlayer p0, final ItemStack p1);
    
    boolean canModify(final ItemStack p0);
    
    Slot[] getWorkbenchSlots(final Container p0, final ItemStack p1);
}
