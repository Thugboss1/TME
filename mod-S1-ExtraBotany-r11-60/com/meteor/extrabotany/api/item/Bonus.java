// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.api.item;

import net.minecraft.item.ItemStack;
import java.util.Iterator;
import java.util.List;

public class Bonus
{
    public static int sum(final List<WeightCategory> categorys) {
        int weightSum = 0;
        for (final WeightCategory wc : categorys) {
            weightSum += wc.getWeight();
        }
        return weightSum;
    }
    
    public static void addItem(final ItemStack stack, final int weight, final List<WeightCategory> categorys) {
        final WeightCategory w = new WeightCategory(stack, weight);
        categorys.add(w);
    }
}
