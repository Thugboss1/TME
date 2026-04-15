// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.jei.machine.chemical;

import mekanism.common.recipe.machines.MachineRecipe;
import mezz.jei.api.gui.ITickTimer;
import mezz.jei.api.recipe.IRecipeWrapper;
import mekanism.api.gas.GasStack;
import mezz.jei.api.gui.IGuiIngredientGroup;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mekanism.common.recipe.outputs.GasOutput;
import mezz.jei.api.recipe.IIngredientType;
import mekanism.client.jei.MekanismJEI;
import mekanism.common.recipe.inputs.ItemStackInput;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import mekanism.client.gui.element.GuiSlot;
import mekanism.client.gui.IGuiWrapper;
import mekanism.client.gui.element.gauge.GuiGasGauge;
import mekanism.client.gui.element.gauge.GuiGauge;
import mekanism.client.gui.element.GuiProgress;
import mekanism.common.recipe.RecipeHandler;
import mezz.jei.api.IGuiHelper;
import mekanism.client.jei.BaseRecipeCategory;
import mekanism.common.recipe.machines.OxidationRecipe;

public class ChemicalOxidizerRecipeCategory<WRAPPER extends ChemicalOxidizerRecipeWrapper<OxidationRecipe>> extends BaseRecipeCategory<WRAPPER>
{
    public ChemicalOxidizerRecipeCategory(final IGuiHelper helper) {
        super(helper, "mekanism:gui/GuiChemicalOxidizer.png", RecipeHandler.Recipe.CHEMICAL_OXIDIZER.getJEICategory(), "tile.MachineBlock2.ChemicalOxidizer.name", GuiProgress.ProgressBar.LARGE_RIGHT, 20, 12, 132, 62);
    }
    
    @Override
    protected void addGuiElements() {
        this.guiElements.add(GuiGasGauge.getDummy(GuiGauge.Type.STANDARD, this, this.guiLocation, 133, 13));
        this.guiElements.add(new GuiSlot(GuiSlot.SlotType.NORMAL, this, this.guiLocation, 25, 35));
        this.guiElements.add(new GuiProgress(new GuiProgress.IProgressInfoHandler() {
            @Override
            public double getProgress() {
                return ChemicalOxidizerRecipeCategory.this.timer.getValue() / 20.0;
            }
        }, this.progressBar, this, this.guiLocation, 62, 39));
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final WRAPPER recipeWrapper, final IIngredients ingredients) {
        final OxidationRecipe tempRecipe = recipeWrapper.getRecipe();
        final IGuiItemStackGroup itemStacks = recipeLayout.getItemStacks();
        itemStacks.init(0, true, 25 - this.xOffset, 35 - this.yOffset);
        itemStacks.set(0, ((MachineRecipe<ItemStackInput, OUTPUT, RECIPE>)tempRecipe).getInput().ingredient);
        final IGuiIngredientGroup<GasStack> gasStacks = (IGuiIngredientGroup<GasStack>)recipeLayout.getIngredientsGroup((IIngredientType)MekanismJEI.TYPE_GAS);
        this.initGas(gasStacks, 0, false, 134 - this.xOffset, 14 - this.yOffset, 16, 58, ((GasOutput)tempRecipe.recipeOutput).output, true);
    }
}
