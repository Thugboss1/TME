// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.integration.crafttweaker;

import java.util.Iterator;
import crafttweaker.CraftTweakerAPI;
import java.util.Collection;
import crafttweaker.api.item.IIngredient;
import com.blamejared.mtlib.helpers.StackHelper;
import net.minecraft.item.ItemStack;
import java.util.LinkedList;
import java.util.List;
import com.meteor.extrabotany.common.crafting.recipe.RecipeStonesia;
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

@ZenClass("mods.extrabotany.Stonesia")
@ModOnly("extrabotany")
@ZenRegister
public class Stonesia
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
            ExtraBotanyAPI.registerStonesiaRecipe(this.output, InputHelper.toStack(this.input));
        }
        
        protected String getRecipeInfo() {
            return this.input.getDisplayName();
        }
    }
    
    public static class RemoveShaped extends BaseListRemoval<RecipeStonesia>
    {
        private final IItemStack input;
        
        protected RemoveShaped(final IItemStack input) {
            super("Remove Stonesia Recipe", (List)ExtraBotanyAPI.stonesiaRecipes);
            this.input = input;
        }
        
        public void apply() {
            final LinkedList<RecipeStonesia> recipes = new LinkedList<RecipeStonesia>();
            for (final RecipeStonesia entry : ExtraBotanyAPI.stonesiaRecipes) {
                if (entry != null && entry.getInput() != null && entry.getInput() instanceof ItemStack && StackHelper.matches((IIngredient)this.input, InputHelper.toIItemStack((ItemStack)entry.getInput()))) {
                    recipes.add(entry);
                }
            }
            if (!recipes.isEmpty()) {
                this.recipes.addAll(recipes);
                super.apply();
            }
            CraftTweakerAPI.getLogger().logInfo(super.describe());
        }
        
        protected String getRecipeInfo(final RecipeStonesia arg0) {
            return this.input.getDisplayName();
        }
    }
}
