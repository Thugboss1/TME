// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.jei.machine.chemical;

import mekanism.common.recipe.machines.MachineRecipe;
import mezz.jei.api.recipe.IRecipeWrapper;
import mekanism.api.gas.GasStack;
import mezz.jei.api.gui.IGuiIngredientGroup;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mekanism.common.recipe.inputs.GasInput;
import mezz.jei.api.recipe.IIngredientType;
import mekanism.client.jei.MekanismJEI;
import mekanism.common.recipe.outputs.ItemStackOutput;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import mekanism.client.gui.element.GuiProgress;
import mekanism.common.recipe.RecipeHandler;
import mezz.jei.api.IGuiHelper;
import mekanism.client.jei.BaseRecipeCategory;
import mekanism.common.recipe.machines.CrystallizerRecipe;

public class ChemicalCrystallizerRecipeCategory<WRAPPER extends ChemicalCrystallizerRecipeWrapper<CrystallizerRecipe>> extends BaseRecipeCategory<WRAPPER>
{
    public ChemicalCrystallizerRecipeCategory(final IGuiHelper helper) {
        super(helper, "mekanism:gui/nei/GuiChemicalCrystallizer.png", RecipeHandler.Recipe.CHEMICAL_CRYSTALLIZER.getJEICategory(), "tile.MachineBlock2.ChemicalCrystallizer.name", null, 5, 3, 147, 79);
    }
    
    @Override
    public void drawExtras(final Minecraft minecraft) {
        super.drawExtras(minecraft);
        this.drawTexturedRect(53 - this.xOffset, 61 - this.yOffset, 176, 63, (int)(48.0f * (this.timer.getValue() / 20.0f)), 8);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final WRAPPER recipeWrapper, final IIngredients ingredients) {
        final CrystallizerRecipe tempRecipe = recipeWrapper.getRecipe();
        final IGuiItemStackGroup itemStacks = recipeLayout.getItemStacks();
        itemStacks.init(0, false, 130 - this.xOffset, 56 - this.yOffset);
        itemStacks.set(0, ((MachineRecipe<INPUT, ItemStackOutput, RECIPE>)tempRecipe).getOutput().output);
        final IGuiIngredientGroup<GasStack> gasStacks = (IGuiIngredientGroup<GasStack>)recipeLayout.getIngredientsGroup((IIngredientType)MekanismJEI.TYPE_GAS);
        this.initGas(gasStacks, 0, true, 6 - this.xOffset, 5 - this.yOffset, 16, 58, ((MachineRecipe<GasInput, OUTPUT, RECIPE>)tempRecipe).getInput().ingredient, true);
    }
}
