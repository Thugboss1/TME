// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.crafting;

import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.items.ItemHandlerHelper;
import com.rwtema.extrautils2.compatibility.StackHelper;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public interface IItemMatcher
{
    public static final IItemMatcher CRAFTING = (slot, target) -> OreDictionary.itemMatches(target, slot, false);
    public static final IItemMatcher EXACT = (slot, target) -> StackHelper.isNonNull(slot) && ItemHandlerHelper.canItemStacksStack(slot, target);
    
    boolean itemsMatch(final ItemStack p0, @Nonnull final ItemStack p1);
}
