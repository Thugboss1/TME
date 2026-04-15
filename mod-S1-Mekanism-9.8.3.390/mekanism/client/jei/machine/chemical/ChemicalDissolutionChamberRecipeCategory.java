// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.jei.machine.chemical;

import mekanism.common.recipe.machines.MachineRecipe;
import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiIngredientGroup;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mekanism.common.recipe.outputs.GasOutput;
import mekanism.api.gas.GasStack;
import mekanism.common.MekanismFluids;
import mezz.jei.api.recipe.IIngredientType;
import mekanism.client.jei.MekanismJEI;
import mekanism.common.recipe.inputs.ItemStackInput;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import mekanism.client.gui.element.GuiProgress;
import mekanism.common.recipe.RecipeHandler;
import mezz.jei.api.IGuiHelper;
import mekanism.client.jei.BaseRecipeCategory;
import mekanism.common.recipe.machines.DissolutionRecipe;

public class ChemicalDissolutionChamberRecipeCategory<WRAPPER extends ChemicalDissolutionChamberRecipeWrapper<DissolutionRecipe>> extends BaseRecipeCategory<WRAPPER>
{
    public ChemicalDissolutionChamberRecipeCategory(final IGuiHelper helper) {
        super(helper, "mekanism:gui/nei/GuiChemicalDissolutionChamber.png", RecipeHandler.Recipe.CHEMICAL_DISSOLUTION_CHAMBER.getJEICategory(), "gui.chemicalDissolutionChamber.short", null, 3, 3, 170, 79);
    }
    
    @Override
    public void drawExtras(final Minecraft minecraft) {
        super.drawExtras(minecraft);
        this.drawTexturedRect(64 - this.xOffset, 40 - this.yOffset, 176, 63, (int)(48.0f * (this.timer.getValue() / 20.0f)), 8);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final WRAPPER recipeWrapper, final IIngredients ingredients) {
        final DissolutionRecipe tempRecipe = recipeWrapper.getRecipe();
        final IGuiItemStackGroup itemStacks = recipeLayout.getItemStacks();
        itemStacks.init(0, true, 25 - this.xOffset, 35 - this.yOffset);
        itemStacks.set(0, ((MachineRecipe<ItemStackInput, OUTPUT, RECIPE>)tempRecipe).getInput().ingredient);
        final IGuiIngredientGroup<GasStack> gasStacks = (IGuiIngredientGroup<GasStack>)recipeLayout.getIngredientsGroup((IIngredientType)MekanismJEI.TYPE_GAS);
        this.initGas(gasStacks, 0, true, 6 - this.xOffset, 5 - this.yOffset, 16, 58, new GasStack(MekanismFluids.SulfuricAcid, 100), true);
        this.initGas(gasStacks, 1, false, 134 - this.xOffset, 14 - this.yOffset, 16, 58, ((MachineRecipe<INPUT, GasOutput, RECIPE>)tempRecipe).getOutput().output, true);
    }
}
