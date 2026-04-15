// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.props;

import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.hammercore.utils.inventory.IInventoryListener;
import com.zeitheron.hammercore.utils.inventory.InventoryDummy;

public class NetPropertyInventoryDummy extends NetPropertyAbstract<InventoryDummy> implements IInventoryListener
{
    public NetPropertyInventoryDummy(final IPropertyChangeHandler handler) {
        super(handler);
    }
    
    public NetPropertyInventoryDummy(final IPropertyChangeHandler handler, final InventoryDummy initialValue) {
        super(handler, initialValue);
        if (this.value != null) {
            ((InventoryDummy)this.value).listener = this;
        }
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        this.value = (T)new InventoryDummy(0);
        ((InventoryDummy)this.value).readFromNBT(nbt);
        ((InventoryDummy)this.value).listener = this;
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        ((InventoryDummy)this.value).writeToNBT(nbt);
        return nbt;
    }
    
    @Override
    public void set(final InventoryDummy val) {
        super.set(val);
        if (this.value != null) {
            ((InventoryDummy)this.value).listener = this;
        }
    }
    
    public InventoryDummy getInventory() {
        return (InventoryDummy)this.value;
    }
    
    @Override
    public void slotChange(final int slot, final ItemStack stack) {
        this.handler.notifyOfChange(this);
        if (this.syncOnChange) {
            this.handler.sendChangesToNearby();
        }
    }
}
