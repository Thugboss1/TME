// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.botania.handlers;

import java.util.Iterator;
import crafttweaker.CraftTweakerAPI;
import java.util.Collection;
import com.blamejared.mtlib.helpers.StackHelper;
import java.util.LinkedList;
import com.blamejared.mtlib.utils.BaseListRemoval;
import com.blamejared.mtlib.helpers.LogHelper;
import java.util.List;
import java.util.Collections;
import vazkii.botania.api.BotaniaAPI;
import com.blamejared.mtlib.utils.BaseListAddition;
import vazkii.botania.common.item.block.ItemBlockSpecialFlower;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import vazkii.botania.api.recipe.RecipePetals;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.ModTweaker;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.botania.Apothecary")
@ModOnly("botania")
@ZenRegister
public class Apothecary
{
    protected static final String name = "Botania Petal";
    
    @ZenMethod
    public static void addRecipe(final IItemStack output, final IIngredient[] input) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(new RecipePetals(InputHelper.toStack(output), InputHelper.toObjects(input))));
    }
    
    @ZenMethod
    public static void addRecipe(final String output, final IIngredient[] input) {
        addRecipe(InputHelper.toIItemStack(ItemBlockSpecialFlower.ofType(output)), input);
    }
    
    @ZenMethod
    public static void removeRecipe(final IIngredient output) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(output));
    }
    
    @ZenMethod
    public static void removeRecipe(final String output) {
        removeRecipe((IIngredient)InputHelper.toIItemStack(ItemBlockSpecialFlower.ofType(output)));
    }
    
    private static class Add extends BaseListAddition<RecipePetals>
    {
        public Add(final RecipePetals recipe) {
            super("Botania Petal", BotaniaAPI.petalRecipes, (List)Collections.singletonList(recipe));
        }
        
        public String getRecipeInfo(final RecipePetals recipe) {
            return LogHelper.getStackDescription((Object)recipe.getOutput());
        }
    }
    
    private static class Remove extends BaseListRemoval<RecipePetals>
    {
        final IIngredient output;
        
        public Remove(final IIngredient output) {
            super("Botania Petal", BotaniaAPI.petalRecipes, (List)Collections.emptyList());
            this.output = output;
        }
        
        public String getRecipeInfo(final RecipePetals recipe) {
            return LogHelper.getStackDescription((Object)recipe.getOutput());
        }
        
        public void apply() {
            final LinkedList<RecipePetals> result = new LinkedList<RecipePetals>();
            for (final RecipePetals entry : BotaniaAPI.petalRecipes) {
                if (entry != null && entry.getOutput() != null && StackHelper.matches(this.output, InputHelper.toIItemStack(entry.getOutput()))) {
                    result.add(entry);
                }
            }
            if (!result.isEmpty()) {
                this.recipes.addAll(result);
                super.apply();
            }
            else {
                LogHelper.logWarning(String.format("No %s Recipe found for %s. Command ignored!", "Botania Petal", this.output.toString()));
            }
            CraftTweakerAPI.getLogger().logInfo(super.describe());
        }
        
        public String describe() {
            return "Attempting to remove apothecary recipe for " + this.output.getItems();
        }
    }
}
