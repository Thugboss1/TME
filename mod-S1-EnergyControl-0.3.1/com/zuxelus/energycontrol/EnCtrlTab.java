// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol;

import net.minecraft.client.resources.I18n;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zuxelus.energycontrol.init.ModItems;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;

public class EnCtrlTab extends CreativeTabs
{
    private static ItemStack itemEnergyKit;
    
    public EnCtrlTab() {
        super("Energy Control");
    }
    
    @SideOnly(Side.CLIENT)
    public ItemStack func_151244_d() {
        if (EnCtrlTab.itemEnergyKit == null) {
            EnCtrlTab.itemEnergyKit = new ItemStack(ModItems.itemKit);
        }
        return EnCtrlTab.itemEnergyKit;
    }
    
    @SideOnly(Side.CLIENT)
    public ItemStack func_78016_d() {
        return new ItemStack(ModItems.itemKit);
    }
    
    @SideOnly(Side.CLIENT)
    public String func_78024_c() {
        return I18n.func_135052_a("ec.creativetab", new Object[0]);
    }
}
