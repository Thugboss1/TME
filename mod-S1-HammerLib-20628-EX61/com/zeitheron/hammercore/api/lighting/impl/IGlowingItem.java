// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.lighting.impl;

import net.minecraft.item.Item;
import net.minecraft.block.Block;
import com.zeitheron.hammercore.api.lighting.ColoredLight;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;

public interface IGlowingItem
{
    ColoredLight produceColoredLight(final Entity p0, final ItemStack p1);
    
    default IGlowingItem fromStack(final ItemStack stack) {
        if (!stack.func_190926_b()) {
            final Item item = stack.func_77973_b();
            if (item instanceof IGlowingItem) {
                return (IGlowingItem)item;
            }
            final Block cache;
            if ((cache = Block.func_149634_a(item)) instanceof IGlowingItem) {
                return (IGlowingItem)cache;
            }
        }
        return null;
    }
}
