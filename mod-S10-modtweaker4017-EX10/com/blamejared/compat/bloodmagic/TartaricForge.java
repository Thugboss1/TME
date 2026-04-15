// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.bloodmagic;

import WayofTime.bloodmagic.api.impl.BloodMagicAPI;
import net.minecraft.item.ItemStack;
import com.blamejared.mtlib.utils.BaseAction;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.ModTweaker;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.bloodmagic.TartaricForge")
@ZenRegister
@ModOnly("bloodmagic")
public class TartaricForge
{
    @ZenMethod
    public static void addRecipe(final IItemStack output, final IIngredient[] inputs, final double minSouls, final double soulDrain) {
        if (inputs.length == 0 || inputs.length > 4) {
            CraftTweakerAPI.logError("Invalid Input Array! Maximum size is 4!");
            return;
        }
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(InputHelper.toStack(output), minSouls, soulDrain, InputHelper.toObjects(inputs)));
    }
    
    @ZenMethod
    public static void removeRecipe(final IItemStack[] inputs) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(InputHelper.toStacks(inputs)));
    }
    
    public static String[] getStringFromStacks(final Object[] arr) {
        final String[] retArr = new String[arr.length];
        for (int i = 0; i < arr.length; ++i) {
            retArr[i] = arr[i].toString();
        }
        return retArr;
    }
    
    private static class Add extends BaseAction
    {
        private ItemStack output;
        private double minSouls;
        private double soulDrain;
        private Object[] inputs;
        
        public Add(final ItemStack output, final double minSouls, final double soulDrain, final Object[] inputs) {
            super("TartaricForge");
            this.output = output;
            this.minSouls = minSouls;
            this.soulDrain = soulDrain;
            this.inputs = inputs;
        }
        
        public void apply() {
            BloodMagicAPI.INSTANCE.getRecipeRegistrar().addTartaricForge(this.output, this.minSouls, this.soulDrain, this.inputs);
        }
        
        public String describe() {
            return "Adding TartaricForge recipe for: " + this.output + " from: [" + String.join(",", (CharSequence[])TartaricForge.getStringFromStacks(this.inputs)) + "] minSouls: " + this.minSouls + ", soulDrain: " + this.soulDrain;
        }
    }
    
    private static class Remove extends BaseAction
    {
        private ItemStack[] inputs;
        
        public Remove(final ItemStack[] inputs) {
            super("TartaricForge");
            this.inputs = inputs;
        }
        
        public void apply() {
            BloodMagicAPI.INSTANCE.getRecipeRegistrar().removeTartaricForge(this.inputs);
        }
        
        public String describe() {
            return "Removing TartaricForge recipe for: [" + String.join(",", (CharSequence[])TartaricForge.getStringFromStacks(this.inputs)) + "]";
        }
    }
}
