// 
// Decompiled by Procyon v0.6.0
// 

package com.latmod.mods.itemfilters.filters;

import net.minecraft.nbt.NBTBase;
import com.latmod.mods.itemfilters.api.IItemFilter;
import java.util.Collection;
import com.latmod.mods.itemfilters.item.ItemMissing;
import java.util.Iterator;
import com.latmod.mods.itemfilters.api.ItemFiltersAPI;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.nbt.NBTTagList;
import net.minecraftforge.common.util.INBTSerializable;

public class ORFilter extends LogicFilter implements INBTSerializable<NBTTagList>
{
    public final List<ItemStack> items;
    
    public ORFilter() {
        this.items = new ArrayList<ItemStack>();
    }
    
    public String getID() {
        return "or";
    }
    
    public boolean filter(final ItemStack stack) {
        if (this.items.size() == 1) {
            return ItemFiltersAPI.filter(this.items.get(0), stack);
        }
        for (final ItemStack stack2 : this.items) {
            if (ItemFiltersAPI.filter(stack2, stack)) {
                return true;
            }
        }
        return false;
    }
    
    public NBTTagList serializeNBT() {
        final NBTTagList list = new NBTTagList();
        for (final ItemStack stack : this.items) {
            if (!stack.func_190926_b()) {
                list.func_74742_a(ItemMissing.write(stack, true));
            }
        }
        return list;
    }
    
    public void deserializeNBT(final NBTTagList nbt) {
        this.items.clear();
        for (int i = 0; i < nbt.func_74745_c(); ++i) {
            final ItemStack stack = ItemMissing.read(nbt.func_179238_g(i));
            if (!stack.func_190926_b()) {
                this.items.add(stack);
            }
        }
    }
    
    public void getValidItems(final List<ItemStack> list) {
        for (final ItemStack item : this.items) {
            if (ItemFiltersAPI.isFilter(item)) {
                super.getValidItems(list);
                return;
            }
        }
        list.addAll(this.items);
    }
    
    public void clearCache() {
        super.clearCache();
        for (final ItemStack item : this.items) {
            final IItemFilter f = ItemFiltersAPI.getFilter(item);
            if (f != null) {
                f.clearCache();
            }
        }
    }
    
    public void resetData() {
        this.items.clear();
    }
}
