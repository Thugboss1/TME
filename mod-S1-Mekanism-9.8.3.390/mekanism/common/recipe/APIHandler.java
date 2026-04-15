// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe;

import net.minecraftforge.fluids.FluidStack;
import mekanism.api.gas.Gas;
import mekanism.api.gas.GasStack;
import mekanism.api.infuse.InfuseType;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import com.google.common.base.Preconditions;
import net.minecraftforge.fml.common.LoaderState;
import net.minecraftforge.fml.common.Loader;
import mekanism.api.MekanismRecipeHelper;

public class APIHandler implements MekanismRecipeHelper
{
    private static void checkPhase() {
        Preconditions.checkState(Loader.instance().getLoaderState().ordinal() < LoaderState.POSTINITIALIZATION.ordinal(), (Object)"Recipes should be registered before PostInit. Try net.minecraftforge.event.RegistryEvent.Register<IRecipe>");
    }
    
    @Override
    public void addEnrichmentChamberRecipe(final ItemStack input, final ItemStack output) {
        checkPhase();
        RecipeHandler.addEnrichmentChamberRecipe(input, output);
    }
    
    @Override
    public void addOsmiumCompressorRecipe(final ItemStack input, final ItemStack output) {
        checkPhase();
        RecipeHandler.addOsmiumCompressorRecipe(input, output);
    }
    
    @Deprecated
    @Override
    public void addCombinerRecipe(final ItemStack input, final ItemStack output) {
        this.addCombinerRecipe(input, new ItemStack(Blocks.field_150347_e), output);
    }
    
    @Override
    public void addCombinerRecipe(final ItemStack input, final ItemStack extra, final ItemStack output) {
        checkPhase();
        RecipeHandler.addCombinerRecipe(input, extra, output);
    }
    
    @Override
    public void addCrusherRecipe(final ItemStack input, final ItemStack output) {
        checkPhase();
        RecipeHandler.addCrusherRecipe(input, output);
    }
    
    @Override
    public void addPurificationChamberRecipe(final ItemStack input, final ItemStack output) {
        checkPhase();
        RecipeHandler.addPurificationChamberRecipe(input, output);
    }
    
    @Override
    public void addMetallurgicInfuserRecipe(final InfuseType infuse, final int amount, final ItemStack input, final ItemStack output) {
        checkPhase();
        RecipeHandler.addMetallurgicInfuserRecipe(infuse, amount, input, output);
    }
    
    @Override
    public void addChemicalInfuserRecipe(final GasStack leftInput, final GasStack rightInput, final GasStack output) {
        checkPhase();
        RecipeHandler.addChemicalInfuserRecipe(leftInput, rightInput, output);
    }
    
    @Override
    public void addChemicalOxidizerRecipe(final ItemStack input, final GasStack output) {
        checkPhase();
        RecipeHandler.addChemicalOxidizerRecipe(input, output);
    }
    
    @Override
    public void addChemicalInjectionChamberRecipe(final ItemStack input, final Gas gas, final ItemStack output) {
        checkPhase();
        RecipeHandler.addChemicalInjectionChamberRecipe(input, gas, output);
    }
    
    @Override
    public void addElectrolyticSeparatorRecipe(final FluidStack fluid, final double energy, final GasStack leftOutput, final GasStack rightOutput) {
        checkPhase();
        RecipeHandler.addElectrolyticSeparatorRecipe(fluid, energy, leftOutput, rightOutput);
    }
    
    @Override
    public void addPrecisionSawmillRecipe(final ItemStack input, final ItemStack primaryOutput, final ItemStack secondaryOutput, final double chance) {
        checkPhase();
        RecipeHandler.addPrecisionSawmillRecipe(input, primaryOutput, secondaryOutput, chance);
    }
    
    @Override
    public void addPrecisionSawmillRecipe(final ItemStack input, final ItemStack primaryOutput) {
        checkPhase();
        RecipeHandler.addPrecisionSawmillRecipe(input, primaryOutput);
    }
    
    @Override
    public void addChemicalDissolutionChamberRecipe(final ItemStack input, final GasStack output) {
        checkPhase();
        RecipeHandler.addChemicalDissolutionChamberRecipe(input, output);
    }
    
    @Override
    public void addChemicalWasherRecipe(final GasStack input, final GasStack output) {
        checkPhase();
        RecipeHandler.addChemicalWasherRecipe(input, output);
    }
    
    @Override
    public void addChemicalCrystallizerRecipe(final GasStack input, final ItemStack output) {
        checkPhase();
        RecipeHandler.addChemicalCrystallizerRecipe(input, output);
    }
    
    @Override
    public void addPRCRecipe(final ItemStack inputSolid, final FluidStack inputFluid, final GasStack inputGas, final ItemStack outputSolid, final GasStack outputGas, final double extraEnergy, final int ticks) {
        checkPhase();
        RecipeHandler.addPRCRecipe(inputSolid, inputFluid, inputGas, outputSolid, outputGas, extraEnergy, ticks);
    }
    
    @Override
    public void addThermalEvaporationRecipe(final FluidStack inputFluid, final FluidStack outputFluid) {
        checkPhase();
        RecipeHandler.addThermalEvaporationRecipe(inputFluid, outputFluid);
    }
    
    @Override
    public void addSolarNeutronRecipe(final GasStack inputGas, final GasStack outputGas) {
        checkPhase();
        RecipeHandler.addSolarNeutronRecipe(inputGas, outputGas);
    }
}
