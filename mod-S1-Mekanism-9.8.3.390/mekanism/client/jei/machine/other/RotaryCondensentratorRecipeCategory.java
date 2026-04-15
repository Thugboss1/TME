// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.jei.machine.other;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiIngredientGroup;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import mezz.jei.api.ingredients.VanillaTypes;
import java.util.List;
import mekanism.api.gas.GasStack;
import mezz.jei.api.recipe.IIngredientType;
import mekanism.client.jei.MekanismJEI;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import mekanism.client.gui.element.GuiProgress;
import mezz.jei.api.IGuiHelper;
import mekanism.client.jei.BaseRecipeCategory;

public class RotaryCondensentratorRecipeCategory extends BaseRecipeCategory<RotaryCondensentratorRecipeWrapper>
{
    private final boolean condensentrating;
    
    public RotaryCondensentratorRecipeCategory(final IGuiHelper helper, final boolean condensentrating) {
        super(helper, "mekanism:gui/nei/GuiRotaryCondensentrator.png", condensentrating ? "mekanism.rotary_condensentrator_condensentrating" : "mekanism.rotary_condensentrator_decondensentrating", condensentrating ? "gui.condensentrating" : "gui.decondensentrating", null, 3, 12, 170, 71);
        this.condensentrating = condensentrating;
    }
    
    @Override
    public void drawExtras(final Minecraft minecraft) {
        super.drawExtras(minecraft);
        this.drawTexturedRect(64 - this.xOffset, 39 - this.yOffset, 176, this.condensentrating ? 123 : 115, 48, 8);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final RotaryCondensentratorRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiFluidStackGroup fluidStacks = recipeLayout.getFluidStacks();
        final IGuiIngredientGroup<GasStack> gasStacks = (IGuiIngredientGroup<GasStack>)recipeLayout.getIngredientsGroup((IIngredientType)MekanismJEI.TYPE_GAS);
        fluidStacks.init(0, !this.condensentrating, 134 - this.xOffset, 14 - this.yOffset, 16, 58, 1, false, this.fluidOverlayLarge);
        if (this.condensentrating) {
            this.initGas(gasStacks, 0, true, 26 - this.xOffset, 14 - this.yOffset, 16, 58, new GasStack(recipeWrapper.getGasType(), 1), true);
            fluidStacks.set(0, (List)ingredients.getOutputs(VanillaTypes.FLUID).get(0));
        }
        else {
            this.initGas(gasStacks, 0, false, 26 - this.xOffset, 14 - this.yOffset, 16, 58, new GasStack(recipeWrapper.getGasType(), 1), true);
            fluidStacks.set(0, (List)ingredients.getInputs(VanillaTypes.FLUID).get(0));
        }
    }
}
