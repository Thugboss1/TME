// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.integration.crafttweaker;

import java.util.Iterator;
import crafttweaker.CraftTweakerAPI;
import java.util.Collection;
import crafttweaker.api.item.IIngredient;
import com.blamejared.mtlib.helpers.StackHelper;
import java.util.LinkedList;
import java.util.List;
import com.meteor.extrabotany.common.crafting.recipe.RecipeOmniviolet;
import com.blamejared.mtlib.utils.BaseListRemoval;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.mtlib.utils.BaseAction;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import com.meteor.extrabotany.ExtraBotany;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.extrabotany.Omniviolet")
@ModOnly("extrabotany")
@ZenRegister
public class Omniviolet
{
    @ZenMethod
    public static void add(final int output, final IItemStack input) {
        ExtraBotany.LATE_ADDITIONS.add((IAction)new AddShaped(output, input));
    }
    
    @ZenMethod
    public static void remove(final IItemStack input) {
        ExtraBotany.LATE_REMOVALS.add((IAction)new RemoveShaped(input));
    }
    
    public static class AddShaped extends BaseAction
    {
        private final int output;
        private final IItemStack input;
        
        public AddShaped(final int output, final IItemStack input) {
            super("Add Stonesia Recipe");
            this.output = output;
            this.input = input;
        }
        
        public void apply() {
            ExtraBotanyAPI.registerOmnivioletRecipe(this.output, InputHelper.toStack(this.input));
        }
        
        protected String getRecipeInfo() {
            return this.input.getDisplayName();
        }
    }
    
    public static class RemoveShaped extends BaseListRemoval<RecipeOmniviolet>
    {
        private final IItemStack input;
        
        protected RemoveShaped(final IItemStack input) {
            super("Remove Omniviolet Recipe", (List)ExtraBotanyAPI.omnivioletRecipes);
            this.input = input;
        }
        
        public void apply() {
            final LinkedList<RecipeOmniviolet> recipes = new LinkedList<RecipeOmniviolet>();
            for (final RecipeOmniviolet entry : ExtraBotanyAPI.omnivioletRecipes) {
                if (entry != null && entry.getInput() != null && StackHelper.matches((IIngredient)this.input, InputHelper.toIItemStack(entry.getInput()))) {
                    recipes.add(entry);
                }
            }
            if (!recipes.isEmpty()) {
                this.recipes.addAll(recipes);
                super.apply();
            }
            CraftTweakerAPI.getLogger().logInfo(super.describe());
        }
        
        protected String getRecipeInfo(final RecipeOmniviolet arg0) {
            return this.input.getDisplayName();
        }
    }
}
