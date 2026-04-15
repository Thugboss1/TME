// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.items;

import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.oredict.OreDictionary;
import com.zeitheron.hammercore.utils.IRegisterListener;
import net.minecraft.item.Item;

public class ItemMaterial extends Item implements IRegisterListener
{
    private final String[] OD;
    private boolean hide;
    
    public ItemMaterial(final String name) {
        this(name, new String[0]);
    }
    
    public ItemMaterial(final String name, final boolean hide) {
        this(name, new String[0]);
        this.hide = hide;
    }
    
    public ItemMaterial(final String name, final String... ods) {
        this.func_77655_b(name);
        this.OD = ods;
    }
    
    public void onRegistered() {
        if (this.OD != null) {
            for (final String o : this.OD) {
                OreDictionary.registerOre(o, (Item)this);
            }
        }
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (!this.hide) {
            super.func_150895_a(tab, (NonNullList)items);
        }
    }
}
