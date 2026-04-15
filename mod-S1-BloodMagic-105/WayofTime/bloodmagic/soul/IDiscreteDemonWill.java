// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.soul;

import net.minecraft.item.ItemStack;

public interface IDiscreteDemonWill
{
    double getWill(final ItemStack p0);
    
    double drainWill(final ItemStack p0, final double p1);
    
    double getDiscretization(final ItemStack p0);
    
    EnumDemonWillType getType(final ItemStack p0);
}
