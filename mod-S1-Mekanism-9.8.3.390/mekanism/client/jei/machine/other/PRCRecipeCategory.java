// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.jei.machine.other;

import mekanism.common.recipe.machines.MachineRecipe;
import mezz.jei.api.gui.ITickTimer;
import mezz.jei.api.recipe.IRecipeWrapper;
import mekanism.api.gas.GasStack;
import mezz.jei.api.gui.IGuiIngredientGroup;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.recipe.IIngredientType;
import mekanism.client.jei.MekanismJEI;
import mekanism.common.recipe.outputs.PressurizedOutput;
import mekanism.common.recipe.inputs.PressurizedInput;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import mekanism.client.gui.element.GuiPowerBar;
import mekanism.client.gui.element.gauge.GuiGasGauge;
import mekanism.client.gui.element.gauge.GuiFluidGauge;
import mekanism.client.gui.element.gauge.GuiGauge;
import mekanism.client.gui.IGuiWrapper;
import mekanism.client.gui.element.GuiSlot;
import mekanism.client.gui.element.GuiProgress;
import mekanism.common.recipe.RecipeHandler;
import mezz.jei.api.IGuiHelper;
import mekanism.client.jei.BaseRecipeCategory;
import mekanism.common.recipe.machines.PressurizedRecipe;

public class PRCRecipeCategory<WRAPPER extends PRCRecipeWrapper<PressurizedRecipe>> extends BaseRecipeCategory<WRAPPER>
{
    public PRCRecipeCategory(final IGuiHelper helper) {
        super(helper, "mekanism:gui/nei/GuiPRC.png", RecipeHandler.Recipe.PRESSURIZED_REACTION_CHAMBER.getJEICategory(), "tile.MachineBlock2.PressurizedReactionChamber.short.name", GuiProgress.ProgressBar.MEDIUM, 3, 11, 170, 68);
    }
    
    @Override
    protected void addGuiElements() {
        this.guiElements.add(new GuiSlot(GuiSlot.SlotType.INPUT, this, this.guiLocation, 53, 34));
        this.guiElements.add(new GuiSlot(GuiSlot.SlotType.POWER, this, this.guiLocation, 140, 18).with(GuiSlot.SlotOverlay.POWER));
        this.guiElements.add(new GuiSlot(GuiSlot.SlotType.OUTPUT, this, this.guiLocation, 115, 34));
        this.guiElements.add(GuiFluidGauge.getDummy(GuiGauge.Type.STANDARD_YELLOW, this, this.guiLocation, 5, 10));
        this.guiElements.add(GuiGasGauge.getDummy(GuiGauge.Type.STANDARD_RED, this, this.guiLocation, 28, 10));
        this.guiElements.add(GuiGasGauge.getDummy(GuiGauge.Type.SMALL_BLUE, this, this.guiLocation, 140, 40));
        this.guiElements.add(new GuiPowerBar(this, new GuiPowerBar.IPowerInfoHandler() {
            @Override
            public double getLevel() {
                return 1.0;
            }
        }, this.guiLocation, 164, 15));
        this.guiElements.add(new GuiProgress(new GuiProgress.IProgressInfoHandler() {
            @Override
            public double getProgress() {
                return PRCRecipeCategory.this.timer.getValue() / 20.0f;
            }
        }, this.progressBar, this, this.guiLocation, 75, 37));
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final WRAPPER recipeWrapper, final IIngredients ingredients) {
        final PressurizedRecipe tempRecipe = recipeWrapper.getRecipe();
        final IGuiItemStackGroup itemStacks = recipeLayout.getItemStacks();
        itemStacks.init(0, true, 53 - this.xOffset, 34 - this.yOffset);
        itemStacks.init(1, false, 115 - this.xOffset, 34 - this.yOffset);
        itemStacks.set(0, ((PressurizedInput)tempRecipe.recipeInput).getSolid());
        itemStacks.set(1, ((PressurizedOutput)tempRecipe.recipeOutput).getItemOutput());
        final IGuiFluidStackGroup fluidStacks = recipeLayout.getFluidStacks();
        fluidStacks.init(0, true, 3, 0, 16, 58, ((MachineRecipe<PressurizedInput, OUTPUT, RECIPE>)tempRecipe).getInput().getFluid().amount, false, this.fluidOverlayLarge);
        fluidStacks.set(0, ((PressurizedInput)tempRecipe.recipeInput).getFluid());
        final IGuiIngredientGroup<GasStack> gasStacks = (IGuiIngredientGroup<GasStack>)recipeLayout.getIngredientsGroup((IIngredientType)MekanismJEI.TYPE_GAS);
        this.initGas(gasStacks, 0, true, 29 - this.xOffset, 11 - this.yOffset, 16, 58, ((PressurizedInput)tempRecipe.recipeInput).getGas(), true);
        this.initGas(gasStacks, 1, false, 141 - this.xOffset, 41 - this.yOffset, 16, 28, ((PressurizedOutput)tempRecipe.recipeOutput).getGasOutput(), true);
    }
}
