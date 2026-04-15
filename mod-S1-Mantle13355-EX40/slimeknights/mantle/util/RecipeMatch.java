// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.util;

import java.util.stream.IntStream;
import java.util.Set;
import com.google.common.collect.Sets;
import java.util.Collection;
import java.util.Iterator;
import net.minecraftforge.oredict.OreDictionary;
import com.google.common.collect.Lists;
import com.google.common.collect.ImmutableList;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import java.util.Optional;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import java.util.List;

public abstract class RecipeMatch
{
    public final int amountNeeded;
    public final int amountMatched;
    
    public RecipeMatch(final int amountMatched, final int amountNeeded) {
        this.amountMatched = amountMatched;
        this.amountNeeded = amountNeeded;
    }
    
    public abstract List<ItemStack> getInputs();
    
    public abstract Optional<Match> matches(final NonNullList<ItemStack> p0);
    
    public static RecipeMatch of(final String oredict) {
        return of(oredict, 1);
    }
    
    public static RecipeMatch of(final String oredict, final int matched) {
        return of(oredict, 1, matched);
    }
    
    public static RecipeMatch of(final String oredict, final int amount, final int matched) {
        return new Oredict(oredict, amount, matched);
    }
    
    public static RecipeMatch of(final List<ItemStack> oredict) {
        return of(oredict, 1);
    }
    
    public static RecipeMatch of(final List<ItemStack> oredict, final int matched) {
        return of(oredict, 1, matched);
    }
    
    public static RecipeMatch of(final List<ItemStack> oredict, final int amount, final int matched) {
        return new Oredict(oredict, amount, matched);
    }
    
    public static RecipeMatch of(final net.minecraft.item.Item item) {
        return of(item, 1);
    }
    
    public static RecipeMatch of(final net.minecraft.item.Item item, final int matched) {
        return of(item, 1, matched);
    }
    
    public static RecipeMatch of(final net.minecraft.item.Item item, final int amount, final int matched) {
        return new Item(new ItemStack(item), amount, matched);
    }
    
    public static RecipeMatch of(final Block block) {
        return of(block, 1);
    }
    
    public static RecipeMatch of(final Block block, final int matched) {
        return of(block, 1, matched);
    }
    
    public static RecipeMatch of(final Block block, final int amount, final int matched) {
        return new Item(new ItemStack(block), amount, matched);
    }
    
    public static RecipeMatch of(final ItemStack stack) {
        return of(stack, 1);
    }
    
    public static RecipeMatch of(final ItemStack stack, final int matched) {
        return of(stack, 1, matched);
    }
    
    public static RecipeMatch of(final ItemStack stack, final int amount, final int matched) {
        return new Item(stack.func_77946_l(), amount, matched);
    }
    
    public static RecipeMatch ofNBT(final ItemStack stack) {
        return ofNBT(stack, 1);
    }
    
    public static RecipeMatch ofNBT(final ItemStack stack, final int matched) {
        return new ItemCombination(matched, new ItemStack[] { stack });
    }
    
    public static void removeMatch(final NonNullList<ItemStack> stacks, final Match match) {
        final int[] amountsRemoved = new int[match.stacks.size()];
        removeOrder(stacks, match.stacks, amountsRemoved);
        removeRemaining(stacks, match.stacks, amountsRemoved);
    }
    
    private static void removeOrder(final NonNullList<ItemStack> stacks, final List<ItemStack> toRemove, final int[] amountsRemoved) {
        int i = 0;
        for (int j = 0; j < amountsRemoved.length; ++j) {
            final ItemStack stack = toRemove.get(j);
            while (i < stacks.size()) {
                if (ItemStack.func_179545_c(stack, (ItemStack)stacks.get(i)) && ItemStack.func_77970_a(stack, (ItemStack)stacks.get(i))) {
                    if (((ItemStack)stacks.get(i)).func_190916_E() >= stack.func_190916_E()) {
                        ((ItemStack)stacks.get(i)).func_190918_g(stack.func_190916_E());
                        if (((ItemStack)stacks.get(i)).func_190916_E() == 0) {
                            stacks.set(i, (Object)ItemStack.field_190927_a);
                        }
                        final int n = j;
                        amountsRemoved[n] += stack.func_190916_E();
                    }
                    ++i;
                    break;
                }
                ++i;
            }
        }
    }
    
    private static void removeRemaining(final NonNullList<ItemStack> stacks, final List<ItemStack> toRemove, final int[] amountsRemoved) {
        for (int j = 0; j < amountsRemoved.length; ++j) {
            final ItemStack stack = toRemove.get(j);
            for (int needed = stack.func_190916_E() - amountsRemoved[j], i = 0; i < stacks.size() && needed > 0; ++i) {
                if (ItemStack.func_179545_c(stack, (ItemStack)stacks.get(i)) && ItemStack.func_77970_a(stack, (ItemStack)stacks.get(i))) {
                    final int change = Math.min(((ItemStack)stacks.get(i)).func_190916_E(), needed);
                    ((ItemStack)stacks.get(i)).func_190918_g(change);
                    if (((ItemStack)stacks.get(i)).func_190916_E() == 0) {
                        stacks.set(i, (Object)ItemStack.field_190927_a);
                    }
                    needed -= change;
                }
            }
        }
    }
    
    public static class Item extends RecipeMatch
    {
        private final ItemStack template;
        
        public Item(final ItemStack template, final int amountNeeded) {
            this(template, amountNeeded, 1);
        }
        
        public Item(final ItemStack template, final int amountNeeded, final int amountMatched) {
            super(amountMatched, amountNeeded);
            this.template = template;
        }
        
        @Override
        public List<ItemStack> getInputs() {
            return (List<ItemStack>)ImmutableList.of((Object)this.template);
        }
        
        @Override
        public Optional<Match> matches(final NonNullList<ItemStack> stacks) {
            final List<ItemStack> found = Lists.newLinkedList();
            int stillNeeded = this.amountNeeded;
            for (final ItemStack stack : stacks) {
                if (OreDictionary.itemMatches(this.template, stack, false)) {
                    final ItemStack copy = stack.func_77946_l();
                    copy.func_190920_e(Math.min(copy.func_190916_E(), stillNeeded));
                    found.add(copy);
                    stillNeeded -= copy.func_190916_E();
                    if (stillNeeded <= 0) {
                        return Optional.of(new Match(found, this.amountMatched));
                    }
                    continue;
                }
            }
            return Optional.empty();
        }
    }
    
    public static class ItemCombination extends RecipeMatch
    {
        protected final NonNullList<ItemStack> itemStacks;
        
        public ItemCombination(final int amountMatched, final ItemStack... stacks) {
            super(amountMatched, 0);
            final NonNullList<ItemStack> nonNullStacks = (NonNullList<ItemStack>)NonNullList.func_191197_a(stacks.length, (Object)ItemStack.field_190927_a);
            for (int i = 0; i < stacks.length; ++i) {
                if (!stacks[i].func_190926_b()) {
                    nonNullStacks.set(i, (Object)stacks[i].func_77946_l());
                }
            }
            this.itemStacks = nonNullStacks;
        }
        
        @Override
        public List<ItemStack> getInputs() {
            return (List<ItemStack>)ImmutableList.copyOf((Collection)this.itemStacks);
        }
        
        @Override
        public Optional<Match> matches(final NonNullList<ItemStack> stacks) {
            final List<ItemStack> found = Lists.newLinkedList();
            final Set<Integer> needed = Sets.newHashSet();
            for (int i = 0; i < this.itemStacks.size(); ++i) {
                if (!((ItemStack)this.itemStacks.get(i)).func_190926_b()) {
                    needed.add(i);
                }
            }
            for (final ItemStack stack : stacks) {
                final Iterator<Integer> iter = needed.iterator();
                while (iter.hasNext()) {
                    final int index = iter.next();
                    final ItemStack template = (ItemStack)this.itemStacks.get(index);
                    if (ItemStack.func_179545_c(template, stack) && ItemStack.func_77970_a(template, stack)) {
                        final ItemStack copy = stack.func_77946_l();
                        copy.func_190920_e(1);
                        found.add(copy);
                        iter.remove();
                        break;
                    }
                }
            }
            if (needed.isEmpty()) {
                return Optional.of(new Match(found, this.amountMatched));
            }
            return Optional.empty();
        }
    }
    
    public static class Oredict extends RecipeMatch
    {
        private final List<ItemStack> oredictEntry;
        
        public Oredict(final List<ItemStack> oredictEntry, final int amountNeeded) {
            this(oredictEntry, amountNeeded, 1);
        }
        
        public Oredict(final List<ItemStack> oredictEntry, final int amountNeeded, final int amountMatched) {
            super(amountMatched, amountNeeded);
            this.oredictEntry = oredictEntry;
        }
        
        public Oredict(final String oredictEntry, final int amountNeeded) {
            this(oredictEntry, amountNeeded, 1);
        }
        
        public Oredict(final String oredictEntry, final int amountNeeded, final int amountMatched) {
            super(amountMatched, amountNeeded);
            this.oredictEntry = (List<ItemStack>)OreDictionary.getOres(oredictEntry);
        }
        
        @Override
        public List<ItemStack> getInputs() {
            final ImmutableList.Builder<ItemStack> builder = (ImmutableList.Builder<ItemStack>)ImmutableList.builder();
            this.oredictEntry.forEach(stack -> IntStream.range(0, this.amountNeeded).forEach(i -> builder.add((Object)stack)));
            return (List<ItemStack>)builder.build();
        }
        
        @Override
        public Optional<Match> matches(final NonNullList<ItemStack> stacks) {
            final List<ItemStack> found = Lists.newLinkedList();
            int stillNeeded = this.amountNeeded;
            for (final ItemStack ore : this.oredictEntry) {
                for (final ItemStack stack : stacks) {
                    if (OreDictionary.itemMatches(ore, stack, false)) {
                        final ItemStack copy = stack.func_77946_l();
                        copy.func_190920_e(Math.min(copy.func_190916_E(), stillNeeded));
                        found.add(copy);
                        stillNeeded -= copy.func_190916_E();
                        if (stillNeeded <= 0) {
                            return Optional.of(new Match(found, this.amountMatched));
                        }
                        continue;
                    }
                }
            }
            return Optional.empty();
        }
    }
    
    public static class Match
    {
        public List<ItemStack> stacks;
        public int amount;
        
        public Match(final List<ItemStack> stacks, final int amount) {
            this.stacks = stacks;
            this.amount = amount;
        }
    }
}
