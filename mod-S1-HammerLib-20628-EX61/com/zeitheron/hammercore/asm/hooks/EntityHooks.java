// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.asm.hooks;

import net.minecraft.item.ItemStack;
import com.zeitheron.hammercore.event.ItemUseFinishEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import com.zeitheron.hammercore.event.FoodEatenEvent;
import net.minecraft.item.ItemFood;
import net.minecraft.entity.EntityLivingBase;

public class EntityHooks
{
    public static void onItemUseFinish(final EntityLivingBase base) {
        final ItemStack activeItem = base.func_184607_cu();
        if (!activeItem.func_190926_b() && activeItem.func_77973_b() instanceof ItemFood) {
            final FoodEatenEvent fee = new FoodEatenEvent(base, activeItem);
            MinecraftForge.EVENT_BUS.post((Event)fee);
        }
        else {
            final ItemUseFinishEvent iufe = new ItemUseFinishEvent(base, activeItem);
            MinecraftForge.EVENT_BUS.post((Event)iufe);
        }
    }
}
