// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.trashcans.filter;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

public interface IFilterManager
{
    ItemFilter createFilter(final ItemStack p0);
    
    ItemFilter readFilter(final NBTTagCompound p0);
}
