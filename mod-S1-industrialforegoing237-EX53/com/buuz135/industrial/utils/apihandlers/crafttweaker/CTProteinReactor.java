// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils.apihandlers.crafttweaker;

import com.buuz135.industrial.utils.apihandlers.RecipeHandlers;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import crafttweaker.CraftTweakerAPI;
import com.buuz135.industrial.api.recipe.ProteinReactorEntry;
import net.minecraft.item.ItemStack;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.industrialforegoing.ProteinReactor")
public class CTProteinReactor
{
    @ZenMethod
    public static void add(final IItemStack input) {
        final ProteinReactorEntry entry = new ProteinReactorEntry((ItemStack)input.getInternal());
        CraftTweakerAPI.apply((IAction)new Add(entry));
    }
    
    @ZenMethod
    public static void remove(final IItemStack input) {
        CraftTweakerAPI.apply((IAction)new Remove((ItemStack)input.getInternal()));
    }
    
    private static class Add implements IAction
    {
        private final ProteinReactorEntry entry;
        
        private Add(final ProteinReactorEntry entry) {
            this.entry = entry;
        }
        
        public void apply() {
            RecipeHandlers.PROTEIN_REACTOR_ENTRIES.put((Object)CTAction.ADD, (Object)this.entry);
        }
        
        public String describe() {
            return "Adding Protein Reactor Entry " + this.entry.getStack().func_82833_r();
        }
    }
    
    private static class Remove implements IAction
    {
        private final ItemStack stack;
        
        private Remove(final ItemStack stack) {
            this.stack = stack;
        }
        
        public void apply() {
            RecipeHandlers.PROTEIN_REACTOR_ENTRIES.put((Object)CTAction.REMOVE, (Object)new ProteinReactorEntry(this.stack));
        }
        
        public String describe() {
            return "Removing Protein Reactor Entry " + this.stack.func_82833_r();
        }
    }
}
