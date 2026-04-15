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
import betterwithmods.common.registry.bulk.recipes.MillRecipe;

public class MillBuilder extends BulkRecipeBuilder<MillRecipe>
{
    private String sound;
    
    public MillBuilder(final Supplier<CraftingManagerBulk<MillRecipe>> registry, final String name) {
        super(registry, name);
    }
    
    @ZenMethod
    @Override
    public void build() {
        this.addRecipe(new MillRecipe((List)this.inputs, (List)this.outputs).setSound(this.sound).setPriority(this.priority));
    }
    
    @ZenMethod
    public MillBuilder setPriority(final int priority) {
        this.priority = priority;
        return this;
    }
    
    @ZenMethod
    public MillBuilder setGrindType(final String sound) {
        this.sound = sound;
        return this;
    }
    
    @ZenMethod
    public MillBuilder buildRecipe(final IIngredient[] inputs, final IItemStack[] outputs) {
        this._buildRecipe(inputs, outputs);
        return this;
    }
}
