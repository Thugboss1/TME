// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import java.util.Locale;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import javax.annotation.Nonnull;
import net.minecraft.creativetab.CreativeTabs;
import mekanism.common.Resource;
import mekanism.common.base.IMetaItem;

public class ItemCrystal extends ItemMekanism implements IMetaItem
{
    public ItemCrystal() {
        this.func_77627_a(true);
    }
    
    @Override
    public String getTexture(final int meta) {
        return Resource.values()[meta].getName() + "Crystal";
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
            return "item." + Resource.values()[item.func_77952_i()].getName().toLowerCase(Locale.ROOT) + "Crystal";
        }
        return "Invalid";
    }
}
