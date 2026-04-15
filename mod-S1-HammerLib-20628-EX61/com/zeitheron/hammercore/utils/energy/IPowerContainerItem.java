// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.energy;

import net.minecraft.item.ItemStack;

public interface IPowerContainerItem
{
    int receiveEnergy(final ItemStack p0, final int p1, final boolean p2);
    
    int extractEnergy(final ItemStack p0, final int p1, final boolean p2);
    
    int getEnergyStored(final ItemStack p0);
    
    int getMaxEnergyStored(final ItemStack p0);
}
