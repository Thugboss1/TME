// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.jei.machine.chemical;

import mekanism.common.recipe.machines.MachineRecipe;
import mezz.jei.api.recipe.IRecipeWrapper;
import mekanism.api.gas.GasStack;
import mezz.jei.api.gui.IGuiIngredientGroup;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import mekanism.common.recipe.outputs.GasOutput;
import mekanism.common.recipe.inputs.GasInput;
import mezz.jei.api.recipe.IIngredientType;
import mekanism.client.jei.MekanismJEI;
import mezz.jei.api.ingredients.VanillaTypes;
import java.util.List;
import mekanism.common.tile.TileEntityChemicalWasher;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import mekanism.client.gui.element.GuiProgress;
import mekanism.common.recipe.RecipeHandler;
import mezz.jei.api.IGuiHelper;
import mekanism.client.jei.BaseRecipeCategory;
import mekanism.common.recipe.machines.WasherRecipe;

public class ChemicalWasherRecipeCategory<WRAPPER extends ChemicalWasherRecipeWrapper<WasherRecipe>> extends BaseRecipeCategory<WRAPPER>
{
    public ChemicalWasherRecipeCategory(final IGuiHelper helper) {
        super(helper, "mekanism:gui/nei/GuiChemicalWasher.png", RecipeHandler.Recipe.CHEMICAL_WASHER.getJEICategory(), "tile.MachineBlock2.ChemicalWasher.name", null, 3, 3, 170, 70);
    }
    
    @Override
    public void drawExtras(final Minecraft minecraft) {
        super.drawExtras(minecraft);
        this.drawTexturedRect(61 - this.xOffset, 39 - this.yOffset, 176, 63, 55, 8);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final WRAPPER recipeWrapper, final IIngredients ingredients) {
        final WasherRecipe tempRecipe = recipeWrapper.getRecipe();
        final IGuiFluidStackGroup fluidStacks = recipeLayout.getFluidStacks();
        fluidStacks.init(0, true, 6 - this.xOffset, 5 - this.yOffset, 16, 58, TileEntityChemicalWasher.WATER_USAGE, false, this.fluidOverlayLarge);
        fluidStacks.set(0, (List)ingredients.getInputs(VanillaTypes.FLUID).get(0));
        final IGuiIngredientGroup<GasStack> gasStacks = (IGuiIngredientGroup<GasStack>)recipeLayout.getIngredientsGroup((IIngredientType)MekanismJEI.TYPE_GAS);
        this.initGas(gasStacks, 0, true, 27 - this.xOffset, 14 - this.yOffset, 16, 58, ((MachineRecipe<GasInput, OUTPUT, RECIPE>)tempRecipe).getInput().ingredient, true);
        this.initGas(gasStacks, 1, false, 134 - this.xOffset, 14 - this.yOffset, 16, 58, ((MachineRecipe<INPUT, GasOutput, RECIPE>)tempRecipe).getOutput().output, true);
    }
}
