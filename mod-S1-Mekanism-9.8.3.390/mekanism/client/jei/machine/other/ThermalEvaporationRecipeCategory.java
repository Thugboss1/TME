// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.jei.machine.other;

import mekanism.common.recipe.machines.MachineRecipe;
import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import mekanism.common.recipe.outputs.FluidOutput;
import mekanism.common.recipe.inputs.FluidInput;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import mekanism.client.gui.element.GuiProgress;
import mekanism.common.recipe.RecipeHandler;
import mezz.jei.api.IGuiHelper;
import mekanism.client.jei.BaseRecipeCategory;
import mekanism.common.recipe.machines.ThermalEvaporationRecipe;

public class ThermalEvaporationRecipeCategory<WRAPPER extends ThermalEvaporationRecipeWrapper<ThermalEvaporationRecipe>> extends BaseRecipeCategory<WRAPPER>
{
    public ThermalEvaporationRecipeCategory(final IGuiHelper helper) {
        super(helper, "mekanism:gui/nei/GuiThermalEvaporationController.png", RecipeHandler.Recipe.THERMAL_EVAPORATION_PLANT.getJEICategory(), "gui.thermalEvaporationController.short", null, 3, 12, 170, 62);
    }
    
    @Override
    public void drawExtras(final Minecraft minecraft) {
        super.drawExtras(minecraft);
        this.drawTexturedRect(49 - this.xOffset, 64 - this.yOffset, 176, 59, 78, 8);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final WRAPPER recipeWrapper, final IIngredients ingredients) {
        final ThermalEvaporationRecipe tempRecipe = recipeWrapper.getRecipe();
        final IGuiFluidStackGroup fluidStacks = recipeLayout.getFluidStacks();
        fluidStacks.init(0, true, 7 - this.xOffset, 14 - this.yOffset, 16, 58, ((MachineRecipe<FluidInput, OUTPUT, RECIPE>)tempRecipe).getInput().ingredient.amount, false, this.fluidOverlayLarge);
        fluidStacks.init(1, false, 153 - this.xOffset, 14 - this.yOffset, 16, 58, ((MachineRecipe<INPUT, FluidOutput, RECIPE>)tempRecipe).getOutput().output.amount, false, this.fluidOverlayLarge);
        fluidStacks.set(0, ((FluidInput)tempRecipe.recipeInput).ingredient);
        fluidStacks.set(1, ((FluidOutput)tempRecipe.recipeOutput).output);
    }
}
