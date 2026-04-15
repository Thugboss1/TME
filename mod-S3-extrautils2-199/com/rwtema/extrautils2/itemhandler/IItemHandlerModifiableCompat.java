// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.itemhandler;

import com.rwtema.extrautils2.utils.ItemStackNonNull;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandlerModifiable;

public interface IItemHandlerModifiableCompat extends IItemHandlerModifiable, IItemHandlerCompat
{
    void setStackInSlot(final int p0, @ItemStackNonNull final ItemStack p1);
}
