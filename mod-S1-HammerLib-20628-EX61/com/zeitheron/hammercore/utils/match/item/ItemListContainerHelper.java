// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.match.item;

import com.google.common.base.Predicate;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import java.util.List;

public class ItemListContainerHelper
{
    public static boolean containsItem(final List<ItemStack> items, final ItemStack target, final ItemMatchParams params) {
        final ItemContainer con = ItemContainer.create(target);
        for (final ItemStack stack : items) {
            if (con.matches(stack, params)) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean containsItem(final List<ItemStack> items, final String target, final ItemMatchParams params) {
        final ItemContainer con = ItemContainer.create(target);
        for (final ItemStack stack : items) {
            if (con.matches(stack, params)) {
                return true;
            }
        }
        return false;
    }
    
    public static Predicate<ItemStack> stackPredicate(final List<ItemStack> items, final ItemMatchParams params) {
        return (Predicate<ItemStack>)new Predicate<ItemStack>() {
            public boolean apply(final ItemStack input) {
                return ItemListContainerHelper.containsItem(items, input, params);
            }
        };
    }
    
    public static Predicate<String> oredictPredicate(final List<ItemStack> items, final ItemMatchParams params) {
        return (Predicate<String>)new Predicate<String>() {
            public boolean apply(final String input) {
                return ItemListContainerHelper.containsItem(items, input, params);
            }
        };
    }
}
