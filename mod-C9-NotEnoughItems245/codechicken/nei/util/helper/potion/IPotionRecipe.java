// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.util.helper.potion;

import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.ItemStack;

public interface IPotionRecipe
{
    ItemStack getRecipeOutput();
    
    ItemStack getRecipeInput();
    
    Ingredient getRecipeIngredient();
}
