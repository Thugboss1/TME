// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.api;

import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;

public interface IFOVModifierItem
{
    float getNewFOV(final EntityPlayer p0, final ItemStack p1, final float p2, final float p3, final EntityEquipmentSlot p4);
}
