// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.api.recipes;

import java.util.List;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import binnie.core.api.IBinnieRecipe;

public interface IBreweryRecipe extends IBinnieRecipe
{
    @Nullable
    FluidStack getOutput(final IBreweryCrafting p0);
    
    FluidStack getInput();
    
    FluidStack getOutput();
    
    boolean isIngredient(final ItemStack p0);
    
    List<ItemStack> getIngredients();
    
    boolean isGrain(final ItemStack p0);
    
    List<ItemStack> getGrains();
    
    ItemStack getYeast();
}
