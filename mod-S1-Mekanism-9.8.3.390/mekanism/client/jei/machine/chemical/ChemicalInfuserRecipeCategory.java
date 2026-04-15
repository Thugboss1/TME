// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.jei.machine.chemical;

import mekanism.common.recipe.machines.MachineRecipe;
import mezz.jei.api.recipe.IRecipeWrapper;
import mekanism.api.gas.GasStack;
import mezz.jei.api.gui.IGuiIngredientGroup;
import mekanism.common.recipe.outputs.GasOutput;
import mekanism.common.recipe.inputs.ChemicalPairInput;
import mezz.jei.api.recipe.IIngredientType;
import mekanism.client.jei.MekanismJEI;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import mekanism.client.gui.element.GuiProgress;
import mekanism.common.recipe.RecipeHandler;
import mezz.jei.api.IGuiHelper;
import mekanism.client.jei.BaseRecipeCategory;
import mekanism.common.recipe.machines.ChemicalInfuserRecipe;

public class ChemicalInfuserRecipeCategory<WRAPPER extends ChemicalInfuserRecipeWrapper<ChemicalInfuserRecipe>> extends BaseRecipeCategory<WRAPPER>
{
    public ChemicalInfuserRecipeCategory(final IGuiHelper helper) {
        super(helper, "mekanism:gui/nei/GuiChemicalInfuser.png", RecipeHandler.Recipe.CHEMICAL_INFUSER.getJEICategory(), "tile.MachineBlock2.ChemicalInfuser.name", null, 3, 3, 170, 80);
    }
    
    @Override
    public void drawExtras(final Minecraft minecraft) {
        super.drawExtras(minecraft);
        this.drawTexturedRect(47 - this.xOffset, 39 - this.yOffset, 176, 71, 28, 8);
        this.drawTexturedRect(101 - this.xOffset, 39 - this.yOffset, 176, 63, 28, 8);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final WRAPPER recipeWrapper, final IIngredients ingredients) {
        final ChemicalInfuserRecipe tempRecipe = recipeWrapper.getRecipe();
        final IGuiIngredientGroup<GasStack> gasStacks = (IGuiIngredientGroup<GasStack>)recipeLayout.getIngredientsGroup((IIngredientType)MekanismJEI.TYPE_GAS);
        this.initGas(gasStacks, 0, true, 26 - this.xOffset, 14 - this.yOffset, 16, 58, ((MachineRecipe<ChemicalPairInput, OUTPUT, RECIPE>)tempRecipe).getInput().leftGas, true);
        this.initGas(gasStacks, 1, true, 134 - this.xOffset, 14 - this.yOffset, 16, 58, ((MachineRecipe<ChemicalPairInput, OUTPUT, RECIPE>)tempRecipe).getInput().rightGas, true);
        this.initGas(gasStacks, 2, false, 80 - this.xOffset, 5 - this.yOffset, 16, 58, ((MachineRecipe<INPUT, GasOutput, RECIPE>)tempRecipe).getOutput().output, true);
    }
}
