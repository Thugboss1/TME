// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import javax.annotation.Nonnull;
import mekanism.common.Resource;
import net.minecraft.creativetab.CreativeTabs;
import mekanism.common.Mekanism;
import mekanism.common.base.IMetaItem;

public class ItemDirtyDust extends ItemMekanism implements IMetaItem
{
    public ItemDirtyDust() {
        this.func_77627_a(true);
        this.func_77637_a((CreativeTabs)Mekanism.tabMekanism);
    }
    
    @Override
    public String getTexture(final int meta) {
        return "Dirty" + Resource.values()[meta].getName() + "Dust";
    }
    
    @Override
    public int getVariants() {
        return Resource.values().length;
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tabs, @Nonnull final NonNullList<ItemStack> itemList) {
        if (this.func_194125_a(tabs)) {
            for (int counter = 0; counter < Resource.values().length; ++counter) {
                itemList.add((Object)new ItemStack((Item)this, 1, counter));
            }
        }
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack item) {
        if (item.func_77952_i() <= Resource.values().length - 1) {
            return "item.dirty" + Resource.values()[item.func_77952_i()].getName() + "Dust";
        }
        return "Invalid";
    }
}
