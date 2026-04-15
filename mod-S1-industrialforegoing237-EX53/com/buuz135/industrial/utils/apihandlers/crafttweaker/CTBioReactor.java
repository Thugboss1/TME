// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils.apihandlers.crafttweaker;

import com.buuz135.industrial.utils.apihandlers.RecipeHandlers;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import crafttweaker.CraftTweakerAPI;
import com.buuz135.industrial.api.recipe.BioReactorEntry;
import net.minecraft.item.ItemStack;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.industrialforegoing.BioReactor")
public class CTBioReactor
{
    @ZenMethod
    public static void add(final IItemStack input) {
        final BioReactorEntry entry = new BioReactorEntry((ItemStack)input.getInternal());
        CraftTweakerAPI.apply((IAction)new Add(entry));
    }
    
    @ZenMethod
    public static void remove(final IItemStack input) {
        CraftTweakerAPI.apply((IAction)new Remove((ItemStack)input.getInternal()));
    }
    
    private static class Add implements IAction
    {
        private final BioReactorEntry entry;
        
        private Add(final BioReactorEntry entry) {
            this.entry = entry;
        }
        
        public void apply() {
            RecipeHandlers.BIOREACTOR_ENTRIES.put((Object)CTAction.ADD, (Object)this.entry);
        }
        
        public String describe() {
            return "Adding BioReactor Entry " + this.entry.getStack().func_82833_r();
        }
    }
    
    private static class Remove implements IAction
    {
        private final ItemStack stack;
        
        private Remove(final ItemStack stack) {
            this.stack = stack;
        }
        
        public void apply() {
            RecipeHandlers.BIOREACTOR_ENTRIES.put((Object)CTAction.REMOVE, (Object)new BioReactorEntry(this.stack));
        }
        
        public String describe() {
            return "Removing BioReactor Entry " + this.stack.func_82833_r();
        }
    }
}
