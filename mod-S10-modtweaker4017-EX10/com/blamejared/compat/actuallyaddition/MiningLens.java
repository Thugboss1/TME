// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.actuallyaddition;

import java.util.Iterator;
import com.blamejared.mtlib.utils.BaseListRemoval;
import com.blamejared.mtlib.utils.BaseListAddition;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import java.util.List;
import java.util.Collections;
import de.ellpeck.actuallyadditions.api.recipe.WeightedOre;
import de.ellpeck.actuallyadditions.api.ActuallyAdditionsAPI;
import com.blamejared.ModTweaker;
import crafttweaker.api.oredict.IOreDictEntry;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.actuallyadditions.MiningLens")
@ModOnly("actuallyadditions")
@ZenRegister
public class MiningLens
{
    @ZenMethod
    public static void addStoneOre(final IOreDictEntry ore, final int weight) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(ActuallyAdditionsAPI.STONE_ORES, Collections.singletonList(new WeightedOre(ore.getName(), weight))));
    }
    
    @ZenMethod
    public static void addNetherOre(final IOreDictEntry ore, final int weight) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(ActuallyAdditionsAPI.NETHERRACK_ORES, Collections.singletonList(new WeightedOre(ore.getName(), weight))));
    }
    
    @ZenMethod
    public static void removeStoneOre(final IOreDictEntry ore) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(ActuallyAdditionsAPI.STONE_ORES, ore.getName()));
    }
    
    @ZenMethod
    public static void removeNetherOre(final IOreDictEntry ore) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(ActuallyAdditionsAPI.NETHERRACK_ORES, ore.getName()));
    }
    
    private static class Add extends BaseListAddition<WeightedOre>
    {
        protected Add(final List<WeightedOre> recipes, final List<WeightedOre> newRecipes) {
            super("MiningLens", (List)recipes, (List)newRecipes);
        }
        
        protected String getRecipeInfo(final WeightedOre recipe) {
            return recipe.name;
        }
    }
    
    public static class Remove extends BaseListRemoval<WeightedOre>
    {
        private String output;
        
        protected Remove(final List<WeightedOre> recipes, final String output) {
            super("MiningLens", (List)recipes);
            this.output = output;
        }
        
        public void apply() {
            for (final WeightedOre recipe : this.list) {
                if (recipe.name.equals(this.output)) {
                    this.recipes.add(recipe);
                }
            }
            super.apply();
        }
        
        protected String getRecipeInfo(final WeightedOre recipe) {
            return recipe.name;
        }
    }
}
