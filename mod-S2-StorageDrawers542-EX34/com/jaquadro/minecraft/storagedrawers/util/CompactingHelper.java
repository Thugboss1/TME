// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.util;

import net.minecraft.inventory.Container;
import java.util.Arrays;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.crafting.CraftingManager;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import com.jaquadro.minecraft.storagedrawers.config.CompTierRegistry;
import net.minecraft.inventory.InventoryCrafting;
import java.util.ArrayList;
import com.jaquadro.minecraft.storagedrawers.StorageDrawers;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class CompactingHelper
{
    private static InventoryLookup lookup1;
    private static InventoryLookup lookup2;
    private static InventoryLookup lookup3;
    private World world;
    
    public CompactingHelper(final World world) {
        this.world = world;
    }
    
    @Nonnull
    public Result findHigherTier(@Nonnull final ItemStack stack) {
        if (!this.world.field_72995_K && StorageDrawers.config.cache.debugTrace) {
            StorageDrawers.log.info("Finding ascending candidates for " + stack.toString());
        }
        final CompTierRegistry.Record record = StorageDrawers.compRegistry.findHigherTier(stack);
        if (record != null) {
            if (!this.world.field_72995_K && StorageDrawers.config.cache.debugTrace) {
                StorageDrawers.log.info("Found " + record.upper.toString() + " in registry with conv=" + record.convRate);
            }
            return new Result(record.upper, record.convRate);
        }
        final List<ItemStack> candidates = new ArrayList<ItemStack>();
        int lookupSize = this.setupLookup(CompactingHelper.lookup3, stack);
        List<ItemStack> fwdCandidates = this.findAllMatchingRecipes(CompactingHelper.lookup3);
        if (fwdCandidates.size() == 0) {
            lookupSize = this.setupLookup(CompactingHelper.lookup2, stack);
            fwdCandidates = this.findAllMatchingRecipes(CompactingHelper.lookup2);
        }
        if (fwdCandidates.size() > 0) {
            for (final ItemStack match : fwdCandidates) {
                this.setupLookup(CompactingHelper.lookup1, match);
                final List<ItemStack> backCandidates = this.findAllMatchingRecipes(CompactingHelper.lookup1);
                for (final ItemStack comp : backCandidates) {
                    if (comp.func_190916_E() != lookupSize) {
                        continue;
                    }
                    if (!ItemStackOreMatcher.areItemsEqual(comp, stack, false)) {
                        continue;
                    }
                    candidates.add(match);
                    if (!this.world.field_72995_K && StorageDrawers.config.cache.debugTrace) {
                        StorageDrawers.log.info("Found ascending candidate for " + stack.toString() + ": " + match.toString() + " size=" + lookupSize + ", inverse=" + comp.toString());
                        break;
                    }
                    break;
                }
            }
        }
        final ItemStack modMatch = this.findMatchingModCandidate(stack, candidates);
        if (!modMatch.func_190926_b()) {
            return new Result(modMatch, lookupSize);
        }
        if (candidates.size() > 0) {
            return new Result(candidates.get(0), lookupSize);
        }
        if (!this.world.field_72995_K && StorageDrawers.config.cache.debugTrace) {
            StorageDrawers.log.info("No candidates found");
        }
        return new Result(ItemStack.field_190927_a, 0);
    }
    
    @Nonnull
    public Result findLowerTier(@Nonnull final ItemStack stack) {
        if (!this.world.field_72995_K && StorageDrawers.config.cache.debugTrace) {
            StorageDrawers.log.info("Finding descending candidates for " + stack.toString());
        }
        final CompTierRegistry.Record record = StorageDrawers.compRegistry.findLowerTier(stack);
        if (record != null) {
            if (!this.world.field_72995_K && StorageDrawers.config.cache.debugTrace) {
                StorageDrawers.log.info("Found " + record.lower.toString() + " in registry with conv=" + record.convRate);
            }
            return new Result(record.lower, record.convRate);
        }
        final List<ItemStack> candidates = new ArrayList<ItemStack>();
        final Map<ItemStack, Integer> candidatesRate = new HashMap<ItemStack, Integer>();
        for (final IRecipe recipe : CraftingManager.field_193380_a) {
            final ItemStack output = recipe.func_77571_b();
            if (!ItemStackOreMatcher.areItemsEqual(stack, output, true)) {
                continue;
            }
            final ItemStack match = this.tryMatch(stack, (NonNullList<Ingredient>)recipe.func_192400_c());
            if (match.func_190926_b()) {
                continue;
            }
            final int lookupSize = this.setupLookup(CompactingHelper.lookup1, output);
            final List<ItemStack> compMatches = this.findAllMatchingRecipes(CompactingHelper.lookup1);
            for (final ItemStack comp : compMatches) {
                final int recipeSize = recipe.func_192400_c().size();
                if (ItemStackOreMatcher.areItemsEqual(match, comp, true) && comp.func_190916_E() == recipeSize) {
                    candidates.add(match);
                    candidatesRate.put(match, recipeSize);
                    if (this.world.field_72995_K || !StorageDrawers.config.cache.debugTrace) {
                        continue;
                    }
                    StorageDrawers.log.info("Found descending candidate for " + stack.toString() + ": " + match.toString() + " size=" + recipeSize + ", inverse=" + comp.toString());
                }
                else {
                    if (this.world.field_72995_K || !StorageDrawers.config.cache.debugTrace) {
                        continue;
                    }
                    StorageDrawers.log.info("Back-check failed for " + match.toString() + " size=" + lookupSize + ", inverse=" + comp.toString());
                }
            }
        }
        final ItemStack modMatch = this.findMatchingModCandidate(stack, candidates);
        if (!modMatch.func_190926_b()) {
            return new Result(modMatch, candidatesRate.get(modMatch));
        }
        if (candidates.size() > 0) {
            final ItemStack match2 = candidates.get(0);
            return new Result(match2, candidatesRate.get(match2));
        }
        if (!this.world.field_72995_K && StorageDrawers.config.cache.debugTrace) {
            StorageDrawers.log.info("No candidates found");
        }
        return new Result(ItemStack.field_190927_a, 0);
    }
    
    private List<ItemStack> findAllMatchingRecipes(final InventoryCrafting crafting) {
        final List<ItemStack> candidates = new ArrayList<ItemStack>();
        for (final Object aRecipeList : CraftingManager.field_193380_a) {
            final IRecipe recipe = (IRecipe)aRecipeList;
            if (recipe.func_77569_a(crafting, this.world)) {
                final ItemStack result = recipe.func_77572_b(crafting);
                if (result.func_190926_b()) {
                    continue;
                }
                candidates.add(result);
            }
        }
        return candidates;
    }
    
    @Nonnull
    private ItemStack findMatchingModCandidate(@Nonnull final ItemStack reference, final List<ItemStack> candidates) {
        final ResourceLocation referenceName = reference.func_77973_b().getRegistryName();
        if (referenceName != null) {
            for (final ItemStack candidate : candidates) {
                final ResourceLocation matchName = candidate.func_77973_b().getRegistryName();
                if (matchName != null && referenceName.func_110624_b().equals(matchName.func_110624_b())) {
                    return candidate;
                }
            }
        }
        return ItemStack.field_190927_a;
    }
    
    @Nonnull
    private ItemStack tryMatch(@Nonnull final ItemStack stack, final NonNullList<Ingredient> ingredients) {
        if (ingredients.size() != 9 && ingredients.size() != 4) {
            return ItemStack.field_190927_a;
        }
        final Ingredient refIngredient = (Ingredient)ingredients.get(0);
        final ItemStack[] refMatchingStacks = refIngredient.func_193365_a();
        if (refMatchingStacks.length == 0) {
            return ItemStack.field_190927_a;
        }
        for (int i = 1, n = ingredients.size(); i < n; ++i) {
            final Ingredient ingredient = (Ingredient)ingredients.get(i);
            ItemStack match = ItemStack.field_190927_a;
            for (final ItemStack ingItemMatch : refMatchingStacks) {
                if (ingredient.apply(ingItemMatch)) {
                    match = ingItemMatch;
                    break;
                }
            }
            if (match.func_190926_b()) {
                return ItemStack.field_190927_a;
            }
        }
        ItemStack match2 = this.findMatchingModCandidate(stack, Arrays.asList(refMatchingStacks));
        if (match2.func_190926_b()) {
            match2 = refMatchingStacks[0];
        }
        return match2;
    }
    
    private int setupLookup(final InventoryLookup inv, @Nonnull final ItemStack stack) {
        for (int i = 0, n = inv.func_70302_i_(); i < n; ++i) {
            inv.func_70299_a(i, stack);
        }
        return inv.func_70302_i_();
    }
    
    static {
        CompactingHelper.lookup1 = new InventoryLookup(1, 1);
        CompactingHelper.lookup2 = new InventoryLookup(2, 2);
        CompactingHelper.lookup3 = new InventoryLookup(3, 3);
    }
    
    public class Result
    {
        @Nonnull
        private ItemStack stack;
        private int size;
        
        public Result(final ItemStack stack, final int size) {
            this.stack = stack;
            this.size = size;
        }
        
        @Nonnull
        public ItemStack getStack() {
            return this.stack;
        }
        
        public int getSize() {
            return this.size;
        }
    }
    
    private static class InventoryLookup extends InventoryCrafting
    {
        private ItemStack[] stackList;
        
        public InventoryLookup(final int width, final int height) {
            super((Container)null, width, height);
            this.stackList = new ItemStack[width * height];
            for (int i = 0; i < this.stackList.length; ++i) {
                this.stackList[i] = ItemStack.field_190927_a;
            }
        }
        
        public int func_70302_i_() {
            return this.stackList.length;
        }
        
        @Nonnull
        public ItemStack func_70301_a(final int slot) {
            return (slot >= this.func_70302_i_()) ? ItemStack.field_190927_a : this.stackList[slot];
        }
        
        @Nonnull
        public ItemStack func_70304_b(final int slot) {
            return ItemStack.field_190927_a;
        }
        
        @Nonnull
        public ItemStack func_70298_a(final int slot, final int count) {
            return ItemStack.field_190927_a;
        }
        
        public void func_70299_a(final int slot, @Nonnull final ItemStack stack) {
            this.stackList[slot] = stack;
        }
    }
}
