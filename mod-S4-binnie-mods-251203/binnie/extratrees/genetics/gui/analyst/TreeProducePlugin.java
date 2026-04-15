// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.genetics.gui.analyst;

import binnie.extratrees.machines.distillery.recipes.DistilleryRecipeManager;
import binnie.extratrees.machines.brewery.recipes.BreweryRecipeManager;
import binnie.extratrees.machines.fruitpress.recipes.FruitPressRecipeManager;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import binnie.genetics.api.analyst.IProducePlugin;

public class TreeProducePlugin implements IProducePlugin
{
    @Override
    public void getFluids(final ItemStack inputStack, final NonNullList<FluidStack> outputFluids) {
        final FluidStack output = FruitPressRecipeManager.getOutput(inputStack);
        if (output != null) {
            outputFluids.add((Object)output);
        }
    }
    
    @Override
    public void getFluids(final FluidStack inputFluid, final NonNullList<FluidStack> outputFluids) {
        BreweryRecipeManager.getOutput(inputFluid, outputFluids);
        for (int level = 0; level < 3; ++level) {
            final FluidStack output = DistilleryRecipeManager.getOutput(inputFluid, level);
            if (output != null) {
                outputFluids.add((Object)output);
            }
        }
    }
    
    @Override
    public void getItems(final ItemStack inputStack, final NonNullList<ItemStack> outputItems) {
    }
}
