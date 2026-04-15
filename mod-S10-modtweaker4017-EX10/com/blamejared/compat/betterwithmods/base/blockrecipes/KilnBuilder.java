// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.betterwithmods.base.blockrecipes;

import java.util.List;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.item.IIngredient;
import stanhebben.zenscript.annotations.ZenMethod;
import betterwithmods.common.registry.block.managers.CraftingManagerBlock;
import java.util.function.Supplier;
import betterwithmods.common.registry.block.recipe.KilnRecipe;

public class KilnBuilder extends BlockRecipeBuilder<KilnRecipe>
{
    private int heat;
    private boolean ignoreHeat;
    
    public KilnBuilder(final Supplier<CraftingManagerBlock<KilnRecipe>> registry, final String name) {
        super(registry, name);
        this.heat = 2;
    }
    
    @ZenMethod
    public KilnBuilder setHeat(final int heat) {
        this.heat = heat;
        return this;
    }
    
    @ZenMethod
    public KilnBuilder setIgnoreHeat(final boolean ignoreHeat) {
        this.ignoreHeat = ignoreHeat;
        return this;
    }
    
    @ZenMethod
    public KilnBuilder buildRecipe(final IIngredient input, final IItemStack[] outputs) {
        this._buildRecipe(input, outputs);
        return this;
    }
    
    @Override
    public void build() {
        this.addRecipe(new KilnRecipe(this.input, (List)this.outputs, this.heat).setIgnoreHeat(this.ignoreHeat));
    }
}
