// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.items.armor;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import cofh.redstoneflux.api.IEnergyContainerItem;

public interface ICustomArmor extends IEnergyContainerItem
{
    float getProtectionPoints(final ItemStack p0);
    
    float getRecoveryRate(final ItemStack p0);
    
    float getSpeedModifier(final ItemStack p0, final EntityPlayer p1);
    
    float getJumpModifier(final ItemStack p0, final EntityPlayer p1);
    
    boolean hasHillStep(final ItemStack p0, final EntityPlayer p1);
    
    float getFireResistance(final ItemStack p0);
    
    boolean[] hasFlight(final ItemStack p0);
    
    float getFlightSpeedModifier(final ItemStack p0, final EntityPlayer p1);
    
    float getFlightVModifier(final ItemStack p0, final EntityPlayer p1);
    
    int getEnergyPerProtectionPoint();
    
    void modifyEnergy(final ItemStack p0, final int p1);
}
