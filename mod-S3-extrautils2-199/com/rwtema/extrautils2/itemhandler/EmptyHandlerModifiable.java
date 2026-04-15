// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.itemhandler;

import com.rwtema.extrautils2.utils.ItemStackNonNull;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.wrapper.EmptyHandler;

public class EmptyHandlerModifiable extends EmptyHandler implements IItemHandlerModifiableCompat
{
    public static final EmptyHandlerModifiable INSTANCE;
    
    public void setStackInSlot(final int slot, @ItemStackNonNull final ItemStack stack) {
    }
    
    static {
        INSTANCE = new EmptyHandlerModifiable();
    }
}
