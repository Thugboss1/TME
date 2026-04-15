// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils.apihandlers.crafttweaker;

import net.minecraftforge.fluids.Fluid;
import com.buuz135.industrial.proxy.FluidsRegistry;
import com.buuz135.industrial.utils.apihandlers.RecipeHandlers;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import crafttweaker.CraftTweakerAPI;
import com.buuz135.industrial.api.extractor.ExtractorEntry;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.industrialforegoing.Extractor")
public class CTExtractor
{
    @ZenMethod
    public static void add(final IItemStack input, final ILiquidStack stack) {
        final ExtractorEntry extractorEntry = new ExtractorEntry((ItemStack)input.getInternal(), (FluidStack)stack.getInternal());
        CraftTweakerAPI.apply((IAction)new Add(extractorEntry));
    }
    
    @ZenMethod
    public static void add(final IItemStack input, final ILiquidStack stack, final float breakChance) {
        final ExtractorEntry extractorEntry = new ExtractorEntry((ItemStack)input.getInternal(), (FluidStack)stack.getInternal(), breakChance);
        CraftTweakerAPI.apply((IAction)new Add(extractorEntry));
    }
    
    @ZenMethod
    public static void remove(final IItemStack input) {
        CraftTweakerAPI.apply((IAction)new Remove((ItemStack)input.getInternal()));
    }
    
    private static class Add implements IAction
    {
        private final ExtractorEntry entry;
        
        private Add(final ExtractorEntry entry) {
            this.entry = entry;
        }
        
        public void apply() {
            RecipeHandlers.EXTRACTOR_ENTRIES.put((Object)CTAction.ADD, (Object)this.entry);
        }
        
        public String describe() {
            return "Adding Extractor enties" + this.entry.getItemStack().func_82833_r();
        }
    }
    
    private static class Remove implements IAction
    {
        private final ItemStack stack;
        
        private Remove(final ItemStack stack) {
            this.stack = stack;
        }
        
        public void apply() {
            RecipeHandlers.EXTRACTOR_ENTRIES.put((Object)CTAction.REMOVE, (Object)new ExtractorEntry(this.stack, new FluidStack((Fluid)FluidsRegistry.LATEX, 1)));
        }
        
        public String describe() {
            return "Removing Extractor " + this.stack.func_82833_r();
        }
    }
}
