// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.betterwithmods.base.bulkrecipes;

import crafttweaker.api.item.IItemStack;
import crafttweaker.api.item.IIngredient;
import stanhebben.zenscript.annotations.ZenMethod;
import java.util.List;
import betterwithmods.common.registry.bulk.manager.CraftingManagerBulk;
import java.util.function.Supplier;
import betterwithmods.common.registry.bulk.recipes.CookingPotRecipe;

public class CookingPotBuilder extends BulkRecipeBuilder<CookingPotRecipe>
{
    public static final int UNSTOKED = 1;
    public static final int STOKED = 2;
    private int heat;
    private boolean ignoreHeat;
    
    public CookingPotBuilder(final Supplier<CraftingManagerBulk<CookingPotRecipe>> registry, final String name) {
        super(registry, name);
        this.heat = 1;
        this.ignoreHeat = false;
    }
    
    @ZenMethod
    @Override
    public void build() {
        this.addRecipe(new CookingPotRecipe((List)this.inputs, (List)this.outputs, this.heat).setPriority(this.priority).setIgnoreHeat(this.ignoreHeat));
    }
    
    @ZenMethod
    public CookingPotBuilder setHeat(final int heat) {
        this.heat = heat;
        return this;
    }
    
    @ZenMethod
    public CookingPotBuilder setIgnoreHeat(final boolean ignoreHeat) {
        this.ignoreHeat = ignoreHeat;
        return this;
    }
    
    @ZenMethod
    public CookingPotBuilder setPriority(final int priority) {
        this.priority = priority;
        return this;
    }
    
    @ZenMethod
    public CookingPotBuilder buildRecipe(final IIngredient[] inputs, final IItemStack[] outputs) {
        this._buildRecipe(inputs, outputs);
        return this;
    }
}
