// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils.apihandlers.crafttweaker;

import com.buuz135.industrial.utils.apihandlers.RecipeHandlers;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import crafttweaker.CraftTweakerAPI;
import com.buuz135.industrial.api.recipe.FluidDictionaryEntry;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.industrialforegoing.FluidDictionary")
public class CTFluidDictionary
{
    @ZenMethod
    public static void add(final String fluidInput, final String fluidOutput, final double ratio) {
        CraftTweakerAPI.apply((IAction)new Add(new FluidDictionaryEntry(fluidInput, fluidOutput, ratio)));
    }
    
    @ZenMethod
    public static void remove(final String fluidInput, final String fluidOutput) {
        CraftTweakerAPI.apply((IAction)new Remove(fluidInput, fluidOutput));
    }
    
    private static class Add implements IAction
    {
        private final FluidDictionaryEntry entry;
        
        private Add(final FluidDictionaryEntry entry) {
            this.entry = entry;
        }
        
        public void apply() {
            RecipeHandlers.FLUID_DICTIONARY_ENTRIES.put((Object)CTAction.ADD, (Object)this.entry);
        }
        
        public String describe() {
            return "Adding FluidDictionary Entry " + this.entry.getFluidOrigin() + " * " + this.entry.getRatio() + " = " + this.entry.getFluidResult();
        }
    }
    
    private static class Remove implements IAction
    {
        private final String origin;
        private final String result;
        
        private Remove(final String origin, final String result) {
            this.origin = origin;
            this.result = result;
        }
        
        public void apply() {
            RecipeHandlers.FLUID_DICTIONARY_ENTRIES.put((Object)CTAction.REMOVE, (Object)new FluidDictionaryEntry(this.origin, this.result, 0.0));
        }
        
        public String describe() {
            return "Removing  FluidDictionary Entry " + this.origin + " " + this.result;
        }
    }
}
