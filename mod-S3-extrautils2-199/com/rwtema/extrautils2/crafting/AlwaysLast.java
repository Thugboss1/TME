// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.crafting;

import com.rwtema.extrautils2.compatibility.XUShapedRecipe;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import com.rwtema.extrautils2.compatibility.XUShapelessRecipe;

public class AlwaysLast
{
    public static class XUShapelessRecipeAlwaysLast extends XUShapelessRecipe
    {
        public XUShapelessRecipeAlwaysLast(final ResourceLocation location, final Block result, final Object... recipe) {
            super(location, result, recipe);
        }
        
        public XUShapelessRecipeAlwaysLast(final ResourceLocation location, final Item result, final Object... recipe) {
            super(location, result, recipe);
        }
        
        public XUShapelessRecipeAlwaysLast(final ResourceLocation location, final ItemStack result, final Object... recipe) {
            super(location, result, recipe);
        }
    }
    
    public static class XUShapedRecipeAlwaysLast extends XUShapedRecipe
    {
        public XUShapedRecipeAlwaysLast(final ResourceLocation location, final Block result, final Object... recipe) {
            super(location, result, recipe);
        }
        
        public XUShapedRecipeAlwaysLast(final ResourceLocation location, final Item result, final Object... recipe) {
            super(location, result, recipe);
        }
        
        public XUShapedRecipeAlwaysLast(final ResourceLocation location, final ItemStack result, final Object... recipe) {
            super(location, result, recipe);
        }
    }
}
