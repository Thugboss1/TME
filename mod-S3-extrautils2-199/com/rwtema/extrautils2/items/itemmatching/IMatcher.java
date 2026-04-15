// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items.itemmatching;

import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import java.util.function.Predicate;

public interface IMatcher extends Predicate<ItemStack>
{
    boolean matchesItemStack(@Nullable final ItemStack p0);
    
    default boolean test(final ItemStack stack) {
        return this.matchesItemStack(stack);
    }
}
