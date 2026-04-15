// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.recipes;

import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fluids.FluidStack;

public interface IFabricatorRecipe extends IForestryRecipe
{
    FluidStack getLiquid();
    
    NonNullList<NonNullList<ItemStack>> getIngredients();
    
    NonNullList<String> getOreDicts();
    
    int getWidth();
    
    int getHeight();
    
    ItemStack getPlan();
    
    ItemStack getRecipeOutput();
}
