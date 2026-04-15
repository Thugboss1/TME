// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.inventory;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import kotlin.Metadata;
import net.minecraftforge.items.IItemHandler;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\u0011\u001a\u00020\fH\u0016J\u0010\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J \u0010\u0013\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015" }, d2 = { "Lnet/ndrei/teslacorelib/inventory/SidedItemHandlerWrapper;", "Lnet/minecraftforge/items/IItemHandler;", "handler", "Lnet/ndrei/teslacorelib/inventory/SidedItemHandler;", "side", "Lnet/minecraft/util/EnumFacing;", "(Lnet/ndrei/teslacorelib/inventory/SidedItemHandler;Lnet/minecraft/util/EnumFacing;)V", "slots", "", "extractItem", "Lnet/minecraft/item/ItemStack;", "slot", "", "amount", "simulate", "", "getSlotLimit", "getSlots", "getStackInSlot", "insertItem", "stack", "tesla-core-lib" })
public final class SidedItemHandlerWrapper implements IItemHandler
{
    private final int[] slots;
    private final SidedItemHandler handler;
    private final EnumFacing side;
    
    public int getSlots() {
        return this.slots.length;
    }
    
    @NotNull
    public ItemStack getStackInSlot(final int slot) {
        return this.handler.getStackInSlot(this.slots[slot]);
    }
    
    @NotNull
    public ItemStack insertItem(final int slot, @NotNull final ItemStack stack, final boolean simulate) {
        Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
        return this.handler.insertItem(this.slots[slot], stack, simulate);
    }
    
    @NotNull
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        final SidedItemHandler handler = this.handler;
        if (handler == null) {
            Intrinsics.throwNpe();
        }
        return handler.extractItem(this.slots[slot], amount, simulate);
    }
    
    public int getSlotLimit(final int slot) {
        final SidedItemHandler handler = this.handler;
        if (handler == null) {
            Intrinsics.throwNpe();
        }
        return handler.getSlotLimit(this.slots[slot]);
    }
    
    public SidedItemHandlerWrapper(@NotNull final SidedItemHandler handler, @NotNull final EnumFacing side) {
        Intrinsics.checkParameterIsNotNull((Object)handler, "handler");
        Intrinsics.checkParameterIsNotNull((Object)side, "side");
        this.handler = handler;
        this.side = side;
        this.slots = this.handler.getSlotsForFace(this.side);
    }
}
