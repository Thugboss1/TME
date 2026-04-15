// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.charging;

import net.minecraft.item.ItemStack;

public interface IChargeHandler<T extends AbstractCharge>
{
    String getId();
    
    boolean canCharge(final ItemStack p0, final T p1);
    
    T charge(final ItemStack p0, final T p1, final boolean p2);
}
