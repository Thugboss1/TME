// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items;

import net.minecraft.item.EnumRarity;
import net.minecraft.creativetab.CreativeTabs;
import com.zuxelus.energycontrol.EnergyControl;
import ic2.core.ref.ItemName;
import ic2.core.item.ItemBattery;

public class ItemAFB extends ItemBattery
{
    public static final double CAPACITY = 1.0E8;
    public static final int TIER = 5;
    
    public ItemAFB() {
        super((ItemName)null, 1.0E8, 32768.0, 5);
        this.func_77637_a((CreativeTabs)EnergyControl.creativeTab);
        this.setRarity(EnumRarity.UNCOMMON);
    }
}
