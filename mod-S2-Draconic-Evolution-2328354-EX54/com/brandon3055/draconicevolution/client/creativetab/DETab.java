// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.creativetab;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.init.Items;
import com.brandon3055.brandonscore.registry.ModFeatureParser;
import net.minecraft.item.Item;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;

public class DETab extends CreativeTabs
{
    private String label;
    private int tab;
    static ItemStack itemStackStaff;
    
    public DETab(final String modid, final String label, final int tab) {
        super(modid);
        this.label = label;
        this.tab = tab;
    }
    
    @SideOnly(Side.CLIENT)
    public ItemStack func_151244_d() {
        if (this.tab == 0) {
            if (DETab.itemStackStaff.func_190926_b()) {
                DETab.itemStackStaff = new ItemStack((Item)DEFeatures.draconicStaffOfPower);
                DEFeatures.draconicStaffOfPower.modifyEnergy(DETab.itemStackStaff, DEFeatures.draconicStaffOfPower.getMaxEnergyStored(DETab.itemStackStaff));
            }
            return DETab.itemStackStaff;
        }
        if (ModFeatureParser.isEnabled((Object)DEFeatures.chaoticCore)) {
            return new ItemStack((Item)DEFeatures.chaoticCore);
        }
        return new ItemStack(Items.field_151061_bv);
    }
    
    @SideOnly(Side.CLIENT)
    public ItemStack func_78016_d() {
        return this.func_151244_d();
    }
    
    public String func_78013_b() {
        return this.label;
    }
    
    static {
        DETab.itemStackStaff = ItemStack.field_190927_a;
    }
}
