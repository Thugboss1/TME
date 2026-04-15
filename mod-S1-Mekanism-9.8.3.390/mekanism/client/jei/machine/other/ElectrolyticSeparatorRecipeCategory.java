// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.jei.machine.other;

import mekanism.common.recipe.machines.MachineRecipe;
import mezz.jei.api.recipe.IRecipeWrapper;
import mekanism.api.gas.GasStack;
import mezz.jei.api.gui.IGuiIngredientGroup;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import mekanism.common.recipe.outputs.ChemicalPairOutput;
import mezz.jei.api.recipe.IIngredientType;
import mekanism.client.jei.MekanismJEI;
import mezz.jei.api.ingredients.VanillaTypes;
import java.util.List;
import mekanism.common.recipe.inputs.FluidInput;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import mekanism.client.gui.element.GuiSlot;
import mekanism.client.gui.element.GuiPowerBar;
import mekanism.client.gui.element.gauge.GuiGasGauge;
import mekanism.client.gui.IGuiWrapper;
import mekanism.client.gui.element.gauge.GuiFluidGauge;
import mekanism.client.gui.element.gauge.GuiGauge;
import mekanism.client.gui.element.GuiProgress;
import mekanism.common.recipe.RecipeHandler;
import mezz.jei.api.IGuiHelper;
import mekanism.client.jei.BaseRecipeCategory;
import mekanism.common.recipe.machines.SeparatorRecipe;

public class ElectrolyticSeparatorRecipeCategory<WRAPPER extends ElectrolyticSeparatorRecipeWrapper<SeparatorRecipe>> extends BaseRecipeCategory<WRAPPER>
{
    public ElectrolyticSeparatorRecipeCategory(final IGuiHelper helper) {
        super(helper, "mekanism:gui/GuiElectrolyticSeparator.png", RecipeHandler.Recipe.ELECTROLYTIC_SEPARATOR.getJEICategory(), "tile.MachineBlock2.ElectrolyticSeparator.name", GuiProgress.ProgressBar.BI, 4, 9, 167, 62);
    }
    
    @Override
    protected void addGuiElements() {
        this.guiElements.add(GuiFluidGauge.getDummy(GuiGauge.Type.STANDARD, this, this.guiLocation, 5, 10));
        this.guiElements.add(GuiGasGauge.getDummy(GuiGauge.Type.SMALL, this, this.guiLocation, 58, 18));
        this.guiElements.add(GuiGasGauge.getDummy(GuiGauge.Type.SMALL, this, this.guiLocation, 100, 18));
        this.guiElements.add(new GuiPowerBar(this, new GuiPowerBar.IPowerInfoHandler() {
            @Override
            public double getLevel() {
                return 1.0;
            }
        }, this.guiLocation, 164, 15));
        this.guiElements.add(new GuiSlot(GuiSlot.SlotType.NORMAL, this, this.guiLocation, 25, 34));
        this.guiElements.add(new GuiSlot(GuiSlot.SlotType.NORMAL, this, this.guiLocation, 58, 51));
        this.guiElements.add(new GuiSlot(GuiSlot.SlotType.NORMAL, this, this.guiLocation, 100, 51));
        this.guiElements.add(new GuiSlot(GuiSlot.SlotType.NORMAL, this, this.guiLocation, 142, 34).with(GuiSlot.SlotOverlay.POWER));
        this.guiElements.add(new GuiProgress(new GuiProgress.IProgressInfoHandler() {
            @Override
            public double getProgress() {
                return 1.0;
            }
        }, this.progressBar, this, this.guiLocation, 78, 29));
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final WRAPPER recipeWrapper, final IIngredients ingredients) {
        final SeparatorRecipe tempRecipe = recipeWrapper.getRecipe();
        final IGuiFluidStackGroup fluidStacks = recipeLayout.getFluidStacks();
        fluidStacks.init(0, true, 2, 2, 16, 58, ((MachineRecipe<FluidInput, OUTPUT, RECIPE>)tempRecipe).getInput().ingredient.amount, false, this.fluidOverlayLarge);
        fluidStacks.set(0, (List)ingredients.getInputs(VanillaTypes.FLUID).get(0));
        final IGuiIngredientGroup<GasStack> gasStacks = (IGuiIngredientGroup<GasStack>)recipeLayout.getIngredientsGroup((IIngredientType)MekanismJEI.TYPE_GAS);
        this.initGas(gasStacks, 0, false, 59 - this.xOffset, 19 - this.yOffset, 16, 28, ((ChemicalPairOutput)tempRecipe.recipeOutput).leftGas, true);
        this.initGas(gasStacks, 1, false, 101 - this.xOffset, 19 - this.yOffset, 16, 28, ((ChemicalPairOutput)tempRecipe.recipeOutput).rightGas, true);
    }
}
