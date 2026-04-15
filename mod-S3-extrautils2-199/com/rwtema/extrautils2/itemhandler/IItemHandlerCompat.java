// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.itemhandler;

import com.rwtema.extrautils2.utils.ItemStackNonNull;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;

public interface IItemHandlerCompat extends IItemHandler
{
    int getSlots();
    
    @ItemStackNonNull
    ItemStack getStackInSlot(final int p0);
    
    @ItemStackNonNull
    ItemStack insertItem(final int p0, @ItemStackNonNull final ItemStack p1, final boolean p2);
    
    @ItemStackNonNull
    ItemStack extractItem(final int p0, final int p1, final boolean p2);
    
    default int getSlotLimit(final int slot) {
        return 64;
    }
}
