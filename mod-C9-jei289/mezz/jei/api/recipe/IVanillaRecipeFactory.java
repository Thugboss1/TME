// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.recipe;

import java.util.List;
import net.minecraft.item.ItemStack;

public interface IVanillaRecipeFactory
{
    IRecipeWrapper createAnvilRecipe(final ItemStack p0, final List<ItemStack> p1, final List<ItemStack> p2);
    
    IRecipeWrapper createAnvilRecipe(final List<ItemStack> p0, final List<ItemStack> p1, final List<ItemStack> p2);
    
    IRecipeWrapper createSmeltingRecipe(final List<ItemStack> p0, final ItemStack p1);
    
    IRecipeWrapper createBrewingRecipe(final List<ItemStack> p0, final ItemStack p1, final ItemStack p2);
}
