// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.api.recipe;

import net.minecraft.nbt.NBTTagCompound;
import java.util.function.Predicate;
import net.minecraft.item.ItemStack;

public interface IReactorEntry
{
    boolean doesStackMatch(final ItemStack p0);
    
    ItemStack getStack();
    
    Predicate<NBTTagCompound> getNbtCheck();
}
