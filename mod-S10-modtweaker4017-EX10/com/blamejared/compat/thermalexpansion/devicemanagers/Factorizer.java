// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.thermalexpansion.devicemanagers;

import net.minecraft.item.ItemStack;
import cofh.thermalexpansion.util.managers.device.FactorizerManager;
import crafttweaker.api.minecraft.CraftTweakerMC;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import com.blamejared.ModTweaker;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.thermalexpansion.Factorizer")
@ModOnly("thermalexpansion")
@ZenRegister
public class Factorizer
{
    @ZenMethod
    public static void addRecipeSplit(final IItemStack in, final IItemStack out) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new ActionAddFactorizer(ActionAddFactorizer.Type.Split, in, out));
    }
    
    @ZenMethod
    public static void addRecipeCombine(final IItemStack in, final IItemStack out) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new ActionAddFactorizer(ActionAddFactorizer.Type.Combine, in, out));
    }
    
    @ZenMethod
    public static void addRecipeBoth(final IItemStack combined, final IItemStack split) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new ActionAddFactorizer(ActionAddFactorizer.Type.Both, combined, split));
    }
    
    @ZenMethod
    public static void removeRecipeCombine(final IItemStack in) {
        ModTweaker.LATE_REMOVALS.add((IAction)new ActionRemoveFactorizer(in, false));
    }
    
    @ZenMethod
    public static void removeRecipeSplit(final IItemStack in) {
        ModTweaker.LATE_REMOVALS.add((IAction)new ActionRemoveFactorizer(in, true));
    }
    
    private static final class ActionAddFactorizer implements IAction
    {
        private final Type type;
        private final IItemStack input;
        private final IItemStack output;
        
        private ActionAddFactorizer(final Type type, final IItemStack input, final IItemStack output) {
            this.type = type;
            this.input = input;
            this.output = output;
        }
        
        public void apply() {
            final ItemStack inputStack = CraftTweakerMC.getItemStack(this.input);
            final ItemStack outputStack = CraftTweakerMC.getItemStack(this.output);
            switch (this.type) {
                case Split: {
                    FactorizerManager.addRecipe(inputStack, outputStack, true);
                    break;
                }
                case Combine: {
                    FactorizerManager.addRecipe(inputStack, outputStack, false);
                    break;
                }
                case Both: {
                    FactorizerManager.addRecipe(inputStack, outputStack, true);
                    FactorizerManager.addRecipe(outputStack, inputStack, false);
                    break;
                }
            }
        }
        
        public String describe() {
            switch (this.type) {
                case Split: {
                    return String.format("Adding Factorizer Split recipe for %s -> %s", this.input.toCommandString(), this.output.toCommandString());
                }
                case Combine: {
                    return String.format("Adding Factorizer Combine recipe for %s -> %s", this.input.toCommandString(), this.output.toCommandString());
                }
                case Both: {
                    return String.format("Adding Factorizer Two-Way recipe for %s <-> %s", this.input.toCommandString(), this.output.toCommandString());
                }
                default: {
                    return "Error, no valid Factorizer type!";
                }
            }
        }
        
        private enum Type
        {
            Split, 
            Combine, 
            Both;
        }
    }
    
    private static final class ActionRemoveFactorizer implements IAction
    {
        private final IItemStack input;
        private final boolean isSplit;
        
        private ActionRemoveFactorizer(final IItemStack input, final boolean isSplit) {
            this.input = input;
            this.isSplit = isSplit;
        }
        
        public void apply() {
            FactorizerManager.removeRecipe(CraftTweakerMC.getItemStack(this.input), this.isSplit);
        }
        
        public String describe() {
            return "Removing Factorizer for " + this.input.toCommandString();
        }
    }
}
