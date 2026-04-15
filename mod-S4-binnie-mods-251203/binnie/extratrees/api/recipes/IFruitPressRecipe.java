// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.api.recipes;

import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import binnie.core.api.IBinnieRecipe;

public interface IFruitPressRecipe extends IBinnieRecipe
{
    ItemStack getInput();
    
    FluidStack getOutput();
}
