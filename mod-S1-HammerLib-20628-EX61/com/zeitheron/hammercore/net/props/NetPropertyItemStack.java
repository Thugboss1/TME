// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.props;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

public class NetPropertyItemStack extends NetPropertyAbstract<ItemStack>
{
    public NetPropertyItemStack(final IPropertyChangeHandler handler) {
        super(handler);
    }
    
    public NetPropertyItemStack(final IPropertyChangeHandler handler, final ItemStack initialValue) {
        super(handler, initialValue);
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        this.get().func_77955_b(nbt);
        return nbt;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        this.value = (T)new ItemStack(nbt);
    }
    
    @Override
    public ItemStack get() {
        final ItemStack val = super.get();
        return (val == null) ? ItemStack.field_190927_a : val;
    }
    
    @Override
    public void set(ItemStack val) {
        if (val == null) {
            val = ItemStack.field_190927_a;
        }
        super.set(val);
    }
}
