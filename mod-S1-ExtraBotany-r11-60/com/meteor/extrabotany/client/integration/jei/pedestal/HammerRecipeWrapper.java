// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.integration.jei.pedestal;

import mezz.jei.api.ingredients.VanillaTypes;
import javax.annotation.Nonnull;
import mezz.jei.api.ingredients.IIngredients;
import com.google.common.collect.ImmutableList;
import com.meteor.extrabotany.common.crafting.recipe.RecipePedestal;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.recipe.IRecipeWrapper;

public class HammerRecipeWrapper implements IRecipeWrapper
{
    private final List<List<ItemStack>> input;
    private final ItemStack outputs;
    
    public HammerRecipeWrapper(final RecipePedestal recipe) {
        final ImmutableList.Builder<List<ItemStack>> builder = (ImmutableList.Builder<List<ItemStack>>)ImmutableList.builder();
        builder.add((Object)ImmutableList.of((Object)recipe.getInput()));
        this.input = (List<List<ItemStack>>)builder.build();
        this.outputs = recipe.getOutput();
    }
    
    public void getIngredients(@Nonnull final IIngredients ingredients) {
        ingredients.setInputLists(VanillaTypes.ITEM, (List)this.input);
        ingredients.setOutput(VanillaTypes.ITEM, (Object)this.outputs);
    }
}
