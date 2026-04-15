// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.capability.impl;

import io.github.phantamanta44.libnine.util.function.IInventoryObserver;
import io.github.phantamanta44.libnine.util.data.ByteUtils;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.items.ItemHandlerHelper;
import javax.annotation.Nonnull;
import java.util.Arrays;
import java.util.function.Predicate;
import net.minecraft.item.ItemStack;
import io.github.phantamanta44.libnine.util.data.ISerializable;
import net.minecraftforge.items.IItemHandlerModifiable;

public class L9AspectInventory implements IItemHandlerModifiable, ISerializable
{
    private final ItemStack[] inv;
    private final Predicate<ItemStack>[] preds;
    
    public L9AspectInventory(final int size) {
        Arrays.fill(this.inv = new ItemStack[size], ItemStack.field_190927_a);
        this.preds = new Predicate[size];
    }
    
    public L9AspectInventory withPredicate(final int slot, final Predicate<ItemStack> pred) {
        this.preds[slot] = pred;
        return this;
    }
    
    public int getSlots() {
        return this.inv.length;
    }
    
    @Nonnull
    public ItemStack getStackInSlot(final int slot) {
        return this.inv[slot];
    }
    
    public void setStackInSlot(final int slot, @Nonnull final ItemStack stack) {
        this.inv[slot] = stack;
        final int slotLimit = this.getSlotLimit(slot);
        if (stack.func_190916_E() > slotLimit) {
            stack.func_190920_e(slotLimit);
        }
    }
    
    @Nonnull
    public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
        if (stack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        if (this.preds[slot] != null && !this.preds[slot].test(stack)) {
            return stack;
        }
        if (this.getStackInSlot(slot).func_190926_b()) {
            final int toTransfer = Math.min(stack.func_190916_E(), this.getSlotLimit(slot));
            if (!simulate) {
                this.setStackInSlot(slot, ItemHandlerHelper.copyStackWithSize(stack, toTransfer));
            }
            return (toTransfer == stack.func_190916_E()) ? ItemStack.field_190927_a : ItemHandlerHelper.copyStackWithSize(stack, stack.func_190916_E() - toTransfer);
        }
        final int maxStackSize = Math.min(this.getStackInSlot(slot).func_77976_d(), this.getSlotLimit(slot));
        if (this.getStackInSlot(slot).func_190916_E() >= maxStackSize || !ItemHandlerHelper.canItemStacksStack(this.getStackInSlot(slot), stack)) {
            return stack;
        }
        final int toTransfer2 = Math.min(stack.func_190916_E(), maxStackSize - this.getStackInSlot(slot).func_190916_E());
        if (!simulate) {
            this.getStackInSlot(slot).func_190917_f(toTransfer2);
        }
        return (toTransfer2 == stack.func_190916_E()) ? ItemStack.field_190927_a : ItemHandlerHelper.copyStackWithSize(stack, stack.func_190916_E() - toTransfer2);
    }
    
    @Nonnull
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        if (amount == 0 || this.getStackInSlot(slot).func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final int toTransfer = Math.min(amount, this.getStackInSlot(slot).func_190916_E());
        final ItemStack result = ItemHandlerHelper.copyStackWithSize(this.getStackInSlot(slot), toTransfer);
        if (!simulate) {
            if (this.getStackInSlot(slot).func_190916_E() == toTransfer) {
                this.setStackInSlot(slot, ItemStack.field_190927_a);
            }
            else {
                this.getStackInSlot(slot).func_190918_g(toTransfer);
            }
        }
        return result;
    }
    
    public int getSlotLimit(final int slot) {
        return 64;
    }
    
    public void serNBT(final NBTTagCompound tag) {
        final NBTTagList list = new NBTTagList();
        for (final ItemStack stack : this.inv) {
            final NBTTagCompound itemTag = new NBTTagCompound();
            if (stack.func_190926_b()) {
                itemTag.func_74757_a("Empty", true);
            }
            else {
                stack.func_77955_b(itemTag);
            }
            list.func_74742_a((NBTBase)itemTag);
        }
        tag.func_74782_a("Items", (NBTBase)list);
    }
    
    public void deserNBT(final NBTTagCompound tag) {
        final NBTTagList list = tag.func_150295_c("Items", 10);
        for (int i = 0; i < this.inv.length; ++i) {
            final NBTTagCompound itemTag = list.func_150305_b(i);
            this.setStackInSlot(i, itemTag.func_74764_b("Empty") ? ItemStack.field_190927_a : new ItemStack(itemTag));
        }
    }
    
    public void serBytes(final ByteUtils.Writer data) {
        for (final ItemStack stack : this.inv) {
            if (stack.func_190926_b()) {
                data.writeShort((short)(-1));
            }
            else {
                data.writeItemStack(stack);
            }
        }
    }
    
    public void deserBytes(final ByteUtils.Reader data) {
        for (int i = 0; i < this.inv.length; ++i) {
            if (data.readShort() == -1) {
                this.setStackInSlot(i, ItemStack.field_190927_a);
            }
            else {
                this.setStackInSlot(i, data.backUp(2).readItemStack());
            }
        }
    }
    
    public static class Observable extends L9AspectInventory
    {
        private final IInventoryObserver observer;
        
        public Observable(final int size, final IInventoryObserver observer) {
            super(size);
            this.observer = observer;
        }
        
        @Override
        public void setStackInSlot(final int slot, @Nonnull final ItemStack stack) {
            final ItemStack original = this.getStackInSlot(slot).func_77946_l();
            super.setStackInSlot(slot, stack);
            this.observer.onSlotChanged(slot, original, this.getStackInSlot(slot));
        }
        
        @Override
        public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
            if (simulate) {
                return super.insertItem(slot, stack, true);
            }
            final ItemStack original = this.getStackInSlot(slot).func_77946_l();
            final ItemStack result = super.insertItem(slot, stack, false);
            if (result.func_190916_E() != stack.func_190916_E()) {
                this.observer.onSlotChanged(slot, original, this.getStackInSlot(slot));
            }
            return result;
        }
        
        @Override
        public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
            if (simulate) {
                return super.extractItem(slot, amount, true);
            }
            final ItemStack original = this.getStackInSlot(slot).func_77946_l();
            final ItemStack result = super.extractItem(slot, amount, false);
            if (!result.func_190926_b()) {
                this.observer.onSlotChanged(slot, original, this.getStackInSlot(slot));
            }
            return result;
        }
    }
}
