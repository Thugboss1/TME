// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.itemhandler;

import com.rwtema.extrautils2.utils.ItemStackNonNull;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.item.ItemStack;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.items.wrapper.EmptyHandler;
import java.util.ArrayList;
import java.util.Collection;
import net.minecraftforge.items.IItemHandler;

public class ConcatItemHandler implements IItemHandlerCompat
{
    final IItemHandler[] handlers;
    
    public ConcatItemHandler(final IItemHandler... handlers) {
        this.handlers = handlers;
    }
    
    public ConcatItemHandler(final Collection<IItemHandler> handlers) {
        this.handlers = handlers.toArray(new IItemHandler[0]);
    }
    
    public static IItemHandler concatNonNull(final IItemHandler... values) {
        boolean fixedLength = true;
        final ArrayList<IItemHandler> nonNullHandlers = new ArrayList<IItemHandler>(values.length);
        for (final IItemHandler value : values) {
            if (value != null && value != EmptyHandler.INSTANCE && value != EmptyHandlerModifiable.INSTANCE) {
                nonNullHandlers.add(value);
                IItemHandler checkHandler;
                for (checkHandler = value; checkHandler instanceof PublicWrapper; checkHandler = (IItemHandler)((PublicWrapper)checkHandler).handler) {}
                if (!(checkHandler instanceof SingleStackHandler) && !(checkHandler instanceof ItemStackHandler)) {
                    fixedLength = false;
                }
            }
        }
        if (nonNullHandlers.isEmpty()) {
            return EmptyHandler.INSTANCE;
        }
        if (nonNullHandlers.size() == 1) {
            return nonNullHandlers.get(0);
        }
        if (fixedLength) {
            return ConcatFixedLength.create((IItemHandler[])nonNullHandlers.toArray(new IItemHandler[0]));
        }
        return (IItemHandler)new ConcatItemHandler(nonNullHandlers);
    }
    
    @Override
    public int getSlots() {
        int size = 0;
        for (final IItemHandler handler : this.handlers) {
            size += handler.getSlots();
        }
        return size;
    }
    
    public Pair<IItemHandler, Integer> getDestination(int slot) {
        for (final IItemHandler handler : this.handlers) {
            final int numSlots = handler.getSlots();
            if (slot < numSlots) {
                return (Pair<IItemHandler, Integer>)Pair.of((Object)handler, (Object)slot);
            }
            slot -= numSlots;
        }
        return null;
    }
    
    @ItemStackNonNull
    @Override
    public ItemStack getStackInSlot(final int slot) {
        final Pair<IItemHandler, Integer> pair = this.getDestination(slot);
        return (pair != null) ? ((IItemHandler)pair.getLeft()).getStackInSlot((int)pair.getRight()) : StackHelper.empty();
    }
    
    @ItemStackNonNull
    @Override
    public ItemStack insertItem(final int slot, @ItemStackNonNull final ItemStack stack, final boolean simulate) {
        final Pair<IItemHandler, Integer> pair = this.getDestination(slot);
        return (pair != null) ? ((IItemHandler)pair.getLeft()).insertItem((int)pair.getRight(), stack, simulate) : stack;
    }
    
    @ItemStackNonNull
    @Override
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        final Pair<IItemHandler, Integer> pair = this.getDestination(slot);
        return (pair != null) ? ((IItemHandler)pair.getLeft()).extractItem((int)pair.getRight(), amount, simulate) : StackHelper.empty();
    }
}
