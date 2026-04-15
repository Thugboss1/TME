// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.botania.handlers;

import java.util.Iterator;
import java.util.regex.Matcher;
import crafttweaker.CraftTweakerAPI;
import java.util.Collection;
import java.util.regex.Pattern;
import com.blamejared.mtlib.helpers.StringHelper;
import java.util.LinkedList;
import com.blamejared.mtlib.utils.BaseListRemoval;
import java.util.List;
import java.util.Collections;
import com.blamejared.mtlib.utils.BaseListAddition;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import vazkii.botania.api.recipe.RecipeBrew;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.ModTweaker;
import vazkii.botania.api.BotaniaAPI;
import com.blamejared.mtlib.helpers.LogHelper;
import crafttweaker.api.item.IIngredient;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.botania.Brew")
@ModOnly("botania")
@ZenRegister
public class Brew
{
    public static final String name = "Botania Brew";
    
    @ZenMethod
    public static void addRecipe(final IIngredient[] inputItems, final String brewName) {
        if (inputItems == null || inputItems.length == 0 || brewName == null || brewName.length() == 0) {
            LogHelper.logError(String.format("Required parameters missing for %s Recipe.", "Botania Brew"));
            return;
        }
        if (!BotaniaAPI.brewMap.containsKey(brewName)) {
            LogHelper.logError(String.format("Unknown brew name \"%s\" for %s recipe.", brewName, "Botania Brew"));
        }
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(new RecipeBrew((vazkii.botania.api.brew.Brew)BotaniaAPI.brewMap.get(brewName), InputHelper.toObjects(inputItems))));
    }
    
    @ZenMethod
    public static void removeRecipe(final String brewName) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(brewName));
    }
    
    private static class Add extends BaseListAddition<RecipeBrew>
    {
        protected Add(final RecipeBrew recipe) {
            super("Botania Brew", BotaniaAPI.brewRecipes, (List)Collections.singletonList(recipe));
        }
        
        protected String getRecipeInfo(final RecipeBrew recipe) {
            return recipe.getBrew().getKey();
        }
    }
    
    public static class Remove extends BaseListRemoval<RecipeBrew>
    {
        final String brewName;
        
        protected Remove(final String brewName) {
            super("Botania Brew", BotaniaAPI.brewRecipes);
            this.brewName = brewName;
        }
        
        protected String getRecipeInfo(final RecipeBrew recipe) {
            return recipe.getBrew().getKey();
        }
        
        public void apply() {
            final List<RecipeBrew> recipes = new LinkedList<RecipeBrew>();
            final Matcher matcher = Pattern.compile(StringHelper.wildcardToRegex(this.brewName)).matcher("");
            for (final RecipeBrew recipe : BotaniaAPI.brewRecipes) {
                matcher.reset(recipe.getBrew().getKey());
                if (matcher.matches()) {
                    recipes.add(recipe);
                }
            }
            if (!recipes.isEmpty()) {
                this.recipes.addAll(recipes);
                super.apply();
            }
            else {
                LogHelper.logWarning(String.format("No %s recipe found for %s. Command ignored!", this.name, this.brewName));
            }
            CraftTweakerAPI.getLogger().logInfo(super.describe());
        }
        
        public String describe() {
            return "Attempting to remove brewing recipe for " + this.brewName;
        }
    }
}
