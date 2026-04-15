// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.inventory;

import java.util.List;
import java.util.Collections;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import appeng.util.Platform;
import appeng.util.inv.InvOperation;
import net.minecraftforge.items.IItemHandler;
import javax.annotation.Nonnull;
import java.util.Arrays;
import appeng.util.inv.filter.IAEItemFilter;
import appeng.util.inv.IAEAppEngInventory;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.ItemStackHandler;

public class AppEngInternalInventory extends ItemStackHandler implements Iterable<ItemStack>
{
    private boolean enableClientEvents;
    private IAEAppEngInventory te;
    private final int[] maxStack;
    private ItemStack previousStack;
    private IAEItemFilter filter;
    private boolean dirtyFlag;
    
    public AppEngInternalInventory(final IAEAppEngInventory inventory, final int size, final int maxStack, final IAEItemFilter filter) {
        super(size);
        this.enableClientEvents = false;
        this.previousStack = ItemStack.field_190927_a;
        this.dirtyFlag = false;
        this.setTileEntity(inventory);
        this.setFilter(filter);
        Arrays.fill(this.maxStack = new int[size], maxStack);
    }
    
    public AppEngInternalInventory(final IAEAppEngInventory inventory, final int size, final int maxStack) {
        this(inventory, size, maxStack, null);
    }
    
    public AppEngInternalInventory(final IAEAppEngInventory inventory, final int size) {
        this(inventory, size, 64);
    }
    
    public void setFilter(final IAEItemFilter filter) {
        this.filter = filter;
    }
    
    public int getSlotLimit(final int slot) {
        return this.maxStack[slot];
    }
    
    public void setStackInSlot(final int slot, @Nonnull final ItemStack stack) {
        this.previousStack = this.getStackInSlot(slot).func_77946_l();
        super.setStackInSlot(slot, stack);
    }
    
    @Nonnull
    public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
        if (this.filter != null && !this.filter.allowInsert((IItemHandler)this, slot, stack)) {
            return stack;
        }
        if (!simulate) {
            this.previousStack = this.getStackInSlot(slot).func_77946_l();
        }
        return super.insertItem(slot, stack, simulate);
    }
    
    @Nonnull
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        if (this.filter != null && !this.filter.allowExtract((IItemHandler)this, slot, amount)) {
            return ItemStack.field_190927_a;
        }
        if (!simulate) {
            this.previousStack = this.getStackInSlot(slot).func_77946_l();
        }
        return super.extractItem(slot, amount, simulate);
    }
    
    protected void onContentsChanged(final int slot) {
        if (this.getTileEntity() != null && this.eventsEnabled() && !this.dirtyFlag) {
            this.dirtyFlag = true;
            ItemStack newStack = this.getStackInSlot(slot).func_77946_l();
            ItemStack oldStack = this.previousStack;
            InvOperation op = InvOperation.SET;
            if (newStack.func_190926_b() || oldStack.func_190926_b() || ItemStack.func_179545_c(newStack, oldStack)) {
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
            this.getTileEntity().onChangeInventory((IItemHandler)this, slot, op, oldStack, newStack);
            this.getTileEntity().saveChanges();
            this.previousStack = ItemStack.field_190927_a;
            this.dirtyFlag = false;
        }
        super.onContentsChanged(slot);
    }
    
    protected boolean eventsEnabled() {
        return Platform.isServer() || this.isEnableClientEvents();
    }
    
    public void setMaxStackSize(final int slot, final int size) {
        this.maxStack[slot] = size;
    }
    
    public boolean isItemValid(final int slot, final ItemStack stack) {
        return this.maxStack[slot] != 0 && (this.filter == null || this.filter.allowInsert((IItemHandler)this, slot, stack));
    }
    
    public void writeToNBT(final NBTTagCompound data, final String name) {
        data.func_74782_a(name, (NBTBase)this.serializeNBT());
    }
    
    public void readFromNBT(final NBTTagCompound data, final String name) {
        final NBTTagCompound c = data.func_74775_l(name);
        if (c != null) {
            this.readFromNBT(c);
        }
    }
    
    public void readFromNBT(final NBTTagCompound data) {
        this.deserializeNBT(data);
    }
    
    public Iterator<ItemStack> iterator() {
        return Collections.unmodifiableList((List<? extends ItemStack>)super.stacks).iterator();
    }
    
    private boolean isEnableClientEvents() {
        return this.enableClientEvents;
    }
    
    public void setEnableClientEvents(final boolean enableClientEvents) {
        this.enableClientEvents = enableClientEvents;
    }
    
    private IAEAppEngInventory getTileEntity() {
        return this.te;
    }
    
    public void setTileEntity(final IAEAppEngInventory te) {
        this.te = te;
    }
}
