// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils.apihandlers.crafttweaker;

import com.buuz135.industrial.utils.apihandlers.RecipeHandlers;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import crafttweaker.CraftTweakerAPI;
import com.buuz135.industrial.api.recipe.SludgeEntry;
import net.minecraft.item.ItemStack;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.industrialforegoing.SludgeRefiner")
public class CTSludgeRefiner
{
    @ZenMethod
    public static void add(final IItemStack output, final int weight) {
        final SludgeEntry entry = new SludgeEntry((ItemStack)output.getInternal(), weight);
        CraftTweakerAPI.apply((IAction)new Add(entry));
    }
    
    @ZenMethod
    public static void remove(final IItemStack output) {
        CraftTweakerAPI.apply((IAction)new Remove((ItemStack)output.getInternal()));
    }
    
    private static class Add implements IAction
    {
        private final SludgeEntry entry;
        
        private Add(final SludgeEntry entry) {
            this.entry = entry;
        }
        
        public void apply() {
            RecipeHandlers.SLUDGE_ENTRIES.put((Object)CTAction.ADD, (Object)this.entry);
        }
        
        public String describe() {
            return "Adding Sludge Refiner " + this.entry.getStack().func_82833_r();
        }
    }
    
    private static class Remove implements IAction
    {
        private final ItemStack stack;
        
        private Remove(final ItemStack stack) {
            this.stack = stack;
        }
        
        public void apply() {
            RecipeHandlers.SLUDGE_ENTRIES.put((Object)CTAction.REMOVE, (Object)new SludgeEntry(this.stack, 0));
        }
        
        public String describe() {
            return "Removing Sludge Refiner " + this.stack.func_82833_r();
        }
    }
}
