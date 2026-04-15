// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.misc;

import com.verdantartifice.thaumicwonders.common.items.ItemsTW;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;

public class CreativeTabTW extends CreativeTabs
{
    public CreativeTabTW(final String label) {
        super(label);
    }
    
    public CreativeTabTW(final int index, final String label) {
        super(index, label);
    }
    
    public ItemStack func_78016_d() {
        return new ItemStack(ItemsTW.FLYING_CARPET);
    }
}
