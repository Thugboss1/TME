// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.mtlib.utils;

import com.blamejared.mtlib.helpers.LogHelper;
import java.util.List;
import net.minecraft.item.crafting.IRecipe;

public abstract class BaseCraftingAddition extends BaseListAddition<IRecipe>
{
    protected BaseCraftingAddition(final String name, final List<IRecipe> list) {
        super(name, list);
    }
    
    protected BaseCraftingAddition(final String name, final List<IRecipe> list, final List<IRecipe> recipes) {
        super(name, list, recipes);
    }
    
    @Override
    protected String getRecipeInfo(final IRecipe recipe) {
        return LogHelper.getStackDescription(recipe.func_77571_b());
    }
}
