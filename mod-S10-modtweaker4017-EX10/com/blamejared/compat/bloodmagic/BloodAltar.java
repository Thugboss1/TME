// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.bloodmagic;

import WayofTime.bloodmagic.api.impl.BloodMagicAPI;
import com.blamejared.mtlib.utils.BaseAction;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import net.minecraft.item.crafting.Ingredient;
import com.blamejared.mtlib.helpers.InputHelper;
import net.minecraft.item.ItemStack;
import com.blamejared.ModTweaker;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.bloodmagic.BloodAltar")
@ZenRegister
@ModOnly("bloodmagic")
public class BloodAltar
{
    @ZenMethod
    public static void addRecipe(final IItemStack output, final IItemStack input, final int minimumTier, final int syphon, final int consumeRate, final int drainRate) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(Ingredient.func_193369_a(new ItemStack[] { InputHelper.toStack(input) }), InputHelper.toStack(output), minimumTier, syphon, consumeRate, drainRate));
    }
    
    @ZenMethod
    public static void removeRecipe(final IItemStack input) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(InputHelper.toStack(input)));
    }
    
    private static class Add extends BaseAction
    {
        private Ingredient input;
        private ItemStack output;
        private int minTier;
        private int syphon;
        private int consumeRate;
        private int drainRate;
        
        public Add(final Ingredient input, final ItemStack output, final int minTier, final int syphon, final int consumeRate, final int drainRate) {
            super("BloodAltar");
            this.input = input;
            this.output = output;
            this.minTier = minTier;
            this.syphon = syphon;
            this.consumeRate = consumeRate;
            this.drainRate = drainRate;
        }
        
        public void apply() {
            BloodMagicAPI.INSTANCE.getRecipeRegistrar().addBloodAltar(this.input, this.output, this.minTier, this.syphon, this.consumeRate, this.drainRate);
        }
        
        public String describe() {
            return "Adding Blood Altar recipe for: " + this.output + " from: " + this.input + " minTier: " + this.minTier + ", syphon: " + this.syphon + ", consumeRate: " + this.consumeRate + ", drainRate: " + this.drainRate;
        }
    }
    
    private static class Remove extends BaseAction
    {
        private ItemStack input;
        
        public Remove(final ItemStack input) {
            super("BloodAltar");
            this.input = input;
        }
        
        public void apply() {
            BloodMagicAPI.INSTANCE.getRecipeRegistrar().removeBloodAltar(this.input);
        }
        
        public String describe() {
            return "Removing Blood Altar recipe for: " + this.input;
        }
    }
}
