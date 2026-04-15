// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items.itemmatching;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Predicate;
import com.rwtema.extrautils2.utils.datastructures.ItemRef;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import com.rwtema.extrautils2.compatibility.StackHelper;
import javax.annotation.Nullable;
import java.util.Collections;
import java.util.ArrayList;
import net.minecraftforge.oredict.OreDictionary;
import java.util.List;
import java.util.Collection;
import net.minecraft.item.ItemStack;

public interface IMatcherMaker extends IMatcher
{
    ItemStack getMainStack();
    
    Collection<ItemStack> getSubItems();
    
    default Object getCraftingObject() {
        return this.getMainStack();
    }
    
    public static class MatcherMakerOreDic implements IMatcherMaker
    {
        final List<ItemStack> stacks;
        final List<String> exceptions;
        
        public MatcherMakerOreDic(final String oreName) {
            this((List<ItemStack>)OreDictionary.getOres(oreName));
        }
        
        public MatcherMakerOreDic(final List<ItemStack> stacks) {
            this.exceptions = new ArrayList<String>();
            this.stacks = stacks;
        }
        
        public MatcherMakerOreDic addExceptions(final String... strings) {
            Collections.addAll(this.exceptions, strings);
            return this;
        }
        
        @Override
        public boolean matchesItemStack(@Nullable final ItemStack t) {
            if (StackHelper.isNull(t)) {
                return false;
            }
            boolean b = false;
            for (final ItemStack input : this.stacks) {
                if (OreDictionary.itemMatches(input, t, false)) {
                    b = true;
                    break;
                }
            }
            if (!b) {
                return false;
            }
            if (!this.exceptions.isEmpty()) {
                final int[] oreIDs = OreDictionary.getOreIDs(t);
                for (final String exception : this.exceptions) {
                    final int oreID1 = OreDictionary.getOreID(exception);
                    for (final int oreID2 : oreIDs) {
                        if (oreID2 == oreID1) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }
        
        @Override
        public ItemStack getMainStack() {
            ItemStack fallbackStack = StackHelper.empty();
            final Iterator<ItemStack> iterator = this.stacks.iterator();
            while (iterator.hasNext()) {
                final ItemStack stack = fallbackStack = iterator.next();
                if ("minecraft".equals(stack.func_77973_b().getRegistryName().func_110624_b())) {
                    return StackHelper.safeCopy(stack);
                }
            }
            return fallbackStack;
        }
        
        @Override
        public Collection<ItemStack> getSubItems() {
            final ImmutableList.Builder<ItemStack> builder = (ImmutableList.Builder<ItemStack>)ImmutableList.builder();
            for (final ItemStack stack : this.stacks) {
                final Collection<ItemStack> subItems = ItemRef.wrapCrafting(stack).getSubItems();
                builder.addAll((Iterable)subItems.stream().filter(this::matchesItemStack).collect((Collector<? super ItemStack, ?, List<? super ItemStack>>)Collectors.toList()));
            }
            return (Collection<ItemStack>)builder.build();
        }
        
        @Override
        public Object getCraftingObject() {
            return this.stacks;
        }
    }
}
