// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.integration.crafttweaker;

import com.blamejared.mtlib.helpers.LogHelper;
import vazkii.botania.api.BotaniaAPI;
import com.blamejared.mtlib.utils.BaseListAddition;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import com.meteor.extrabotany.ExtraBotany;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import vazkii.botania.api.recipe.RecipeManaInfusion;
import com.blamejared.mtlib.helpers.InputHelper;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.extrabotany.ManaInfusion")
@ModOnly("extrabotany")
@ZenRegister
public class ManaInfusion
{
    protected static final String name = "ExtraBotany Mana Infusion";
    
    @ZenMethod
    public static void addDimension(final IItemStack output, final IIngredient input, final int mana) {
        final RecipeManaInfusion recipe = new RecipeManaInfusion(InputHelper.toStack(output), InputHelper.toObject(input), mana);
        recipe.setCatalyst(ExtraBotanyAPI.dimensionState);
        ExtraBotany.LATE_ADDITIONS.add((IAction)new Add(recipe));
    }
    
    private static class Add extends BaseListAddition<RecipeManaInfusion>
    {
        public Add(final RecipeManaInfusion recipe) {
            super("ExtraBotany Mana Infusion", BotaniaAPI.manaInfusionRecipes);
            this.recipes.add(recipe);
        }
        
        public String getRecipeInfo(final RecipeManaInfusion recipe) {
            return LogHelper.getStackDescription((Object)recipe.getOutput());
        }
    }
}
