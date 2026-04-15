// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.iface;

import net.minecraft.item.ItemStack;

public interface IPurificationAsh
{
    double getTotalPurity(final ItemStack p0);
    
    double getMaxPurity(final ItemStack p0);
    
    double getPurityRate(final ItemStack p0);
}
