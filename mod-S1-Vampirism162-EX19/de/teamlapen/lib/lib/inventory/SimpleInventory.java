// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.lib.inventory;

import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.inventory.IInventory;
import de.teamlapen.lib.lib.util.ItemStackUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;

public abstract class SimpleInventory implements InventorySlot.IInventorySlotInventory
{
    protected final InventorySlot[] slots;
    private InventoryContainer container;
    
    public SimpleInventory(final InventorySlot[] slots) {
        this.slots = slots;
    }
    
    public void func_174888_l() {
    }
    
    public void func_174886_c(final EntityPlayer player) {
    }
    
    public ItemStack func_70298_a(final int index, final int count) {
        final ItemStack removed = ItemStackUtil.decrIInventoryStackSize((IInventory)this, index, count);
        if (!removed.func_190926_b()) {
            this.onContentChanged();
        }
        return removed;
    }
    
    public ITextComponent func_145748_c_() {
        return (ITextComponent)(this.func_145818_k_() ? new TextComponentString(this.func_70005_c_()) : new TextComponentTranslation(this.func_70005_c_(), new Object[0]));
    }
    
    public int func_174887_a_(final int id) {
        return 0;
    }
    
    public int func_174890_g() {
        return 0;
    }
    
    public int func_70297_j_() {
        return 64;
    }
    
    public int func_70302_i_() {
        return this.slots.length;
    }
    
    @Override
    public InventorySlot[] getSlots() {
        return this.slots;
    }
    
    public ItemStack func_70301_a(final int index) {
        return (index >= this.func_70302_i_()) ? ItemStack.field_190927_a : this.slots[index].stack;
    }
    
    public boolean func_145818_k_() {
        return false;
    }
    
    public boolean func_191420_l() {
        for (final InventorySlot slot : this.slots) {
            if (!slot.stack.func_190926_b()) {
                return false;
            }
        }
        return true;
    }
    
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        return this.slots[slot].itemSelector == null || stack.func_190926_b() || this.slots[slot].itemSelector.isItemAllowed(stack);
    }
    
    public boolean func_70300_a(final EntityPlayer player) {
        return true;
    }
    
    public void func_70296_d() {
    }
    
    public void func_174889_b(final EntityPlayer player) {
    }
    
    public ItemStack func_70304_b(final int index) {
        if (this.slots[index] != null) {
            final ItemStack itemstack = this.slots[index].stack;
            this.slots[index].stack = ItemStack.field_190927_a;
            this.onContentChanged();
            return itemstack;
        }
        return ItemStack.field_190927_a;
    }
    
    public void setChangeListener(final InventoryContainer container) {
        this.container = container;
    }
    
    public void func_174885_b(final int id, final int value) {
    }
    
    public void func_70299_a(final int index, final ItemStack stack) {
        this.slots[index].stack = stack;
        if (stack.func_190916_E() > this.func_70297_j_()) {
            stack.func_190920_e(this.func_70297_j_());
        }
        this.onContentChanged();
    }
    
    private void onContentChanged() {
        if (this.container != null) {
            this.container.onInventoryChanged();
        }
    }
}
