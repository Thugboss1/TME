// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import javax.annotation.Nonnull;
import net.minecraft.creativetab.CreativeTabs;
import mekanism.common.Mekanism;
import mekanism.common.base.IMetaItem;

public class ItemHDPE extends ItemMekanism implements IMetaItem
{
    public ItemHDPE() {
        this.func_77627_a(true);
        this.func_77637_a((CreativeTabs)Mekanism.tabMekanism);
    }
    
    @Override
    public String getTexture(final int meta) {
        return PlasticItem.values()[meta].getName();
    }
    
    @Override
    public int getVariants() {
        return PlasticItem.values().length;
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tabs, @Nonnull final NonNullList<ItemStack> itemList) {
        if (this.func_194125_a(tabs)) {
            for (int counter = 0; counter < PlasticItem.values().length; ++counter) {
                itemList.add((Object)new ItemStack((Item)this, 1, counter));
            }
        }
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack item) {
        return "item." + PlasticItem.values()[item.func_77952_i()].getName();
    }
    
    public enum PlasticItem
    {
        PELLET("HDPEPellet"), 
        ROD("HDPERod"), 
        SHEET("HDPESheet"), 
        STICK("PlaStick");
        
        private String name;
        
        private PlasticItem(final String itemName) {
            this.name = itemName;
        }
        
        public String getName() {
            return this.name;
        }
    }
}
