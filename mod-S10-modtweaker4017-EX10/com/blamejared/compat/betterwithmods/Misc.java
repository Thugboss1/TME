// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.betterwithmods;

import java.util.Arrays;
import betterwithmods.module.hardcore.crafting.HCFurnace;
import com.blamejared.mtlib.utils.BaseMapAddition;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import java.util.Map;
import com.blamejared.ModTweaker;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.item.crafting.Ingredient;
import java.util.HashMap;
import crafttweaker.api.item.IIngredient;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.betterwithmods.Misc")
@ModOnly("betterwithmods")
@ZenRegister
public class Misc
{
    @ZenMethod
    public static void setFurnaceSmeltingTime(final IIngredient ingredient, final int time) {
        final HashMap<Ingredient, Integer> map = new HashMap<Ingredient, Integer>();
        map.put(CraftTweakerMC.getIngredient(ingredient), time);
        ModTweaker.LATE_ADDITIONS.add((IAction)new SetSmeltingTime(map));
    }
    
    public static class SetSmeltingTime extends BaseMapAddition<Ingredient, Integer>
    {
        protected SetSmeltingTime(final Map<Ingredient, Integer> map) {
            super("Set HCFurnace Smelting Time", (Map)HCFurnace.FURNACE_TIMINGS, (Map)map);
        }
        
        protected String getRecipeInfo(final Map.Entry<Ingredient, Integer> recipe) {
            return Arrays.toString(recipe.getKey().func_193365_a()) + " -> " + recipe.getValue();
        }
    }
}
