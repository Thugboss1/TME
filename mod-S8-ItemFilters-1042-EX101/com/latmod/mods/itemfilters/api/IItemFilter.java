// 
// Decompiled by Procyon v0.6.0
// 

package com.latmod.mods.itemfilters.api;

import java.util.Iterator;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;

public interface IItemFilter
{
    boolean filter(final ItemStack p0);
    
    @SideOnly(Side.CLIENT)
    default void openEditingGUI(final Runnable save) {
    }
    
    default void getValidItems(final List<ItemStack> list) {
        final NonNullList<ItemStack> allItems = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        for (final Item item : Item.field_150901_e) {
            item.func_150895_a(CreativeTabs.field_78027_g, (NonNullList)allItems);
        }
        for (final ItemStack stack : allItems) {
            if (this.filter(stack)) {
                list.add(stack);
            }
        }
    }
    
    default void clearCache() {
    }
    
    default void resetData() {
    }
}
