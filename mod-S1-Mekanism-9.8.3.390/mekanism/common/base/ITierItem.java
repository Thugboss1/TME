// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.base;

import mekanism.common.tier.BaseTier;
import net.minecraft.item.ItemStack;

public interface ITierItem
{
    BaseTier getBaseTier(final ItemStack p0);
    
    void setBaseTier(final ItemStack p0, final BaseTier p1);
}
