// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.betterwithmods.base.bulkrecipes;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import net.minecraft.item.ItemStack;
import java.util.List;
import com.google.common.collect.Lists;
import betterwithmods.common.registry.bulk.manager.CraftingManagerBulk;
import java.util.function.Supplier;
import com.blamejared.mtlib.utils.BaseListAddition;
import betterwithmods.common.registry.bulk.recipes.BulkRecipe;

public class BulkRecipeAdd<T extends BulkRecipe> extends BaseListAddition<T>
{
    public BulkRecipeAdd(final String name, final Supplier<CraftingManagerBulk<T>> recipes, final T recipe) {
        super(name, recipes.get().getRecipes(), (List)Lists.newArrayList((Object[])new BulkRecipe[] { recipe }));
    }
    
    protected String getRecipeInfo(final T recipe) {
        return (String)recipe.getOutputs().stream().map(ItemStack::func_82833_r).collect(Collectors.joining(","));
    }
}
