// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.crafttweaker.helpers;

import net.minecraftforge.fluids.FluidRegistry;
import mekanism.common.recipe.ingredients.IngredientMekIngredientWrapper;
import mekanism.common.recipe.ingredients.ItemStackMekIngredient;
import mekanism.common.recipe.ingredients.OredictMekIngredient;
import crafttweaker.api.oredict.IOreDictEntry;
import mekanism.common.recipe.ingredients.IMekanismIngredient;
import mekanism.common.recipe.outputs.PressurizedOutput;
import mekanism.common.recipe.outputs.ChemicalPairOutput;
import mekanism.common.recipe.outputs.ChanceOutput;
import mekanism.common.recipe.outputs.FluidOutput;
import mekanism.common.recipe.outputs.GasOutput;
import mekanism.common.recipe.outputs.ItemStackOutput;
import mekanism.common.recipe.outputs.MachineOutput;
import mekanism.common.recipe.inputs.IntegerInput;
import mekanism.common.recipe.inputs.InfusionInput;
import mekanism.common.recipe.inputs.PressurizedInput;
import mekanism.common.recipe.inputs.DoubleMachineInput;
import mekanism.common.recipe.inputs.ChemicalPairInput;
import mekanism.common.recipe.inputs.AdvancedMachineInput;
import mekanism.common.recipe.inputs.FluidInput;
import mekanism.common.recipe.inputs.GasInput;
import mekanism.common.recipe.inputs.ItemStackInput;
import mekanism.common.recipe.inputs.MachineInput;
import mekanism.common.integration.crafttweaker.util.IngredientWrapper;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.api.item.IItemStack;
import mekanism.common.integration.crafttweaker.gas.IGasStack;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import mekanism.api.gas.Gas;
import mekanism.common.integration.crafttweaker.gas.CraftTweakerGasStack;
import mekanism.api.gas.GasStack;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.item.ItemStack;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.item.IngredientAny;
import crafttweaker.api.item.IIngredient;

public class IngredientHelper
{
    private IngredientHelper() {
    }
    
    public static IIngredient optionalIngredient(final IIngredient ingredient) {
        return (IIngredient)((ingredient != null) ? ingredient : IngredientAny.INSTANCE);
    }
    
    public static boolean checkNotNull(final String name, final IIngredient... ingredients) {
        for (final IIngredient ingredient : ingredients) {
            if (ingredient == null) {
                CraftTweakerAPI.logError(String.format("Required parameters missing for %s Recipe.", name));
                return false;
            }
        }
        return true;
    }
    
    private static IIngredient getIngredient(final Object ingredient) {
        if (ingredient instanceof ItemStack) {
            return (IIngredient)CraftTweakerMC.getIItemStack((ItemStack)ingredient);
        }
        if (ingredient instanceof GasStack) {
            return (IIngredient)new CraftTweakerGasStack((GasStack)ingredient);
        }
        if (ingredient instanceof Gas) {
            return (IIngredient)new CraftTweakerGasStack(new GasStack((Gas)ingredient, 1));
        }
        if (ingredient instanceof FluidStack) {
            return (IIngredient)CraftTweakerMC.getILiquidStack((FluidStack)ingredient);
        }
        if (ingredient instanceof Fluid) {
            return (IIngredient)CraftTweakerMC.getILiquidStack(new FluidStack((Fluid)ingredient, 1));
        }
        return (IIngredient)IngredientAny.INSTANCE;
    }
    
    public static boolean matches(final IIngredient input, final IIngredient toMatch) {
        if (input instanceof IGasStack) {
            return GasHelper.matches(toMatch, (IGasStack)input);
        }
        if (input instanceof IItemStack) {
            return toMatch != null && toMatch.matches((IItemStack)input);
        }
        return input instanceof ILiquidStack && toMatch != null && toMatch.matches((ILiquidStack)input);
    }
    
    public static boolean matches(final Object input, final IIngredient toMatch) {
        return matches(getIngredient(input), toMatch);
    }
    
    public static <INPUT extends MachineInput<INPUT>> boolean matches(final INPUT in, final IngredientWrapper toMatch) {
        if (in instanceof ItemStackInput) {
            final ItemStackInput input = (ItemStackInput)in;
            return matches(input.ingredient, toMatch.getIngredient());
        }
        if (in instanceof GasInput) {
            final GasInput input2 = (GasInput)in;
            return matches(input2.ingredient, toMatch.getIngredient());
        }
        if (in instanceof FluidInput) {
            final FluidInput input3 = (FluidInput)in;
            return matches(input3.ingredient, toMatch.getIngredient());
        }
        if (in instanceof AdvancedMachineInput) {
            final AdvancedMachineInput input4 = (AdvancedMachineInput)in;
            return matches(input4.itemStack, toMatch.getLeft()) && matches(input4.gasType, toMatch.getRight());
        }
        if (in instanceof ChemicalPairInput) {
            final ChemicalPairInput input5 = (ChemicalPairInput)in;
            return matches(input5.leftGas, toMatch.getLeft()) && matches(input5.rightGas, toMatch.getRight());
        }
        if (in instanceof DoubleMachineInput) {
            final DoubleMachineInput input6 = (DoubleMachineInput)in;
            return matches(input6.itemStack, toMatch.getLeft()) && matches(input6.extraStack, toMatch.getRight());
        }
        if (in instanceof PressurizedInput) {
            final PressurizedInput input7 = (PressurizedInput)in;
            return matches(input7.getSolid(), toMatch.getLeft()) && matches(input7.getFluid(), toMatch.getMiddle()) && matches(input7.getGas(), toMatch.getRight());
        }
        if (in instanceof InfusionInput) {
            final InfusionInput input8 = (InfusionInput)in;
            return matches(input8.inputStack, toMatch.getIngredient()) && (toMatch.getInfuseType().isEmpty() || toMatch.getInfuseType().equalsIgnoreCase(input8.infuse.getType().name));
        }
        if (in instanceof IntegerInput) {
            final IntegerInput input9 = (IntegerInput)in;
            return input9.ingredient == toMatch.getAmount();
        }
        return false;
    }
    
    public static <OUTPUT extends MachineOutput<OUTPUT>> boolean matches(final OUTPUT out, final IngredientWrapper toMatch) {
        if (out instanceof ItemStackOutput) {
            final ItemStackOutput output = (ItemStackOutput)out;
            return matches(output.output, toMatch.getIngredient());
        }
        if (out instanceof GasOutput) {
            final GasOutput output2 = (GasOutput)out;
            return matches(output2.output, toMatch.getIngredient());
        }
        if (out instanceof FluidOutput) {
            final FluidOutput output3 = (FluidOutput)out;
            return matches(output3.output, toMatch.getIngredient());
        }
        if (out instanceof ChanceOutput) {
            final ChanceOutput output4 = (ChanceOutput)out;
            return matches(output4.primaryOutput, toMatch.getLeft()) && matches(output4.secondaryOutput, toMatch.getRight());
        }
        if (out instanceof ChemicalPairOutput) {
            final ChemicalPairOutput output5 = (ChemicalPairOutput)out;
            return matches(output5.leftGas, toMatch.getLeft()) && matches(output5.rightGas, toMatch.getRight());
        }
        if (out instanceof PressurizedOutput) {
            final PressurizedOutput output6 = (PressurizedOutput)out;
            return matches(output6.getItemOutput(), toMatch.getLeft()) && matches(output6.getGasOutput(), toMatch.getRight());
        }
        return false;
    }
    
    public static IMekanismIngredient<ItemStack> getMekanismIngredient(final IIngredient ingredient) {
        if (ingredient instanceof IOreDictEntry) {
            return new OredictMekIngredient(((IOreDictEntry)ingredient).getName());
        }
        if (ingredient instanceof IItemStack) {
            return new ItemStackMekIngredient(CraftTweakerMC.getItemStack(ingredient));
        }
        return new IngredientMekIngredientWrapper(CraftTweakerMC.getIngredient(ingredient));
    }
    
    public static FluidStack toFluid(final ILiquidStack fluid) {
        return (fluid == null) ? null : FluidRegistry.getFluidStack(fluid.getName(), fluid.getAmount());
    }
}
