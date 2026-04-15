// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.items;

import net.minecraft.item.ItemStack;

public interface IBloodChargeable
{
    boolean canBeCharged(final ItemStack p0);
    
    int charge(final ItemStack p0, final int p1);
}
