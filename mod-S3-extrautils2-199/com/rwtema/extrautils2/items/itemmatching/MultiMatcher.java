// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items.itemmatching;

import java.util.Iterator;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import java.util.function.Predicate;
import java.util.Collection;

public class MultiMatcher implements IMatcher
{
    Collection<? extends Predicate<ItemStack>> matchers;
    
    public MultiMatcher(final Collection<? extends Predicate<ItemStack>> matchers) {
        this.matchers = matchers;
    }
    
    @Override
    public boolean matchesItemStack(@Nullable final ItemStack t) {
        for (final Predicate<ItemStack> matcher : this.matchers) {
            if (matcher.test(t)) {
                return true;
            }
        }
        return false;
    }
}
