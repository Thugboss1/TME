// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.crafttweaker.helpers;

import crafttweaker.mc1120.item.MCItemStack;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import mekanism.api.gas.Gas;
import mekanism.api.gas.GasStack;
import mekanism.common.recipe.outputs.MachineOutput;
import mekanism.common.recipe.outputs.PressurizedOutput;
import mekanism.common.recipe.outputs.ChanceOutput;
import mekanism.common.recipe.outputs.ChemicalPairOutput;
import mekanism.common.recipe.outputs.FluidOutput;
import mekanism.common.recipe.outputs.GasOutput;
import mekanism.common.recipe.outputs.ItemStackOutput;
import mekanism.common.recipe.machines.MachineRecipe;
import mekanism.common.recipe.inputs.MachineInput;
import java.util.Map;

public class RecipeInfoHelper
{
    private RecipeInfoHelper() {
    }
    
    public static String getRecipeInfo(final Map.Entry<? extends MachineInput, ? extends MachineRecipe> recipe) {
        final MachineOutput output = ((MachineRecipe)recipe.getValue()).recipeOutput;
        if (output instanceof ItemStackOutput) {
            return getItemName(((ItemStackOutput)output).output);
        }
        if (output instanceof GasOutput) {
            return getGasName(((GasOutput)output).output);
        }
        if (output instanceof FluidOutput) {
            return getFluidName(((FluidOutput)output).output);
        }
        if (output instanceof ChemicalPairOutput) {
            final ChemicalPairOutput out = (ChemicalPairOutput)output;
            return "[" + getGasName(out.leftGas) + ", " + getGasName(out.rightGas) + "]";
        }
        if (output instanceof ChanceOutput) {
            return getItemName(((ChanceOutput)output).primaryOutput);
        }
        if (output instanceof PressurizedOutput) {
            final PressurizedOutput out2 = (PressurizedOutput)output;
            return "[" + getItemName(out2.getItemOutput()) + ", " + getGasName(out2.getGasOutput()) + "]";
        }
        return null;
    }
    
    public static String getGasName(final GasStack stack) {
        return (stack.amount > 1) ? String.format("<gas:%s> * %s", stack.getGas().getName(), stack.amount) : getGasName(stack.getGas());
    }
    
    public static String getGasName(final Gas gas) {
        return String.format("<gas:%s>", gas.getName());
    }
    
    public static String getFluidName(final FluidStack stack) {
        return (stack.amount > 1) ? String.format("<liquid:%s> * %s", stack.getFluid().getName(), stack.amount) : getFluidName(stack.getFluid());
    }
    
    public static String getFluidName(final Fluid fluid) {
        return String.format("<liquid:%s>", fluid.getName());
    }
    
    public static String getItemName(final ItemStack stack) {
        if (stack == null || stack.func_190926_b()) {
            return "nothing";
        }
        return new MCItemStack(stack).toString();
    }
}
