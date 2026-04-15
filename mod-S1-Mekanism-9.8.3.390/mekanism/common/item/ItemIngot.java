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

public class ItemIngot extends ItemMekanism implements IMetaItem
{
    public static String[] en_USNames;
    
    public ItemIngot() {
        this.func_77627_a(true);
    }
    
    @Override
    public String getTexture(final int meta) {
        return ItemIngot.en_USNames[meta] + "Ingot";
    }
    
    @Override
    public int getVariants() {
        return ItemIngot.en_USNames.length;
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tabs, @Nonnull final NonNullList<ItemStack> itemList) {
        if (this.func_194125_a(tabs)) {
            for (int counter = 0; counter < ItemIngot.en_USNames.length; ++counter) {
                itemList.add((Object)new ItemStack((Item)this, 1, counter));
            }
        }
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack item) {
        return "item." + ItemIngot.en_USNames[item.func_77952_i()].toLowerCase(Locale.ROOT) + "Ingot";
    }
    
    static {
        ItemIngot.en_USNames = new String[] { "Obsidian", "Osmium", "Bronze", "Glowstone", "Steel", "Copper", "Tin" };
    }
}
