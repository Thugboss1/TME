// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.crafting;

import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import java.util.List;

public interface IJEIRecipe
{
    default boolean listInJEI() {
        return true;
    }
    
    List<ItemStack> getJEITotalItemInputs();
    
    List<ItemStack> getJEITotalItemOutputs();
    
    List<FluidStack> getJEITotalFluidInputs();
    
    List<FluidStack> getJEITotalFluidOutputs();
}
