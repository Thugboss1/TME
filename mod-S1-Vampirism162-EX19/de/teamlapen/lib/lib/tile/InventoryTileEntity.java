// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.lib.tile;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import de.teamlapen.lib.lib.inventory.InventoryContainer;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.InventoryPlayer;
import javax.annotation.Nonnull;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import de.teamlapen.lib.lib.util.ItemStackUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.lib.lib.inventory.InventorySlot;
import net.minecraft.inventory.IInventory;
import net.minecraft.tileentity.TileEntity;

public abstract class InventoryTileEntity extends TileEntity implements IInventory, InventorySlot.IInventorySlotInventory
{
    protected final int MAX_DIST_SQRT = 40;
    private InventorySlot[] slots;
    
    public InventoryTileEntity(final InventorySlot[] slots) {
        this.slots = slots;
    }
    
    public void func_174888_l() {
        for (int i = 0; i < this.slots.length; ++i) {
            this.slots[i] = null;
        }
    }
    
    public void func_174886_c(final EntityPlayer player) {
    }
    
    public ItemStack func_70298_a(final int slot, final int amt) {
        return ItemStackUtil.decrIInventoryStackSize((IInventory)this, slot, amt);
    }
    
    @Nonnull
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
    
    public Container getNewInventoryContainer(final InventoryPlayer inv) {
        return new InventoryContainer(inv, this);
    }
    
    public int func_70302_i_() {
        return this.slots.length;
    }
    
    public InventorySlot[] getSlots() {
        return this.slots;
    }
    
    public ItemStack func_70301_a(final int slot) {
        return this.slots[slot].stack;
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
        return player.func_174818_b(this.func_174877_v()) < 40.0;
    }
    
    public void func_174889_b(final EntityPlayer player) {
    }
    
    public void func_145839_a(final NBTTagCompound tagCompound) {
        super.func_145839_a(tagCompound);
        for (final InventorySlot slot1 : this.slots) {
            slot1.stack = ItemStack.field_190927_a;
        }
        final NBTTagList tagList = tagCompound.func_150295_c("Inventory", 10);
        for (int i = 0; i < tagList.func_74745_c(); ++i) {
            final NBTTagCompound tag = tagList.func_150305_b(i);
            final byte slot2 = tag.func_74771_c("Slot");
            if (slot2 >= 0 && slot2 < this.slots.length) {
                this.slots[slot2].stack = new ItemStack(tag);
            }
        }
    }
    
    public ItemStack func_70304_b(final int index) {
        if (this.slots[index] != null) {
            final ItemStack itemstack = this.slots[index].stack;
            this.slots[index].stack = ItemStack.field_190927_a;
            return itemstack;
        }
        return ItemStack.field_190927_a;
    }
    
    public void func_174885_b(final int id, final int value) {
    }
    
    public void func_70299_a(final int slot, final ItemStack stack) {
        this.slots[slot].stack = stack;
        if (stack.func_190916_E() > this.func_70297_j_()) {
            stack.func_190920_e(this.func_70297_j_());
        }
        this.func_70296_d();
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        final NBTTagCompound nbt = super.func_189515_b(compound);
        final NBTTagList itemList = new NBTTagList();
        for (int i = 0; i < this.slots.length; ++i) {
            final ItemStack stack = this.slots[i].stack;
            if (!stack.func_190926_b()) {
                final NBTTagCompound tag = new NBTTagCompound();
                tag.func_74774_a("Slot", (byte)i);
                stack.func_77955_b(tag);
                itemList.func_74742_a((NBTBase)tag);
            }
        }
        nbt.func_74782_a("Inventory", (NBTBase)itemList);
        return nbt;
    }
    
    protected boolean isFull() {
        for (final InventorySlot s : this.getSlots()) {
            if (this.slots[0].stack.func_190926_b() || this.slots[0].stack.func_190916_E() < this.slots[0].stack.func_77976_d()) {
                return false;
            }
        }
        return true;
    }
}
