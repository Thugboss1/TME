// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items;

import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import com.zuxelus.energycontrol.EnergyControl;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemLight extends ItemBlock
{
    public ItemLight(final Block block) {
        super(block);
        this.func_77656_e(0);
        this.func_77627_a(true);
        this.func_77637_a((CreativeTabs)EnergyControl.creativeTab);
    }
    
    public int func_77647_b(final int damage) {
        return damage;
    }
    
    public String func_77667_c(final ItemStack item) {
        return "tile.eclight" + item.func_77952_i();
    }
}
