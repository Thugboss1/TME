// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.api.recipes;

import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;

public interface IBreweryCrafting
{
    @Nullable
    FluidStack getInputFluid();
    
    @Nullable
    ItemStack[] getInputGrains();
    
    ItemStack getIngredient();
    
    ItemStack getYeast();
    
    boolean hasInputGrainsEmpty();
}
