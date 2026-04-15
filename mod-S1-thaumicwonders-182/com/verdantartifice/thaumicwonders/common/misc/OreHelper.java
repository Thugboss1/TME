// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.misc;

import java.util.Collection;
import java.util.Iterator;
import net.minecraftforge.oredict.OreDictionary;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public class OreHelper
{
    public static boolean isOreNamed(@Nonnull final ItemStack stack, @Nonnull final String name) {
        final List<String> oreNames = getOreNames(stack);
        return oreNames.contains(name);
    }
    
    @Nonnull
    public static List<String> getOreNames(@Nonnull final ItemStack stack) {
        final List<String> names = new ArrayList<String>();
        if (stack.func_190926_b()) {
            return names;
        }
        final int[] oreIDs;
        final int[] oreIds = oreIDs = OreDictionary.getOreIDs(stack);
        for (final int id : oreIDs) {
            names.add(OreDictionary.getOreName(id));
        }
        return names;
    }
    
    public static boolean isOreBlock(final ItemStack stack) {
        for (final String name : getOreNames(stack)) {
            if (name != null && name.toUpperCase().startsWith("ORE")) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean isOreMatch(@Nonnull final ItemStack stack1, @Nonnull final ItemStack stack2) {
        final List<String> names1 = getOreNames(stack1);
        final List<String> names2 = getOreNames(stack2);
        names1.retainAll(names2);
        return names1.size() > 0;
    }
}
