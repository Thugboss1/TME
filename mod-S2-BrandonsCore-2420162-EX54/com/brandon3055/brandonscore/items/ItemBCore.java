// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.items;

import com.brandon3055.brandonscore.registry.ModFeatureParser;
import net.minecraft.item.ItemStack;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.item.Item;

public class ItemBCore extends Item
{
    public Map<Integer, String> nameMap;
    
    public ItemBCore() {
        this.nameMap = new HashMap<Integer, String>();
    }
    
    public ItemBCore(final Map<Integer, String> nameMap) {
        this.nameMap = new HashMap<Integer, String>();
        this.nameMap = nameMap;
    }
    
    public ItemBCore addName(final int damage, final String name) {
        this.nameMap.put(damage, name);
        return this;
    }
    
    public String func_77667_c(final ItemStack stack) {
        if (this.func_77614_k() && this.nameMap.containsKey(stack.func_77952_i())) {
            return super.func_77667_c(stack) + "." + this.nameMap.get(stack.func_77952_i());
        }
        return super.func_77667_c(stack);
    }
    
    public boolean isItemEnabled() {
        return ModFeatureParser.isEnabled(this);
    }
}
