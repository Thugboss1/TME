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
import mekanism.common.base.IMetaItem;

public class ItemOtherDust extends ItemMekanism implements IMetaItem
{
    public static String[] subtypes;
    
    public ItemOtherDust() {
        this.func_77627_a(true);
    }
    
    @Override
    public String getTexture(final int meta) {
        if (meta == 2) {
            return null;
        }
        return ItemOtherDust.subtypes[meta] + "Dust";
    }
    
    @Override
    public int getVariants() {
        return ItemOtherDust.subtypes.length;
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tabs, @Nonnull final NonNullList<ItemStack> itemList) {
        if (this.func_194125_a(tabs)) {
            for (int counter = 0; counter < ItemOtherDust.subtypes.length; ++counter) {
                if (counter != 2) {
                    itemList.add((Object)new ItemStack((Item)this, 1, counter));
                }
            }
        }
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack item) {
        return "item." + ItemOtherDust.subtypes[item.func_77952_i()].toLowerCase(Locale.ROOT) + "Dust";
    }
    
    static {
        ItemOtherDust.subtypes = new String[] { "Diamond", "Steel", "null", "Sulfur", "Lithium", "RefinedObsidian", "Obsidian" };
    }
}
