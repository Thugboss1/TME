// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.api.energy;

import net.minecraft.item.ItemStack;

public interface IEnergizedItem
{
    double getEnergy(final ItemStack p0);
    
    void setEnergy(final ItemStack p0, final double p1);
    
    double getMaxEnergy(final ItemStack p0);
    
    double getMaxTransfer(final ItemStack p0);
    
    boolean canReceive(final ItemStack p0);
    
    boolean canSend(final ItemStack p0);
}
