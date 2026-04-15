// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.core.recipe;

import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.oredict.ShapedOreRecipe;

public class FallbackShapedOreRecipe extends ShapedOreRecipe
{
    public FallbackShapedOreRecipe(final ResourceLocation group, final Block result, final Object... recipe) {
        super(group, result, recipe);
    }
    
    public FallbackShapedOreRecipe(final ResourceLocation group, final Item result, final Object... recipe) {
        super(group, result, recipe);
    }
    
    public FallbackShapedOreRecipe(final ResourceLocation group, final ItemStack result, final Object... recipe) {
        super(group, result, recipe);
    }
}
