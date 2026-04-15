// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.jei.machine.other;

import mezz.jei.api.recipe.IRecipeWrapper;
import mekanism.api.gas.GasStack;
import mezz.jei.api.gui.IGuiIngredientGroup;
import mekanism.common.recipe.outputs.GasOutput;
import mekanism.common.recipe.inputs.GasInput;
import mezz.jei.api.recipe.IIngredientType;
import mekanism.client.jei.MekanismJEI;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import mekanism.client.gui.element.GuiProgress;
import mekanism.common.recipe.RecipeHandler;
import mezz.jei.api.IGuiHelper;
import mekanism.client.jei.BaseRecipeCategory;
import mekanism.common.recipe.machines.SolarNeutronRecipe;

public class SolarNeutronRecipeCategory<WRAPPER extends SolarNeutronRecipeWrapper<SolarNeutronRecipe>> extends BaseRecipeCategory<WRAPPER>
{
    public SolarNeutronRecipeCategory(final IGuiHelper helper) {
        super(helper, "mekanism:gui/nei/GuiSolarNeutronActivator.png", RecipeHandler.Recipe.SOLAR_NEUTRON_ACTIVATOR.getJEICategory(), "tile.MachineBlock3.SolarNeutronActivator.name", null, 3, 12, 170, 70);
    }
    
    @Override
    public void drawExtras(final Minecraft minecraft) {
        super.drawExtras(minecraft);
        this.drawTexturedRect(64 - this.xOffset, 39 - this.yOffset, 176, 58, 55, 8);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final WRAPPER recipeWrapper, final IIngredients ingredients) {
        final SolarNeutronRecipe tempRecipe = recipeWrapper.getRecipe();
        final IGuiIngredientGroup<GasStack> gasStacks = (IGuiIngredientGroup<GasStack>)recipeLayout.getIngredientsGroup((IIngredientType)MekanismJEI.TYPE_GAS);
        this.initGas(gasStacks, 0, true, 26 - this.xOffset, 14 - this.yOffset, 16, 58, ((GasInput)tempRecipe.recipeInput).ingredient, true);
        this.initGas(gasStacks, 1, false, 134 - this.xOffset, 14 - this.yOffset, 16, 58, ((GasOutput)tempRecipe.recipeOutput).output, true);
    }
}
