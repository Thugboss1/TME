// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.items.tools;

import net.minecraft.item.ItemStack;

public interface IAOEWeapon
{
    double getWeaponAOE(final ItemStack p0);
    
    default double getMaxWeaponAOE(final ItemStack stack) {
        return this.getWeaponAOE(stack);
    }
    
    void setWeaponAOE(final ItemStack p0, final double p1);
}
