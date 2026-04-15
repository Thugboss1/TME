// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.api.itemupgrade;

import java.util.List;
import net.minecraft.item.ItemStack;

public interface IUpgradableItem
{
    List<String> getValidUpgrades(final ItemStack p0);
    
    int getMaxUpgradeLevel(final ItemStack p0, final String p1);
}
