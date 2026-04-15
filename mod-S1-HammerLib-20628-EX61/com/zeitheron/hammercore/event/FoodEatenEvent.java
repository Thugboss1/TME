// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.event;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;

public class FoodEatenEvent extends ItemUseFinishEvent
{
    public FoodEatenEvent(final EntityLivingBase living, final ItemStack stack) {
        super(living, stack);
    }
}
