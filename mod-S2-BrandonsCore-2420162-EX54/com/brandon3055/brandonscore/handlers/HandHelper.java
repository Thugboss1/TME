// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.handlers;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;

public class HandHelper
{
    public static ItemStack getMainFirst(final EntityPlayer player) {
        if (!player.func_184614_ca().func_190926_b()) {
            return player.func_184614_ca();
        }
        return player.func_184592_cb();
    }
    
    public static ItemStack getOffFirst(final EntityPlayer player) {
        if (!player.func_184592_cb().func_190926_b()) {
            return player.func_184592_cb();
        }
        return player.func_184614_ca();
    }
    
    public static ItemStack getItem(final EntityPlayer player, final Item item) {
        if (!player.func_184614_ca().func_190926_b() && player.func_184614_ca().func_77973_b() == item) {
            return player.func_184614_ca();
        }
        if (!player.func_184592_cb().func_190926_b() && player.func_184592_cb().func_77973_b() == item) {
            return player.func_184592_cb();
        }
        return ItemStack.field_190927_a;
    }
    
    public static ItemStack getItemStack(final EntityPlayer player, final ItemStack itemStack) {
        if (!player.func_184614_ca().func_190926_b() && player.func_184614_ca().func_77973_b() == itemStack.func_77973_b() && player.func_184614_ca().func_77952_i() == itemStack.func_77952_i()) {
            return player.func_184614_ca();
        }
        if (!player.func_184592_cb().func_190926_b() && player.func_184592_cb().func_77973_b() == itemStack.func_77973_b() && player.func_184592_cb().func_77952_i() == itemStack.func_77952_i()) {
            return player.func_184592_cb();
        }
        return ItemStack.field_190927_a;
    }
    
    public static boolean isHoldingItemEther(final EntityPlayer player, final Item item) {
        return (!player.func_184614_ca().func_190926_b() && player.func_184614_ca().func_77973_b() == item) || (!player.func_184592_cb().func_190926_b() && player.func_184592_cb().func_77973_b() == item);
    }
}
