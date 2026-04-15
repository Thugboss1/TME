// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.jei.machine;

import mezz.jei.api.gui.ITickTimer;
import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiIngredientGroup;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mekanism.api.gas.GasStack;
import mezz.jei.api.recipe.IIngredientType;
import mekanism.client.jei.MekanismJEI;
import java.util.List;
import mekanism.common.recipe.outputs.ItemStackOutput;
import mekanism.common.recipe.inputs.AdvancedMachineInput;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import mekanism.client.gui.element.GuiPowerBar;
import mekanism.client.gui.IGuiWrapper;
import mekanism.client.gui.element.GuiSlot;
import mekanism.client.gui.element.GuiProgress;
import mezz.jei.api.IGuiHelper;
import mekanism.client.jei.BaseRecipeCategory;
import mekanism.common.recipe.machines.AdvancedMachineRecipe;

public class AdvancedMachineRecipeCategory<RECIPE extends AdvancedMachineRecipe<RECIPE>, WRAPPER extends AdvancedMachineRecipeWrapper<RECIPE>> extends BaseRecipeCategory<WRAPPER>
{
    public AdvancedMachineRecipeCategory(final IGuiHelper helper, final String name, final String unlocalized, final GuiProgress.ProgressBar progress) {
        super(helper, "mekanism:gui/GuiAdvancedMachine.png", name, unlocalized, progress, 28, 16, 144, 54);
    }
    
    @Override
    protected void addGuiElements() {
        this.guiElements.add(new GuiSlot(GuiSlot.SlotType.INPUT, this, this.guiLocation, 55, 16));
        this.guiElements.add(new GuiSlot(GuiSlot.SlotType.POWER, this, this.guiLocation, 30, 34).with(GuiSlot.SlotOverlay.POWER));
        this.guiElements.add(new GuiSlot(GuiSlot.SlotType.EXTRA, this, this.guiLocation, 55, 52));
        this.guiElements.add(new GuiSlot(GuiSlot.SlotType.OUTPUT_LARGE, this, this.guiLocation, 111, 30));
        this.guiElements.add(new GuiPowerBar(this, new GuiPowerBar.IPowerInfoHandler() {
            @Override
            public double getLevel() {
                return 1.0;
            }
        }, this.guiLocation, 164, 15));
        this.guiElements.add(new GuiProgress(new GuiProgress.IProgressInfoHandler() {
            @Override
            public double getProgress() {
                return AdvancedMachineRecipeCategory.this.timer.getValue() / 20.0;
            }
        }, this.progressBar, this, this.guiLocation, 77, 37));
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final WRAPPER recipeWrapper, final IIngredients ingredients) {
        final AdvancedMachineRecipe<?> tempRecipe = ((MekanismRecipeWrapper<AdvancedMachineRecipe<?>>)recipeWrapper).getRecipe();
        final IGuiItemStackGroup itemStacks = recipeLayout.getItemStacks();
        itemStacks.init(0, true, 27, 0);
        itemStacks.init(1, false, 87, 18);
        itemStacks.init(2, false, 27, 36);
        itemStacks.set(0, ((AdvancedMachineInput)tempRecipe.recipeInput).itemStack);
        itemStacks.set(1, ((ItemStackOutput)tempRecipe.recipeOutput).output);
        itemStacks.set(2, (List)recipeWrapper.getFuelStacks(((AdvancedMachineInput)tempRecipe.recipeInput).gasType));
        final IGuiIngredientGroup<GasStack> gasStacks = (IGuiIngredientGroup<GasStack>)recipeLayout.getIngredientsGroup((IIngredientType)MekanismJEI.TYPE_GAS);
        this.initGas(gasStacks, 0, true, 33, 21, 6, 12, new GasStack(((AdvancedMachineInput)tempRecipe.recipeInput).gasType, 200), false);
    }
}
