// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.implementations.items;

import appeng.api.config.AccessRestriction;
import appeng.api.config.Actionable;
import net.minecraft.item.ItemStack;

public interface IAEItemPowerStorage
{
    double injectAEPower(final ItemStack p0, final double p1, final Actionable p2);
    
    double extractAEPower(final ItemStack p0, final double p1, final Actionable p2);
    
    double getAEMaxPower(final ItemStack p0);
    
    double getAECurrentPower(final ItemStack p0);
    
    AccessRestriction getPowerFlow(final ItemStack p0);
}
