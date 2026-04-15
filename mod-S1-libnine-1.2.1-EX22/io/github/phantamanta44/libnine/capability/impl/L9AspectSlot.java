// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.capability.impl;

import io.github.phantamanta44.libnine.util.function.IInventoryObserver;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import io.github.phantamanta44.libnine.util.data.ByteUtils;
import net.minecraftforge.items.ItemHandlerHelper;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.function.Predicate;
import net.minecraft.item.ItemStack;
import io.github.phantamanta44.libnine.util.data.ISerializable;
import net.minecraftforge.items.IItemHandlerModifiable;

public class L9AspectSlot implements IItemHandlerModifiable, ISerializable
{
    private ItemStack stack;
    @Nullable
    private final Predicate<ItemStack> pred;
    
    public L9AspectSlot(@Nullable final Predicate<ItemStack> pred) {
        this.stack = ItemStack.field_190927_a;
        this.pred = pred;
    }
    
    public L9AspectSlot() {
        this(null);
    }
    
    public int getSlots() {
        return 1;
    }
    
    @Nonnull
    public ItemStack getStackInSlot(final int slot) {
        if (slot != 0) {
            throw new IndexOutOfBoundsException("Not in bounds of single-slot inventory: " + slot);
        }
        return this.getStackInSlot();
    }
    
    public ItemStack getStackInSlot() {
        return this.stack;
    }
    
    public void setStackInSlot(final int slot, @Nonnull final ItemStack stack) {
        if (slot != 0) {
            throw new IndexOutOfBoundsException("Not in bounds of single-slot inventory: " + slot);
        }
        this.setStackInSlot(stack);
    }
    
    public void setStackInSlot(final ItemStack stack) {
        this.stack = stack;
        final int slotLimit = this.getSlotLimit();
        if (stack.func_190916_E() > slotLimit) {
            stack.func_190920_e(slotLimit);
        }
    }
    
    public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
        if (slot != 0) {
            throw new IndexOutOfBoundsException("Not in bounds of single-slot inventory: " + slot);
        }
        return this.insertItem(stack, simulate);
    }
    
    public ItemStack insertItem(@Nonnull final ItemStack stack, final boolean simulate) {
        if (stack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        if (this.pred != null && !this.pred.test(stack)) {
            return stack;
        }
        if (this.getStackInSlot().func_190926_b()) {
            final int toTransfer = Math.min(stack.func_190916_E(), this.getSlotLimit());
            if (!simulate) {
                this.setStackInSlot(ItemHandlerHelper.copyStackWithSize(stack, toTransfer));
            }
            return (toTransfer == stack.func_190916_E()) ? ItemStack.field_190927_a : ItemHandlerHelper.copyStackWithSize(stack, stack.func_190916_E() - toTransfer);
        }
        final int maxStackSize = Math.min(this.getStackInSlot().func_77976_d(), this.getSlotLimit());
        if (this.getStackInSlot().func_190916_E() >= maxStackSize || !ItemHandlerHelper.canItemStacksStack(this.getStackInSlot(), stack)) {
            return stack;
        }
        final int toTransfer2 = Math.min(stack.func_190916_E(), maxStackSize - this.getStackInSlot().func_190916_E());
        if (!simulate) {
            this.getStackInSlot().func_190917_f(toTransfer2);
        }
        return (toTransfer2 == stack.func_190916_E()) ? ItemStack.field_190927_a : ItemHandlerHelper.copyStackWithSize(stack, stack.func_190916_E() - toTransfer2);
    }
    
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        if (slot != 0) {
            throw new IndexOutOfBoundsException("Not in bounds of single-slot inventory: " + slot);
        }
        return this.extractItem(amount, simulate);
    }
    
    public ItemStack extractItem(final int amount, final boolean simulate) {
        if (amount == 0 || this.getStackInSlot().func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final int toTransfer = Math.min(amount, this.getStackInSlot().func_190916_E());
        final ItemStack result = ItemHandlerHelper.copyStackWithSize(this.getStackInSlot(), toTransfer);
        if (!simulate) {
            if (this.getStackInSlot().func_190916_E() == toTransfer) {
                this.setStackInSlot(ItemStack.field_190927_a);
            }
            else {
                this.getStackInSlot().func_190918_g(toTransfer);
            }
        }
        return result;
    }
    
    public int getSlotLimit(final int slot) {
        return this.getSlotLimit();
    }
    
    public int getSlotLimit() {
        return 64;
    }
    
    public void serBytes(final ByteUtils.Writer data) {
        if (this.stack.func_190926_b()) {
            data.writeShort((short)(-1));
        }
        else {
            data.writeItemStack(this.stack);
        }
    }
    
    public void deserBytes(final ByteUtils.Reader data) {
        if (data.readShort() == -1) {
            this.setStackInSlot(ItemStack.field_190927_a);
        }
        else {
            this.setStackInSlot(data.backUp(2).readItemStack());
        }
    }
    
    public void serNBT(final NBTTagCompound tag) {
        final NBTTagCompound itemTag = new NBTTagCompound();
        if (this.stack.func_190926_b()) {
            itemTag.func_74757_a("Empty", true);
        }
        else {
            this.stack.func_77955_b(itemTag);
        }
        tag.func_74782_a("Item", (NBTBase)itemTag);
    }
    
    public void deserNBT(final NBTTagCompound tag) {
        final NBTTagCompound itemTag = tag.func_74775_l("Item");
        this.setStackInSlot(itemTag.func_74764_b("Empty") ? ItemStack.field_190927_a : new ItemStack(itemTag));
    }
    
    public static class Observable extends L9AspectSlot
    {
        private final IInventoryObserver observer;
        
        public Observable(@Nullable final Predicate<ItemStack> pred, final IInventoryObserver observer) {
            super(pred);
            this.observer = observer;
        }
        
        public Observable(final IInventoryObserver observer) {
            this(null, observer);
        }
        
        @Override
        public void setStackInSlot(final ItemStack stack) {
            final ItemStack original = this.getStackInSlot().func_77946_l();
            super.setStackInSlot(stack);
            this.observer.onSlotChanged(0, original, this.getStackInSlot());
        }
        
        @Override
        public ItemStack insertItem(@Nonnull final ItemStack stack, final boolean simulate) {
            if (simulate) {
                return super.insertItem(stack, true);
            }
            final ItemStack original = this.getStackInSlot().func_77946_l();
            final ItemStack result = super.insertItem(stack, false);
            if (result.func_190916_E() != stack.func_190916_E()) {
                this.observer.onSlotChanged(0, original, this.getStackInSlot());
            }
            return result;
        }
        
        @Override
        public ItemStack extractItem(final int amount, final boolean simulate) {
            if (simulate) {
                return super.extractItem(amount, true);
            }
            final ItemStack original = this.getStackInSlot().func_77946_l();
            final ItemStack result = super.extractItem(amount, false);
            if (!result.func_190926_b()) {
                this.observer.onSlotChanged(0, original, this.getStackInSlot());
            }
            return result;
        }
    }
}
