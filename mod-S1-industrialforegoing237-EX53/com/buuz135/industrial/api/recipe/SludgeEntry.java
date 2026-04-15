// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.api.recipe;

import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import java.util.List;

public class SludgeEntry
{
    public static List<SludgeEntry> SLUDGE_RECIPES;
    private ItemStack stack;
    private int weight;
    
    public SludgeEntry(final ItemStack stack, final int weight) {
        this.stack = stack;
        this.weight = weight;
    }
    
    public ItemStack getStack() {
        return this.stack;
    }
    
    public int getWeight() {
        return this.weight;
    }
    
    static {
        SludgeEntry.SLUDGE_RECIPES = new ArrayList<SludgeEntry>();
    }
}
