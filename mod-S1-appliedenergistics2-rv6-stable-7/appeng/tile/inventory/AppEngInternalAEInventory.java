// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.inventory;

import appeng.util.iterators.AEInvIterator;
import appeng.util.iterators.InvIterator;
import java.util.Iterator;
import net.minecraftforge.items.IItemHandler;
import appeng.util.Platform;
import appeng.util.inv.InvOperation;
import appeng.api.AEApi;
import appeng.api.storage.channels.IItemStorageChannel;
import net.minecraftforge.items.ItemHandlerHelper;
import javax.annotation.Nonnull;
import appeng.core.AELog;
import appeng.util.item.AEItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.storage.data.IAEItemStack;
import appeng.util.inv.IAEAppEngInventory;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandlerModifiable;

public class AppEngInternalAEInventory implements IItemHandlerModifiable, Iterable<ItemStack>
{
    private final IAEAppEngInventory te;
    private final IAEItemStack[] inv;
    private final int size;
    private int maxStack;
    private boolean dirtyFlag;
    
    public AppEngInternalAEInventory(final IAEAppEngInventory te, final int s) {
        this.dirtyFlag = false;
        this.te = te;
        this.size = s;
        this.maxStack = 64;
        this.inv = new IAEItemStack[s];
    }
    
    public void setMaxStackSize(final int s) {
        this.maxStack = s;
    }
    
    public IAEItemStack getAEStackInSlot(final int var1) {
        return this.inv[var1];
    }
    
    public void writeToNBT(final NBTTagCompound data, final String name) {
        final NBTTagCompound c = new NBTTagCompound();
        this.writeToNBT(c);
        data.func_74782_a(name, (NBTBase)c);
    }
    
    private void writeToNBT(final NBTTagCompound target) {
        for (int x = 0; x < this.size; ++x) {
            try {
                final NBTTagCompound c = new NBTTagCompound();
                if (this.inv[x] != null) {
                    this.inv[x].writeToNBT(c);
                }
                target.func_74782_a("#" + x, (NBTBase)c);
            }
            catch (final Exception ex) {}
        }
    }
    
    public void readFromNBT(final NBTTagCompound data, final String name) {
        final NBTTagCompound c = data.func_74775_l(name);
        if (c != null) {
            this.readFromNBT(c);
        }
    }
    
    private void readFromNBT(final NBTTagCompound target) {
        for (int x = 0; x < this.size; ++x) {
            try {
                final NBTTagCompound c = target.func_74775_l("#" + x);
                if (c != null) {
                    this.inv[x] = AEItemStack.fromNBT(c);
                }
            }
            catch (final Exception e) {
                AELog.debug(e);
            }
        }
    }
    
    protected int getStackLimit(final int slot, @Nonnull final ItemStack stack) {
        return Math.min(this.getSlotLimit(slot), stack.func_77976_d());
    }
    
    public int getSlots() {
        return this.size;
    }
    
    public ItemStack getStackInSlot(final int var1) {
        if (this.inv[var1] == null) {
            return ItemStack.field_190927_a;
        }
        return this.inv[var1].createItemStack();
    }
    
    public ItemStack insertItem(final int slot, final ItemStack stack, final boolean simulate) {
        if (stack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final ItemStack existing = this.getStackInSlot(slot);
        int limit = this.getStackLimit(slot, stack);
        if (!existing.func_190926_b()) {
            if (!ItemHandlerHelper.canItemStacksStack(stack, existing)) {
                return stack;
            }
            limit -= existing.func_190916_E();
        }
        if (limit <= 0) {
            return stack;
        }
        final boolean reachedLimit = stack.func_190916_E() > limit;
        if (!simulate) {
            if (existing.func_190926_b()) {
                this.inv[slot] = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createStack(reachedLimit ? ItemHandlerHelper.copyStackWithSize(stack, limit) : stack);
            }
            else {
                existing.func_190917_f(reachedLimit ? limit : stack.func_190916_E());
            }
            this.fireOnChangeInventory(slot, InvOperation.INSERT, ItemStack.field_190927_a, reachedLimit ? ItemHandlerHelper.copyStackWithSize(stack, limit) : stack);
        }
        return reachedLimit ? ItemHandlerHelper.copyStackWithSize(stack, stack.func_190916_E() - limit) : ItemStack.field_190927_a;
    }
    
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        if (this.inv[slot] == null) {
            return ItemStack.field_190927_a;
        }
        final ItemStack split = this.getStackInSlot(slot);
        if (amount >= split.func_190916_E()) {
            if (!simulate) {
                this.inv[slot] = null;
                this.fireOnChangeInventory(slot, InvOperation.EXTRACT, split, ItemStack.field_190927_a);
            }
            return split;
        }
        if (!simulate) {
            split.func_190917_f(-amount);
            this.fireOnChangeInventory(slot, InvOperation.EXTRACT, ItemHandlerHelper.copyStackWithSize(split, amount), ItemStack.field_190927_a);
        }
        return ItemHandlerHelper.copyStackWithSize(split, amount);
    }
    
    public void setStackInSlot(final int slot, final ItemStack newItemStack) {
        ItemStack oldStack = this.getStackInSlot(slot).func_77946_l();
        this.inv[slot] = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createStack(newItemStack);
        if (this.te != null && Platform.isServer()) {
            ItemStack newStack = newItemStack.func_77946_l();
            InvOperation op = InvOperation.SET;
            if (ItemStack.func_179545_c(oldStack, newStack)) {
                if (newStack.func_190916_E() > oldStack.func_190916_E()) {
                    newStack.func_190918_g(oldStack.func_190916_E());
                    oldStack = ItemStack.field_190927_a;
                    op = InvOperation.INSERT;
                }
                else {
                    oldStack.func_190918_g(newStack.func_190916_E());
                    newStack = ItemStack.field_190927_a;
                    op = InvOperation.EXTRACT;
                }
            }
            this.fireOnChangeInventory(slot, op, oldStack, newStack);
        }
    }
    
    private void fireOnChangeInventory(final int slot, final InvOperation op, final ItemStack removed, final ItemStack inserted) {
        if (this.te != null && Platform.isServer() && !this.dirtyFlag) {
            this.dirtyFlag = true;
            this.te.onChangeInventory((IItemHandler)this, slot, op, removed, inserted);
            this.te.saveChanges();
            this.dirtyFlag = false;
        }
    }
    
    public int getSlotLimit(final int slot) {
        return (this.maxStack > 64) ? 64 : this.maxStack;
    }
    
    public Iterator<ItemStack> iterator() {
        return new InvIterator((IItemHandler)this);
    }
    
    public Iterator<IAEItemStack> getNewAEIterator() {
        return new AEInvIterator(this);
    }
    
    public boolean isItemValid(final int slot, final ItemStack stack) {
        return true;
    }
}
