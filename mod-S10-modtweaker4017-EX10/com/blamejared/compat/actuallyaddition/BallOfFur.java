// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.actuallyaddition;

import java.util.Iterator;
import com.blamejared.mtlib.utils.BaseListRemoval;
import com.blamejared.mtlib.helpers.LogHelper;
import de.ellpeck.actuallyadditions.api.ActuallyAdditionsAPI;
import java.util.List;
import com.blamejared.mtlib.utils.BaseListAddition;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import java.util.Collections;
import de.ellpeck.actuallyadditions.api.recipe.BallOfFurReturn;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.ModTweaker;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.actuallyadditions.BallOfFur")
@ModOnly("actuallyadditions")
@ZenRegister
public class BallOfFur
{
    @ZenMethod
    public static void addReturn(final IItemStack output, final int chance) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(Collections.singletonList(new BallOfFurReturn(InputHelper.toStack(output), chance))));
    }
    
    @ZenMethod
    public static void removeReturn(final IItemStack output) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Remove(output));
    }
    
    private static class Add extends BaseListAddition<BallOfFurReturn>
    {
        protected Add(final List<BallOfFurReturn> recipes) {
            super("BallOfFur", ActuallyAdditionsAPI.BALL_OF_FUR_RETURN_ITEMS, (List)recipes);
        }
        
        protected String getRecipeInfo(final BallOfFurReturn recipe) {
            return LogHelper.getStackDescription((Object)recipe.returnItem);
        }
    }
    
    private static class Remove extends BaseListRemoval<BallOfFurReturn>
    {
        private IItemStack output;
        
        public Remove(final IItemStack output) {
            super("BallOfFur", ActuallyAdditionsAPI.BALL_OF_FUR_RETURN_ITEMS);
            this.output = output;
        }
        
        public void apply() {
            for (final BallOfFurReturn recipe : ActuallyAdditionsAPI.BALL_OF_FUR_RETURN_ITEMS) {
                if (this.output.matches(InputHelper.toIItemStack(recipe.returnItem))) {
                    this.recipes.add(recipe);
                }
            }
            super.apply();
        }
        
        protected String getRecipeInfo(final BallOfFurReturn recipe) {
            return LogHelper.getStackDescription((Object)recipe.returnItem);
        }
    }
}
