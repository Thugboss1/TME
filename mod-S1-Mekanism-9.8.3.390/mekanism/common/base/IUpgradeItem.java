// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.base;

import mekanism.common.Upgrade;
import net.minecraft.item.ItemStack;

public interface IUpgradeItem
{
    Upgrade getUpgradeType(final ItemStack p0);
}
