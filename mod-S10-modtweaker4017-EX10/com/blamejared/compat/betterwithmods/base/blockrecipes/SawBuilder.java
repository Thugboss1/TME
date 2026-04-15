// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.betterwithmods.base.blockrecipes;

import java.util.List;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.item.IIngredient;
import betterwithmods.common.registry.block.managers.CraftingManagerBlock;
import java.util.function.Supplier;
import betterwithmods.common.registry.block.recipe.SawRecipe;

public class SawBuilder extends BlockRecipeBuilder<SawRecipe>
{
    public SawBuilder(final Supplier<CraftingManagerBlock<SawRecipe>> registry, final String name) {
        super(registry, name);
    }
    
    @ZenMethod
    public SawBuilder buildRecipe(final IIngredient input, final IItemStack[] outputs) {
        this._buildRecipe(input, outputs);
        return this;
    }
    
    @Override
    public void build() {
        this.addRecipe(new SawRecipe(this.input, (List)this.outputs));
    }
    
    @ZenMethod
    @Override
    public void removeAll() {
        super.removeAll();
    }
}
