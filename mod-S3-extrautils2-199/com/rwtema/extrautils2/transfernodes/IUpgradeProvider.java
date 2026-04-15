// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.transfernodes;

import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

public interface IUpgradeProvider
{
    @Nullable
    Upgrade getUpgrade(final ItemStack p0);
}
