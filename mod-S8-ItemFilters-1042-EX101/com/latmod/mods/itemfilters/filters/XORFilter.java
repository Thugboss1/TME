// 
// Decompiled by Procyon v0.6.0
// 

package com.latmod.mods.itemfilters.filters;

import net.minecraft.nbt.NBTBase;
import com.latmod.mods.itemfilters.api.IItemFilter;
import com.latmod.mods.itemfilters.item.ItemMissing;
import com.latmod.mods.itemfilters.api.ItemFiltersAPI;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public class XORFilter extends LogicFilter implements INBTSerializable<NBTTagCompound>
{
    public ItemStack left;
    public ItemStack right;
    
    public XORFilter() {
        this.left = ItemStack.field_190927_a;
        this.right = ItemStack.field_190927_a;
    }
    
    public String getID() {
        return "xor";
    }
    
    public boolean filter(final ItemStack stack) {
        return ItemFiltersAPI.filter(this.left, stack) != ItemFiltersAPI.filter(this.right, stack);
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound nbt = new NBTTagCompound();
        if (!this.left.func_190926_b()) {
            nbt.func_74782_a("l", ItemMissing.write(this.left, false));
        }
        if (!this.right.func_190926_b()) {
            nbt.func_74782_a("r", ItemMissing.write(this.right, false));
        }
        return nbt;
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        this.left = ItemMissing.read(nbt.func_74781_a("l"));
        this.right = ItemMissing.read(nbt.func_74781_a("r"));
    }
    
    public void clearCache() {
        super.clearCache();
        final IItemFilter leftf = ItemFiltersAPI.getFilter(this.left);
        if (leftf != null) {
            leftf.clearCache();
        }
        final IItemFilter rightf = ItemFiltersAPI.getFilter(this.right);
        if (rightf != null) {
            rightf.clearCache();
        }
    }
    
    public void resetData() {
        this.left = ItemStack.field_190927_a;
        this.right = ItemStack.field_190927_a;
    }
}
