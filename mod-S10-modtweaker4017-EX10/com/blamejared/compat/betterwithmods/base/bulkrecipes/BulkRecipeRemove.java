// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.betterwithmods.base.bulkrecipes;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import com.blamejared.mtlib.helpers.LogHelper;
import com.google.common.collect.Lists;
import com.blamejared.mtlib.helpers.InputHelper;
import crafttweaker.api.item.IItemStack;
import java.util.function.Supplier;
import betterwithmods.common.registry.bulk.manager.CraftingManagerBulk;
import net.minecraft.item.ItemStack;
import java.util.List;
import com.blamejared.mtlib.utils.BaseAction;
import betterwithmods.common.registry.bulk.recipes.BulkRecipe;

public class BulkRecipeRemove<T extends BulkRecipe> extends BaseAction
{
    private final List<ItemStack> outputs;
    private CraftingManagerBulk<T> manager;
    
    public BulkRecipeRemove(final String name, final Supplier<CraftingManagerBulk<T>> manager, final IItemStack[] outputs) {
        this(name, manager.get(), Lists.newArrayList((Object[])InputHelper.toStacks(outputs)));
    }
    
    private BulkRecipeRemove(final String name, final CraftingManagerBulk<T> manager, final List<ItemStack> outputs) {
        super(name);
        this.manager = manager;
        this.outputs = outputs;
    }
    
    public void apply() {
        if (!this.manager.remove((List)this.outputs)) {
            LogHelper.logWarning(String.format("No recipes were removed for output %s", this.getRecipeInfo()));
        }
        else {
            LogHelper.logInfo(String.format("Successfully removed all recipes for %s", this.getRecipeInfo()));
        }
    }
    
    protected String getRecipeInfo() {
        return String.format("%s - %s", this.name, this.outputs.stream().map((Function<? super Object, ?>)ItemStack::func_82833_r).collect((Collector<? super Object, ?, String>)Collectors.joining(",")));
    }
}
