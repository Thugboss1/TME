// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.helpers;

import java.util.Iterator;
import java.util.ArrayList;
import com.google.common.collect.Lists;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import com.rwtema.extrautils2.utils.datastructures.ItemRef;
import com.google.common.collect.HashMultimap;

public class OreDicHelper
{
    static final HashMultimap<String, ItemRef> registeredOres;
    
    public static String extendVanillaOre(final String name, final Item item) {
        return extendVanillaOre(name, new ItemStack(item));
    }
    
    public static String extendVanillaOre(final String name, final Block block) {
        return extendVanillaOre(name, new ItemStack(block));
    }
    
    public static String extendVanillaOre(final String name, final ItemStack itemStack) {
        final ItemRef ref = ItemRef.wrap(itemStack);
        if (OreDicHelper.registeredOres.put((Object)name, (Object)ref)) {
            OreDictionary.registerOre(name, itemStack);
        }
        return name;
    }
    
    public static String extendVanillaOres(final String oreName, final ItemStack... stacks) {
        final ArrayList<ItemStack> itemStacks = Lists.newArrayList((Object[])stacks);
        ItemStack stack = null;
        itemStacks.removeIf(stack -> OreDictionary.getOres(oreName).stream().anyMatch(target -> OreDictionary.itemMatches(target, stack, false)));
        final Iterator<ItemStack> iterator = itemStacks.iterator();
        while (iterator.hasNext()) {
            stack = iterator.next();
            OreDictionary.registerOre(oreName, stack);
        }
        return oreName;
    }
    
    static {
        registeredOres = HashMultimap.create();
    }
}
