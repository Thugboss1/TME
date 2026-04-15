// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.compatibility;

import net.minecraftforge.oredict.OreDictionary;
import com.rwtema.extrautils2.api.recipes.ICustomRecipeMatching;
import javax.annotation.Nonnull;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import com.rwtema.extrautils2.crafting.IItemMatcher;

public class XUShapelessRecipe extends ShapelessOreCompat implements IItemMatcher, RecipeCompat
{
    public XUShapelessRecipe(final ResourceLocation location, final Block result, final Object... recipe) {
        this(location, new ItemStack(result), recipe);
    }
    
    public XUShapelessRecipe(final ResourceLocation location, final Item result, final Object... recipe) {
        this(location, new ItemStack(result), recipe);
    }
    
    public XUShapelessRecipe(final ResourceLocation location, final ItemStack result, final Object... recipe) {
        super(location, result, CraftingHelper112.getShapedIngredientRecipes(recipe));
    }
    
    @Override
    public boolean itemsMatch(final ItemStack slot, @Nonnull final ItemStack target) {
        final Item item = target.func_77973_b();
        if (item instanceof ICustomRecipeMatching) {
            return ((ICustomRecipeMatching)item).itemsMatch(slot, target);
        }
        return OreDictionary.itemMatches(target, slot, false);
    }
}
