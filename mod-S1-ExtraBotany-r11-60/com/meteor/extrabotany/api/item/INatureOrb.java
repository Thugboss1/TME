// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.api.item;

import net.minecraft.item.ItemStack;

public interface INatureOrb
{
    void addXP(final ItemStack p0, final int p1);
    
    void setXP(final ItemStack p0, final int p1);
    
    int getXP(final ItemStack p0);
    
    int getMaxXP(final ItemStack p0);
    
    boolean canExportTo(final ItemStack p0, final ItemStack p1);
    
    boolean canReceiveFrom(final ItemStack p0, final ItemStack p1);
}
