// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.betterwithmods;

import betterwithmods.common.registry.HopperInteractions;
import java.util.Collection;
import betterwithmods.api.tile.IHopperFilter;
import com.blamejared.mtlib.helpers.LogHelper;
import betterwithmods.common.registry.HopperFilter;
import betterwithmods.common.BWRegistry;
import com.blamejared.mtlib.utils.BaseAction;
import net.minecraft.item.ItemStack;
import com.google.common.collect.Lists;
import crafttweaker.api.item.IItemStack;
import net.minecraft.item.crafting.Ingredient;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import java.util.List;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import crafttweaker.api.minecraft.CraftTweakerMC;
import com.blamejared.ModTweaker;
import crafttweaker.api.item.IIngredient;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.betterwithmods.FilteredHopper")
@ModOnly("betterwithmods")
@ZenRegister
public class Hopper
{
    @ZenMethod
    public static void addFilter(final String name, final IIngredient filter) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new AddFilter(name, CraftTweakerMC.getIngredient(filter)));
    }
    
    @ZenMethod
    public static void addFilteredItem(final String name, final IIngredient item) {
        addFilteredItem(name, new IIngredient[] { item });
    }
    
    @ZenMethod
    public static void addFilteredItem(final String name, final IIngredient[] items) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new AddFilterItem(name, (List<Ingredient>)Arrays.stream(items).map((Function<? super IIngredient, ?>)CraftTweakerMC::getIngredient).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList())));
    }
    
    @ZenMethod
    public static void addFilterRecipe(final String name, final IIngredient input, final IItemStack[] outputs, final IItemStack[] secondary) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new AddHopperRecipe(name, CraftTweakerMC.getIngredient(input), Lists.newArrayList((Object[])CraftTweakerMC.getItemStacks(outputs)), Lists.newArrayList((Object[])CraftTweakerMC.getItemStacks(secondary))));
    }
    
    @ZenMethod
    public static void addSoulUrnRecipe(final IIngredient input, final IItemStack[] outputs, final IItemStack[] secondary) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new AddSoulUrnRecipe(CraftTweakerMC.getIngredient(input), Lists.newArrayList((Object[])CraftTweakerMC.getItemStacks(outputs)), Lists.newArrayList((Object[])CraftTweakerMC.getItemStacks(secondary))));
    }
    
    @ZenMethod
    public static void clearFilter(final String name) {
        ModTweaker.LATE_REMOVALS.add((IAction)new ClearFilter(name));
    }
    
    @ZenMethod
    public static void removeRecipe(final IItemStack[] outputs, final IItemStack[] secondary) {
        ModTweaker.LATE_REMOVALS.add((IAction)new RemoveHopperRecipe(Lists.newArrayList((Object[])CraftTweakerMC.getItemStacks(outputs)), Lists.newArrayList((Object[])CraftTweakerMC.getItemStacks(secondary))));
    }
    
    @ZenMethod
    public static void removeRecipeByInput(final IItemStack input) {
        ModTweaker.LATE_REMOVALS.add((IAction)new RemoveHopperRecipeByInput(CraftTweakerMC.getItemStack(input)));
    }
    
    @ZenMethod
    public static void removeAll() {
        ModTweaker.LATE_REMOVALS.add((IAction)new RemoveAll());
    }
    
    public static class AddFilter extends BaseAction
    {
        Ingredient ingredient;
        String filterName;
        
        protected AddFilter(final String filterName, final Ingredient ingredient) {
            super("Filtered Hopper");
            this.filterName = filterName;
            this.ingredient = ingredient;
        }
        
        protected String getRecipeInfo() {
            return this.filterName + " (" + Arrays.toString(this.ingredient.func_193365_a()) + ")";
        }
        
        public void apply() {
            if (BWRegistry.HOPPER_FILTERS.getFilter(this.filterName) != HopperFilter.NONE) {
                LogHelper.logWarning(String.format("Hopper Filter %s couldn't be added: Filter already exists", this.getRecipeInfo()));
            }
            else {
                BWRegistry.HOPPER_FILTERS.addFilter((IHopperFilter)new HopperFilter(this.filterName, this.ingredient, (List)Lists.newArrayList()));
                LogHelper.logInfo(String.format("Successfully added Hopper Filter %s", this.getRecipeInfo()));
            }
        }
    }
    
    public static class ClearFilter extends BaseAction
    {
        String filterName;
        
        protected ClearFilter(final String filterName) {
            super("Filtered Hopper");
            this.filterName = filterName;
        }
        
        protected String getRecipeInfo() {
            return this.filterName;
        }
        
        public void apply() {
            final IHopperFilter filter = BWRegistry.HOPPER_FILTERS.getFilter(this.filterName);
            if (filter == HopperFilter.NONE || !(filter instanceof HopperFilter)) {
                LogHelper.logWarning(String.format("Hopper Filter %s couldn't be cleared: Filter doesn't exist or is not a modifiable filter.", this.getRecipeInfo()));
            }
            else {
                ((HopperFilter)filter).getFiltered().clear();
                LogHelper.logInfo(String.format("Successfully cleared Hopper Filter %s", this.getRecipeInfo()));
            }
        }
    }
    
    public static class AddFilterItem extends BaseAction
    {
        String filterName;
        List<Ingredient> items;
        
        protected AddFilterItem(final String filterName, final List<Ingredient> item) {
            super("Filtered Hopper");
            this.filterName = filterName;
            this.items = item;
        }
        
        protected String getRecipeInfo() {
            return String.format("%s - %s", this.items.stream().map(ingredient -> Arrays.toString(ingredient.func_193365_a())).collect((Collector<? super Object, ?, String>)Collectors.joining(",")), this.filterName);
        }
        
        public void apply() {
            final IHopperFilter filter = BWRegistry.HOPPER_FILTERS.getFilter(this.filterName);
            if (filter == HopperFilter.NONE || !(filter instanceof HopperFilter)) {
                LogHelper.logWarning(String.format("Filtered items %s couldn't be added: Filter doesn't exist or is not a modifiable filter.", this.getRecipeInfo()));
            }
            else {
                ((HopperFilter)filter).getFiltered().addAll(this.items);
                LogHelper.logInfo(String.format("Successfully added items %s", this.getRecipeInfo()));
            }
        }
    }
    
    public static class AddHopperRecipe extends BaseAction
    {
        String filterName;
        Ingredient input;
        List<ItemStack> outputs;
        List<ItemStack> secondary;
        
        public AddHopperRecipe(final String filterName, final Ingredient input, final List<ItemStack> outputs, final List<ItemStack> secondary) {
            super("Filtered Hopper");
            this.filterName = filterName;
            this.input = input;
            this.outputs = outputs;
            this.secondary = secondary;
        }
        
        protected String getRecipeInfo() {
            return String.format("%s -> %s,%s in %s", Arrays.toString(this.input.func_193365_a()), this.outputs.stream().map((Function<? super Object, ?>)ItemStack::func_82833_r).collect((Collector<? super Object, ?, String>)Collectors.joining(",")), this.secondary.stream().map((Function<? super Object, ?>)ItemStack::func_82833_r).collect((Collector<? super Object, ?, String>)Collectors.joining(",")), this.filterName);
        }
        
        public void apply() {
            HopperInteractions.addHopperRecipe(new HopperInteractions.HopperRecipe(this.filterName, this.input, (List)this.outputs, (List)this.secondary));
        }
    }
    
    public static class AddSoulUrnRecipe extends BaseAction
    {
        Ingredient input;
        List<ItemStack> outputs;
        List<ItemStack> secondary;
        
        public AddSoulUrnRecipe(final Ingredient input, final List<ItemStack> outputs, final List<ItemStack> secondary) {
            super("Filtered Hopper");
            this.input = input;
            this.outputs = outputs;
            this.secondary = secondary;
        }
        
        protected String getRecipeInfo() {
            return String.format("%s -> %s,%s (soul urn)", Arrays.toString(this.input.func_193365_a()), this.outputs.stream().map((Function<? super Object, ?>)ItemStack::func_82833_r).collect((Collector<? super Object, ?, String>)Collectors.joining(",")), this.secondary.stream().map((Function<? super Object, ?>)ItemStack::func_82833_r).collect((Collector<? super Object, ?, String>)Collectors.joining(",")));
        }
        
        public void apply() {
            HopperInteractions.addHopperRecipe((HopperInteractions.HopperRecipe)new HopperInteractions.SoulUrnRecipe(this.input, (List)this.outputs, (List)this.secondary));
        }
    }
    
    public static class RemoveHopperRecipe extends BaseAction
    {
        List<ItemStack> outputs;
        List<ItemStack> secondary;
        
        public RemoveHopperRecipe(final List<ItemStack> outputs, final List<ItemStack> secondary) {
            super("Filtered Hopper");
            this.outputs = outputs;
            this.secondary = secondary;
        }
        
        protected String getRecipeInfo() {
            return String.format("%s,%s", this.outputs.stream().map((Function<? super Object, ?>)ItemStack::func_82833_r).collect((Collector<? super Object, ?, String>)Collectors.joining(",")), this.secondary.stream().map((Function<? super Object, ?>)ItemStack::func_82833_r).collect((Collector<? super Object, ?, String>)Collectors.joining(",")));
        }
        
        public void apply() {
            if (!HopperInteractions.remove((List)this.outputs, (List)this.secondary)) {
                LogHelper.logWarning(String.format("No recipes were removed for outputs %s", this.getRecipeInfo()));
            }
            else {
                LogHelper.logInfo(String.format("Successfully removed all recipes for %s", this.getRecipeInfo()));
            }
        }
    }
    
    public static class RemoveHopperRecipeByInput extends BaseAction
    {
        ItemStack input;
        
        public RemoveHopperRecipeByInput(final ItemStack input) {
            super("Filtered Hopper");
            this.input = input;
        }
        
        protected String getRecipeInfo() {
            return this.input.func_82833_r();
        }
        
        public void apply() {
            if (!HopperInteractions.removeByInput(this.input)) {
                LogHelper.logWarning(String.format("No recipes were removed for input %s", this.getRecipeInfo()));
            }
            else {
                LogHelper.logInfo(String.format("Successfully removed all recipes for %s", this.getRecipeInfo()));
            }
        }
    }
    
    public static class RemoveAll extends BaseAction
    {
        public RemoveAll() {
            super("Filtered Hopper");
        }
        
        public void apply() {
            HopperInteractions.RECIPES.clear();
        }
    }
}
