// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.item;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

public class ItemStorageCore
{
    protected ItemStack item;
    protected int amount;
    protected int capacity;
    protected boolean locked;
    
    public ItemStorageCore readFromNBT(final NBTTagCompound nbt) {
        return this;
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        return nbt;
    }
    
    public ItemStorageCore setLock(final ItemStack stack) {
        return this;
    }
    
    public void setLocked(final boolean lock) {
        if (lock) {
            this.setLocked();
        }
        else {
            this.clearLocked();
        }
    }
    
    public void setLocked() {
        if (this.locked || this.item.func_190926_b()) {
            return;
        }
        this.locked = true;
    }
    
    public void clearLocked() {
        this.locked = false;
        if (this.amount <= 0) {
            this.item = ItemStack.field_190927_a;
        }
    }
    
    public void setItem(final ItemStack stack) {
        if (stack.func_190926_b()) {
            this.item = ItemStack.field_190927_a;
            this.amount = 0;
        }
        else {
            (this.item = stack).func_190920_e(1);
            this.amount = stack.func_190916_E();
        }
    }
    
    public void setCapacity(final int capacity) {
        this.capacity = capacity;
    }
    
    public boolean isLocked() {
        return this.locked;
    }
    
    public int getSpace() {
        if (this.item.func_190926_b()) {
            return this.capacity;
        }
        return (this.amount >= this.capacity) ? 0 : (this.capacity - this.amount);
    }
}
