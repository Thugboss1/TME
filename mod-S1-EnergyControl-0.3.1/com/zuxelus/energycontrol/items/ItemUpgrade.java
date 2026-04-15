// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items;

import com.zuxelus.energycontrol.init.ModItems;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import com.zuxelus.energycontrol.EnergyControl;
import net.minecraft.item.Item;

public class ItemUpgrade extends Item
{
    public static final int DAMAGE_RANGE = 0;
    public static final int DAMAGE_COLOR = 1;
    public static final int DAMAGE_TOUCH = 2;
    public static final int DAMAGE_WEB = 3;
    
    public ItemUpgrade() {
        this.func_77656_e(0);
        this.func_77627_a(true);
        this.func_77637_a((CreativeTabs)EnergyControl.creativeTab);
    }
    
    public String func_77667_c(final ItemStack stack) {
        final int damage = stack.func_77952_i();
        switch (damage) {
            case 0: {
                return "item.upgrade_range";
            }
            case 1: {
                return "item.upgrade_color";
            }
            case 2: {
                return "item.upgrade_touch";
            }
            case 3: {
                return "item.upgrade_web";
            }
            default: {
                return "";
            }
        }
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (!this.func_194125_a(tab)) {
            return;
        }
        items.add((Object)new ItemStack(ModItems.itemUpgrade, 1, 0));
        items.add((Object)new ItemStack(ModItems.itemUpgrade, 1, 1));
        items.add((Object)new ItemStack(ModItems.itemUpgrade, 1, 2));
        items.add((Object)new ItemStack(ModItems.itemUpgrade, 1, 3));
    }
}
