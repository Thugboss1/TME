// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.util;

import net.minecraft.item.Item;
import net.minecraft.block.Block;
import java.util.List;
import java.util.Collection;
import com.google.common.collect.Lists;
import java.util.Iterator;
import net.minecraft.util.NonNullList;
import java.util.Optional;
import net.minecraft.item.ItemStack;
import java.util.Comparator;
import java.util.PriorityQueue;

public class RecipeMatchRegistry
{
    protected final PriorityQueue<RecipeMatch> items;
    
    public RecipeMatchRegistry() {
        this.items = new PriorityQueue<RecipeMatch>(1, RecipeComparator.INSTANCE);
    }
    
    public Optional<RecipeMatch.Match> matches(final ItemStack... stacks) {
        final NonNullList<ItemStack> nonNullStacks = (NonNullList<ItemStack>)NonNullList.func_191197_a(stacks.length, (Object)ItemStack.field_190927_a);
        for (int i = 0; i < stacks.length; ++i) {
            if (!stacks[i].func_190926_b()) {
                nonNullStacks.set(i, (Object)stacks[i].func_77946_l());
            }
        }
        return this.matches(nonNullStacks);
    }
    
    public Optional<RecipeMatch.Match> matches(final NonNullList<ItemStack> stacks) {
        for (final RecipeMatch recipe : this.items) {
            final Optional<RecipeMatch.Match> match = recipe.matches(stacks);
            if (match.isPresent()) {
                return match;
            }
        }
        return Optional.empty();
    }
    
    public Optional<RecipeMatch.Match> matches(NonNullList<ItemStack> stacks, final int minAmount) {
        stacks = copyItemStackArray(stacks);
        final List<RecipeMatch.Match> matches = Lists.newLinkedList();
        int sum;
        Optional<RecipeMatch.Match> matchOptional;
        RecipeMatch.Match match;
        for (sum = 0; sum < minAmount && (matchOptional = this.matches(stacks)).isPresent(); sum += match.amount) {
            match = matchOptional.get();
            matches.add(match);
            RecipeMatch.removeMatch(stacks, match);
        }
        if (sum < minAmount) {
            return Optional.empty();
        }
        final List<ItemStack> foundStacks = Lists.newLinkedList();
        for (final RecipeMatch.Match m : matches) {
            foundStacks.addAll(m.stacks);
        }
        return Optional.of(new RecipeMatch.Match(foundStacks, sum));
    }
    
    public Optional<RecipeMatch.Match> matchesRecursively(NonNullList<ItemStack> stacks) {
        stacks = copyItemStackArray(stacks);
        final List<RecipeMatch.Match> matches = Lists.newLinkedList();
        int sum = 0;
        Optional<RecipeMatch.Match> matchOptional;
        while ((matchOptional = this.matches(stacks)).isPresent()) {
            final RecipeMatch.Match match = matchOptional.get();
            matches.add(match);
            RecipeMatch.removeMatch(stacks, match);
            sum += match.amount;
        }
        final List<ItemStack> foundStacks = Lists.newLinkedList();
        for (final RecipeMatch.Match m : matches) {
            foundStacks.addAll(m.stacks);
        }
        return Optional.of(new RecipeMatch.Match(foundStacks, sum));
    }
    
    public void addItem(final String oredictItem, final int amountNeeded, final int amountMatched) {
        this.items.add(new RecipeMatch.Oredict(oredictItem, amountNeeded, amountMatched));
    }
    
    public void addItem(final String oredictItem) {
        this.addItem(oredictItem, 1, 1);
    }
    
    public void addItem(final Block block, final int amountMatched) {
        this.items.add(new RecipeMatch.Item(new ItemStack(block), 1, amountMatched));
    }
    
    public void addItem(final Item item, final int amountNeeded, final int amountMatched) {
        this.items.add(new RecipeMatch.Item(new ItemStack(item), amountNeeded, amountMatched));
    }
    
    public void addItem(final ItemStack item, final int amountNeeded, final int amountMatched) {
        this.items.add(new RecipeMatch.Item(item, amountNeeded, amountMatched));
    }
    
    public void addItem(final Item item) {
        this.addItem(item, 1, 1);
    }
    
    public void addRecipeMatch(final RecipeMatch match) {
        this.items.add(match);
    }
    
    public static NonNullList<ItemStack> copyItemStackArray(final NonNullList<ItemStack> in) {
        final NonNullList<ItemStack> stacksCopy = (NonNullList<ItemStack>)NonNullList.func_191197_a(in.size(), (Object)ItemStack.field_190927_a);
        for (int i = 0; i < in.size(); ++i) {
            if (!((ItemStack)in.get(i)).func_190926_b()) {
                stacksCopy.set(i, (Object)((ItemStack)in.get(i)).func_77946_l());
            }
        }
        return stacksCopy;
    }
    
    private static class RecipeComparator implements Comparator<RecipeMatch>
    {
        public static RecipeComparator INSTANCE;
        
        @Override
        public int compare(final RecipeMatch o1, final RecipeMatch o2) {
            return o2.amountMatched - o1.amountMatched;
        }
        
        static {
            RecipeComparator.INSTANCE = new RecipeComparator();
        }
    }
}
