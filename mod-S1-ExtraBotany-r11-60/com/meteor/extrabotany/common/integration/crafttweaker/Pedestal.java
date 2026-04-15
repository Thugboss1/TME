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
import com.meteor.extrabotany.common.crafting.recipe.RecipePedestal;
import com.blamejared.mtlib.utils.BaseListRemoval;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.mtlib.utils.BaseAction;
import stanhebben.zenscript.annotations.Optional;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import com.meteor.extrabotany.ExtraBotany;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.extrabotany.Pedestal")
@ModOnly("extrabotany")
@ZenRegister
public class Pedestal
{
    @ZenMethod
    public static void add(final IItemStack output, final IItemStack input) {
        ExtraBotany.LATE_ADDITIONS.add((IAction)new AddShaped(output, input));
    }
    
    @ZenMethod
    public static void remove(final IItemStack output, @Optional final IItemStack input) {
        ExtraBotany.LATE_REMOVALS.add((IAction)new RemoveShaped(output, input));
    }
    
    public static class AddShaped extends BaseAction
    {
        private final IItemStack output;
        private final IItemStack input;
        
        public AddShaped(final IItemStack output, final IItemStack input) {
            super("Add Pedestal Recipe");
            this.output = output;
            this.input = input;
        }
        
        public void apply() {
            ExtraBotanyAPI.registerPedestalRecipe(InputHelper.toStack(this.output), InputHelper.toStack(this.input));
        }
        
        protected String getRecipeInfo() {
            return this.output.getDisplayName();
        }
    }
    
    public static class RemoveShaped extends BaseListRemoval<RecipePedestal>
    {
        private final IItemStack output;
        private final IItemStack input;
        
        protected RemoveShaped(final IItemStack output, final IItemStack input) {
            super("Remove Pedestal Recipe", (List)ExtraBotanyAPI.pedestalRecipes);
            this.output = output;
            this.input = input;
        }
        
        public void apply() {
            final LinkedList<RecipePedestal> recipes = new LinkedList<RecipePedestal>();
            for (final RecipePedestal entry : ExtraBotanyAPI.pedestalRecipes) {
                if (entry != null && entry.getOutput() != null && StackHelper.matches((IIngredient)this.output, InputHelper.toIItemStack(entry.getOutput()))) {
                    recipes.add(entry);
                }
            }
            if (!recipes.isEmpty()) {
                this.recipes.addAll(recipes);
                super.apply();
            }
            CraftTweakerAPI.getLogger().logInfo(super.describe());
        }
        
        protected String getRecipeInfo(final RecipePedestal arg0) {
            return this.output.getDisplayName();
        }
    }
}
