// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.jei.machine.other;

import mekanism.common.util.LangUtils;
import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fluids.FluidStack;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.recipe.IIngredientType;
import mekanism.api.gas.GasStack;
import mekanism.client.jei.MekanismJEI;
import mezz.jei.api.ingredients.IIngredients;
import mekanism.api.gas.Gas;
import net.minecraftforge.fluids.Fluid;
import mezz.jei.api.recipe.IRecipeWrapper;

public class RotaryCondensentratorRecipeWrapper implements IRecipeWrapper
{
    public static final int GAS_AMOUNT = 1;
    public static final int FLUID_AMOUNT = 1;
    private Fluid fluidType;
    private Gas gasType;
    private boolean condensentrating;
    
    public RotaryCondensentratorRecipeWrapper(final Fluid fluid, final Gas gas, final boolean b) {
        this.fluidType = fluid;
        this.gasType = gas;
        this.condensentrating = b;
    }
    
    public void getIngredients(final IIngredients ingredients) {
        if (this.condensentrating) {
            ingredients.setInput((IIngredientType)MekanismJEI.TYPE_GAS, (Object)new GasStack(this.gasType, 1));
            ingredients.setOutput(VanillaTypes.FLUID, (Object)new FluidStack(this.fluidType, 1));
        }
        else {
            ingredients.setInput(VanillaTypes.FLUID, (Object)new FluidStack(this.fluidType, 1));
            ingredients.setOutput((IIngredientType)MekanismJEI.TYPE_GAS, (Object)new GasStack(this.gasType, 1));
        }
    }
    
    public void drawInfo(@Nonnull final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        minecraft.field_71466_p.func_175065_a(this.condensentrating ? LangUtils.localize("gui.condensentrating") : LangUtils.localize("gui.decondensentrating"), 3.0f, 62.0f, 4210752, false);
    }
    
    public Gas getGasType() {
        return this.gasType;
    }
    
    public Fluid getFluidType() {
        return this.fluidType;
    }
}
