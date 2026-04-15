// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.items;

import java.util.Iterator;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import java.util.HashMap;
import java.util.Map;

public class ItemSimpleSubs extends ItemBCore
{
    public final Map<Integer, String> nameMap;
    
    public ItemSimpleSubs(final String[] names) {
        this.nameMap = new HashMap<Integer, String>();
        if (names.length > 0) {
            for (final String s : names) {
                final int meta = Integer.parseInt(s.substring(0, s.indexOf(":")));
                this.nameMap.put(meta, s.substring(s.indexOf(":") + 1));
            }
            this.func_77627_a(true);
        }
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            if (this.nameMap.size() > 0) {
                for (final Integer i : this.nameMap.keySet()) {
                    subItems.add((Object)new ItemStack((Item)this, 1, (int)i));
                }
            }
            else {
                super.func_150895_a(tab, (NonNullList)subItems);
            }
        }
    }
    
    @Override
    public String func_77667_c(final ItemStack stack) {
        if (this.func_77614_k() && this.nameMap.containsKey(stack.func_77952_i())) {
            return (super.func_77667_c(stack) + "." + this.nameMap.get(stack.func_77952_i())).replaceAll("=", ".");
        }
        return super.func_77667_c(stack);
    }
}
