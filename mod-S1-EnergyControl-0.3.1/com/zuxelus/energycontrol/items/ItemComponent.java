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

public class ItemComponent extends Item
{
    public static final int ADVANCED_CIRCUIT = 0;
    public static final int BASIC_CIRCUIT = 1;
    public static final int MACHINE_CASING = 2;
    public static final int RADIO_TRANSMITTER = 3;
    public static final int STRONG_STRING = 4;
    
    public ItemComponent() {
        this.func_77656_e(0);
        this.func_77627_a(true);
        this.func_77637_a((CreativeTabs)EnergyControl.creativeTab);
    }
    
    public String func_77667_c(final ItemStack stack) {
        final int damage = stack.func_77952_i();
        switch (damage) {
            case 0: {
                return "item.advanced_circuit";
            }
            case 1: {
                return "item.basic_circuit";
            }
            case 2: {
                return "item.machine_casing";
            }
            case 3: {
                return "item.radio_transmitter";
            }
            case 4: {
                return "item.strong_string";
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
        items.add((Object)new ItemStack(ModItems.itemComponent, 1, 0));
        items.add((Object)new ItemStack(ModItems.itemComponent, 1, 1));
        items.add((Object)new ItemStack(ModItems.itemComponent, 1, 2));
        items.add((Object)new ItemStack(ModItems.itemComponent, 1, 3));
        items.add((Object)new ItemStack(ModItems.itemComponent, 1, 4));
    }
}
