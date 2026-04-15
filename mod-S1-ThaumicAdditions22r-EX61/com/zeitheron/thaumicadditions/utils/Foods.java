// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.utils;

import net.minecraft.item.ItemFood;
import com.zeitheron.thaumicadditions.init.BlocksTAR;
import net.minecraft.item.Item;

public class Foods
{
    public static boolean isSpecialFood(final Item item) {
        return item.getClass().getName().equals("vazkii.botania.common.item.relic.ItemInfiniteFruit") || item.getRegistryName().equals((Object)BlocksTAR.CAKE.getRegistryName());
    }
    
    public static boolean isFood(final Item item) {
        return item instanceof ItemFood || isSpecialFood(item);
    }
}
