// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items.itemmatching;

import javax.annotation.Nullable;
import com.rwtema.extrautils2.api.recipes.ICustomRecipeMatching;
import com.rwtema.extrautils2.compatibility.StackHelper;
import java.util.Iterator;
import java.util.List;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import net.minecraftforge.oredict.OreDictionary;
import com.rwtema.extrautils2.backend.entries.IItemStackMaker;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import com.rwtema.extrautils2.utils.datastructures.ItemRef;
import net.minecraft.item.ItemStack;
import java.util.function.Predicate;

public class Matchers
{
    public static Predicate<ItemStack> createMatcher(final Object object, final boolean crafting) {
        if (object == null) {
            return ItemRef.NULL;
        }
        if (object instanceof ItemStack) {
            return matchItemStackIS((ItemStack)object, crafting);
        }
        if (object instanceof IMatcher) {
            return (IMatcher)object;
        }
        if (object instanceof Predicate) {
            return (Predicate)object;
        }
        if (object instanceof Block) {
            return matchItemStackIS(new ItemStack((Block)object), crafting);
        }
        if (object instanceof Item) {
            return matchItemStackIS(new ItemStack((Item)object), crafting);
        }
        if (object instanceof IItemStackMaker) {
            return matchItemStackIS(((IItemStackMaker)object).newStack(), crafting);
        }
        if (object instanceof String) {
            final List<ItemStack> ores = (List<ItemStack>)OreDictionary.getOres((String)object);
            final ImmutableList.Builder<IMatcher> builder = (ImmutableList.Builder<IMatcher>)ImmutableList.builder();
            for (final ItemStack ore : ores) {
                builder.add((Object)matchItemStackIS(ore, crafting));
            }
            return new MultiMatcher((Collection<? extends Predicate<ItemStack>>)builder.build());
        }
        if (!(object instanceof List)) {
            throw new IllegalArgumentException("Unable to process " + object);
        }
        final List list = (List)object;
        if (list.size() == 1) {
            return createMatcher(list.get(0), crafting);
        }
        final ImmutableList.Builder<Predicate<ItemStack>> builder2 = (ImmutableList.Builder<Predicate<ItemStack>>)ImmutableList.builder();
        for (final Object o : list) {
            builder2.add((Object)createMatcher(o, crafting));
        }
        return new MultiMatcher((Collection<? extends Predicate<ItemStack>>)builder2.build());
    }
    
    private static IMatcher matchItemStackIS(final ItemStack stack, final boolean crafting) {
        if (crafting) {
            return matchCrafting(stack);
        }
        return ItemRef.wrap(stack);
    }
    
    public static IMatcher matchCrafting(final ItemStack stack) {
        if (StackHelper.isNull(stack)) {
            return ItemRef.NULL;
        }
        final Item item = stack.func_77973_b();
        if (item == StackHelper.nullItem()) {
            return ItemRef.NULL;
        }
        if (item instanceof ICustomRecipeMatching) {
            final ICustomRecipeMatching matching = (ICustomRecipeMatching)item;
            return new IMatcher() {
                @Override
                public boolean matchesItemStack(@Nullable final ItemStack t) {
                    return matching.itemsMatch(t, stack);
                }
            };
        }
        return new IMatcher() {
            @Override
            public boolean matchesItemStack(@Nullable final ItemStack t) {
                return t != null && OreDictionary.itemMatches(stack, t, false);
            }
        };
    }
}
