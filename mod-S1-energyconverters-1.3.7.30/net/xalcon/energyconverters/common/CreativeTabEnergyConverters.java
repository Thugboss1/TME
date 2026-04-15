// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters.common;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.xalcon.energyconverters.common.init.ModBlocks;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;

public class CreativeTabEnergyConverters extends CreativeTabs
{
    public static final CreativeTabEnergyConverters Instance;
    
    private CreativeTabEnergyConverters() {
        super("energy_converters");
    }
    
    public ItemStack func_78016_d() {
        return new ItemStack(Item.func_150898_a((Block)ModBlocks.getEnergyBridge()));
    }
    
    static {
        Instance = new CreativeTabEnergyConverters();
    }
}
