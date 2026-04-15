// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ClickType;

public interface ISlotClick
{
    ItemStack slotClick(final DynamicContainer p0, final int p1, final int p2, final ClickType p3, final EntityPlayer p4);
}
