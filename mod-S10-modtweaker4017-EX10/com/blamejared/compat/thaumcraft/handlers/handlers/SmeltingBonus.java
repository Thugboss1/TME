// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.thaumcraft.handlers.handlers;

import java.util.Iterator;
import java.util.List;
import java.util.Collection;
import thaumcraft.api.internal.CommonInternals;
import java.util.ArrayList;
import com.blamejared.mtlib.helpers.LogHelper;
import thaumcraft.api.ThaumcraftApi;
import net.minecraft.item.ItemStack;
import com.blamejared.mtlib.utils.BaseAction;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.ModTweaker;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.oredict.IOreDictEntry;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.item.WeightedItemStack;
import crafttweaker.api.item.IIngredient;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.thaumcraft.SmeltingBonus")
@ZenRegister
@ModOnly("thaumcraft")
public class SmeltingBonus
{
    @ZenMethod
    public static void addSmeltingBonus(final IIngredient input, final WeightedItemStack stack) {
        if (!(input instanceof IItemStack) && !(input instanceof IOreDictEntry)) {
            CraftTweakerAPI.logError("Invalid input for SmeltingBonus");
            return;
        }
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(InputHelper.toObject(input), InputHelper.toStack(stack.getStack()), stack.getChance()));
    }
    
    @ZenMethod
    public static void removeSmeltingBonus(final IIngredient input, final IItemStack stack) {
        if (!(input instanceof IItemStack) && !(input instanceof IOreDictEntry)) {
            CraftTweakerAPI.logError("Invalid input for SmeltingBonus");
            return;
        }
        ModTweaker.LATE_ADDITIONS.add((IAction)new Remove(InputHelper.toObject(input), stack));
    }
    
    private static class Add extends BaseAction
    {
        private ItemStack output;
        private Object input;
        private float chance;
        
        public Add(final Object input, final ItemStack output, final float chance) {
            super("SmeltingBonus");
            this.output = output;
            this.input = input;
            this.chance = chance;
        }
        
        public void apply() {
            ThaumcraftApi.addSmeltingBonus(this.input, this.output, this.chance);
        }
        
        public String describe() {
            return "Adding " + this.getRecipeInfo() + " as a possible smelting bonus for: " + this.input;
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.output);
        }
    }
    
    private static class Remove extends BaseAction
    {
        private IItemStack output;
        private Object input;
        
        public Remove(final Object input, final IItemStack output) {
            super("SmeltingBonus");
            this.output = output;
            this.input = input;
        }
        
        public void apply() {
            final List<ThaumcraftApi.SmeltBonus> remove = new ArrayList<ThaumcraftApi.SmeltBonus>();
            for (final ThaumcraftApi.SmeltBonus bonus : CommonInternals.smeltingBonus) {
                if (bonus.in.equals(this.input) && this.output.matches(InputHelper.toIItemStack(bonus.out))) {
                    remove.add(bonus);
                }
            }
            CommonInternals.smeltingBonus.removeAll(remove);
        }
        
        public String describe() {
            return "Removing " + this.getRecipeInfo() + " as a possible smelting bonus for: " + this.input;
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((IIngredient)this.output);
        }
    }
}
