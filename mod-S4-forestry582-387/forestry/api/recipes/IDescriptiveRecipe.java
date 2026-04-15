// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.recipes;

import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

public interface IDescriptiveRecipe
{
    int getWidth();
    
    int getHeight();
    
    NonNullList<NonNullList<ItemStack>> getRawIngredients();
    
    NonNullList<String> getOreDicts();
    
    ItemStack getOutput();
}
