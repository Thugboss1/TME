// 
// Decompiled by Procyon v0.6.0
// 

package com.latmod.mods.itemfilters.filters;

import com.latmod.mods.itemfilters.api.IItemFilter;
import com.latmod.mods.itemfilters.item.ItemMissing;
import com.latmod.mods.itemfilters.api.ItemFiltersAPI;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraftforge.common.util.INBTSerializable;

public class NOTFilter extends LogicFilter implements INBTSerializable<NBTBase>
{
    public ItemStack filter;
    
    public NOTFilter() {
        this.filter = ItemStack.field_190927_a;
    }
    
    public String getID() {
        return "not";
    }
    
    public boolean filter(final ItemStack stack) {
        return !ItemFiltersAPI.filter(this.filter, stack);
    }
    
    public NBTBase serializeNBT() {
        return ItemMissing.write(this.filter, false);
    }
    
    public void deserializeNBT(final NBTBase nbt) {
        this.filter = ItemMissing.read(nbt);
    }
    
    public void clearCache() {
        super.clearCache();
        final IItemFilter f = ItemFiltersAPI.getFilter(this.filter);
        if (f != null) {
            f.clearCache();
        }
    }
    
    public void resetData() {
        this.filter = ItemStack.field_190927_a;
    }
}
