// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.machines.infuser;

import java.util.HashMap;
import java.util.Iterator;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.Fluid;
import java.util.Map;

public class InfuserRecipes
{
    private static final Map<Fluid, FluidStack> RECIPES;
    
    @Nullable
    public static FluidStack getOutput(final FluidStack fluid, final ItemStack stack) {
        return InfuserRecipes.RECIPES.get(fluid.getFluid());
    }
    
    public static boolean isValidInputLiquid(final FluidStack fluid) {
        return InfuserRecipes.RECIPES.containsKey(fluid.getFluid());
    }
    
    public static boolean isValidOutputLiquid(final FluidStack fluid) {
        for (final Map.Entry<Fluid, FluidStack> entry : InfuserRecipes.RECIPES.entrySet()) {
            if (entry.getValue().isFluidEqual(fluid)) {
                return true;
            }
        }
        return false;
    }
    
    public static void addRecipe(final FluidStack input, final FluidStack output) {
        InfuserRecipes.RECIPES.put(input.getFluid(), output);
    }
    
    static {
        RECIPES = new HashMap<Fluid, FluidStack>();
    }
}
