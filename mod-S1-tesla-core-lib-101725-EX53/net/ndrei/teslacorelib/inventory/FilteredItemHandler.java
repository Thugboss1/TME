// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.inventory;

import net.minecraftforge.items.IItemHandlerModifiable;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import net.minecraftforge.items.IItemHandler;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH\u0016J \u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\bH\u0016J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u0012\u001a\u00020\nH\u0016J\u0010\u0010\u0013\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\nH\u0016J \u0010\u0014\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\bH\u0016J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0017" }, d2 = { "Lnet/ndrei/teslacorelib/inventory/FilteredItemHandler;", "Lnet/ndrei/teslacorelib/inventory/IFilteredItemHandler;", "innerHandler", "Lnet/minecraftforge/items/IItemHandler;", "(Lnet/minecraftforge/items/IItemHandler;)V", "getInnerHandler", "()Lnet/minecraftforge/items/IItemHandler;", "canExtractItem", "", "slot", "", "canInsertItem", "stack", "Lnet/minecraft/item/ItemStack;", "extractItem", "amount", "simulate", "getSlotLimit", "getSlots", "getStackInSlot", "insertItem", "setStackInSlot", "", "tesla-core-lib" })
public class FilteredItemHandler implements IFilteredItemHandler
{
    @NotNull
    private final IItemHandler innerHandler;
    
    @Override
    public boolean canInsertItem(final int slot, @NotNull final ItemStack stack) {
        Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
        return !(this.innerHandler instanceof IFilteredItemHandler) || ((IFilteredItemHandler)this.innerHandler).canInsertItem(slot, stack);
    }
    
    @Override
    public boolean canExtractItem(final int slot) {
        return !(this.innerHandler instanceof IFilteredItemHandler) || ((IFilteredItemHandler)this.innerHandler).canExtractItem(slot);
    }
    
    public int getSlots() {
        return this.innerHandler.getSlots();
    }
    
    @NotNull
    public ItemStack getStackInSlot(final int slot) {
        return this.innerHandler.getStackInSlot(slot);
    }
    
    @NotNull
    public ItemStack insertItem(final int slot, @NotNull final ItemStack stack, final boolean simulate) {
        Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
        if (!this.canInsertItem(slot, stack)) {
            return stack;
        }
        final ItemStack insertItem = this.innerHandler.insertItem(slot, stack, simulate);
        Intrinsics.checkExpressionValueIsNotNull((Object)insertItem, "this.innerHandler.insert\u2026em(slot, stack, simulate)");
        return insertItem;
    }
    
    @NotNull
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        if (!this.canExtractItem(slot)) {
            final ItemStack field_190927_a = ItemStack.field_190927_a;
            Intrinsics.checkExpressionValueIsNotNull((Object)field_190927_a, "ItemStack.EMPTY");
            return field_190927_a;
        }
        final ItemStack item = this.innerHandler.extractItem(slot, amount, simulate);
        Intrinsics.checkExpressionValueIsNotNull((Object)item, "this.innerHandler.extrac\u2026m(slot, amount, simulate)");
        return item;
    }
    
    public int getSlotLimit(final int slot) {
        return this.innerHandler.getSlotLimit(slot);
    }
    
    public void setStackInSlot(final int slot, @NotNull final ItemStack stack) {
        Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
        if (this.innerHandler instanceof IItemHandlerModifiable) {
            ((IItemHandlerModifiable)this.innerHandler).setStackInSlot(slot, stack);
            return;
        }
        throw new RuntimeException("Inner item handler is not modifiable.");
    }
    
    @NotNull
    public final IItemHandler getInnerHandler() {
        return this.innerHandler;
    }
    
    protected FilteredItemHandler(@NotNull final IItemHandler innerHandler) {
        Intrinsics.checkParameterIsNotNull((Object)innerHandler, "innerHandler");
        this.innerHandler = innerHandler;
    }
}
