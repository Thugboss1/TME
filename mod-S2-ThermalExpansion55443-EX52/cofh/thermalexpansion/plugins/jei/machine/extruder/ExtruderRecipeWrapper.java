// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.extruder;

import cofh.thermalexpansion.plugins.jei.JEIPluginTE;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IDrawableStatic;
import cofh.thermalexpansion.block.machine.TileExtruder;
import cofh.thermalexpansion.plugins.jei.Drawables;
import java.util.ArrayList;
import cofh.thermalexpansion.util.managers.machine.ExtruderManager;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawableAnimated;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import java.util.List;
import cofh.thermalexpansion.plugins.jei.machine.BaseRecipeWrapper;

public class ExtruderRecipeWrapper extends BaseRecipeWrapper
{
    protected List<FluidStack> inputFluids;
    protected List<ItemStack> outputItems;
    protected IDrawableAnimated fluid;
    protected IDrawableAnimated progress;
    protected IDrawableAnimated speed;
    
    public ExtruderRecipeWrapper(final IGuiHelper guiHelper, final ExtruderManager.ExtruderRecipe recipe) {
        this(guiHelper, recipe, "thermalexpansion.extruder");
    }
    
    public ExtruderRecipeWrapper(final IGuiHelper guiHelper, final ExtruderManager.ExtruderRecipe recipe, final String uIdIn) {
        this.uId = uIdIn;
        final List<FluidStack> recipeInputFluids = new ArrayList<FluidStack>();
        final List<ItemStack> recipeOutputItems = new ArrayList<ItemStack>();
        recipeInputFluids.add(recipe.getInputHot());
        recipeInputFluids.add(recipe.getInputCold());
        recipeOutputItems.add(recipe.getOutput());
        this.inputFluids = recipeInputFluids;
        this.outputItems = recipeOutputItems;
        this.energy = recipe.getEnergy();
        final IDrawableStatic fluidDrawable = Drawables.getDrawables(guiHelper).getProgress(2);
        final IDrawableStatic progressDrawable = Drawables.getDrawables(guiHelper).getProgressFill(2);
        final IDrawableStatic speedDrawable = Drawables.getDrawables(guiHelper).getScaleFill(2);
        final IDrawableStatic energyDrawable = Drawables.getDrawables(guiHelper).getEnergyFill();
        this.fluid = guiHelper.createAnimatedDrawable(fluidDrawable, this.energy / TileExtruder.basePower, IDrawableAnimated.StartDirection.LEFT, true);
        this.progress = guiHelper.createAnimatedDrawable(progressDrawable, this.energy / TileExtruder.basePower, IDrawableAnimated.StartDirection.LEFT, false);
        this.speed = guiHelper.createAnimatedDrawable(speedDrawable, 1000, IDrawableAnimated.StartDirection.TOP, true);
        this.energyMeter = guiHelper.createAnimatedDrawable(energyDrawable, 1000, IDrawableAnimated.StartDirection.TOP, true);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputs((Class)FluidStack.class, (List)this.inputFluids);
        ingredients.setOutputs((Class)ItemStack.class, (List)this.outputItems);
    }
    
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        JEIPluginTE.drawFluid(69, 23, this.inputFluids.get(0), 24, 8);
        JEIPluginTE.drawFluid(69, 31, this.inputFluids.get(1), 24, 8);
        if (this.inputFluids.get(0).amount < 1000) {
            JEIPluginTE.drawFluid(22, 31, this.inputFluids.get(0), 16, 7);
        }
        if (this.inputFluids.get(1).amount < 1000) {
            JEIPluginTE.drawFluid(46, 31, this.inputFluids.get(1), 16, 7);
        }
        this.fluid.draw(minecraft, 69, 23);
        this.progress.draw(minecraft, 69, 23);
        this.speed.draw(minecraft, 34, 40);
        this.energyMeter.draw(minecraft, 2, 8);
    }
}
