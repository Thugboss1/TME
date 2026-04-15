// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.brewer;

import cofh.thermalexpansion.plugins.jei.JEIPluginTE;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IDrawableStatic;
import cofh.thermalexpansion.block.machine.TileBrewer;
import cofh.thermalexpansion.block.machine.TileRefinery;
import cofh.thermalexpansion.plugins.jei.Drawables;
import java.util.ArrayList;
import cofh.thermalexpansion.util.managers.machine.BrewerManager;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawableAnimated;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import java.util.List;
import cofh.thermalexpansion.plugins.jei.machine.BaseRecipeWrapper;

public class BrewerRecipeWrapper extends BaseRecipeWrapper
{
    protected List<ItemStack> inputItems;
    protected List<FluidStack> inputFluids;
    protected List<FluidStack> outputFluids;
    protected IDrawableAnimated fluid;
    protected IDrawableAnimated progress;
    protected IDrawableAnimated speed;
    
    public BrewerRecipeWrapper(final IGuiHelper guiHelper, final BrewerManager.BrewerRecipe recipe) {
        this(guiHelper, recipe, "thermalexpansion.brewer");
    }
    
    public BrewerRecipeWrapper(final IGuiHelper guiHelper, final BrewerManager.BrewerRecipe recipe, final String uIdIn) {
        this.uId = uIdIn;
        final List<ItemStack> recipeInputs = new ArrayList<ItemStack>();
        recipeInputs.add(recipe.getInput());
        final List<FluidStack> recipeInputFluids = new ArrayList<FluidStack>();
        recipeInputFluids.add(recipe.getInputFluid());
        final List<FluidStack> recipeOutputFluids = new ArrayList<FluidStack>();
        recipeOutputFluids.add(recipe.getOutputFluid());
        this.inputItems = recipeInputs;
        this.inputFluids = recipeInputFluids;
        this.outputFluids = recipeOutputFluids;
        this.energy = recipe.getEnergy();
        final IDrawableStatic fluidDrawable = Drawables.getDrawables(guiHelper).getProgress(2);
        final IDrawableStatic progressDrawable = Drawables.getDrawables(guiHelper).getProgressFill(2);
        final IDrawableStatic speedDrawable = Drawables.getDrawables(guiHelper).getScaleFill(0);
        final IDrawableStatic energyDrawable = Drawables.getDrawables(guiHelper).getEnergyFill();
        this.fluid = guiHelper.createAnimatedDrawable(fluidDrawable, this.energy / TileRefinery.basePower, IDrawableAnimated.StartDirection.LEFT, true);
        this.progress = guiHelper.createAnimatedDrawable(progressDrawable, this.energy / TileBrewer.basePower, IDrawableAnimated.StartDirection.LEFT, false);
        this.speed = guiHelper.createAnimatedDrawable(speedDrawable, 1000, IDrawableAnimated.StartDirection.TOP, true);
        this.energyMeter = guiHelper.createAnimatedDrawable(energyDrawable, 1000, IDrawableAnimated.StartDirection.TOP, true);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputs((Class)ItemStack.class, (List)this.inputItems);
        ingredients.setInputs((Class)FluidStack.class, (List)this.inputFluids);
        ingredients.setOutputs((Class)FluidStack.class, (List)this.outputFluids);
    }
    
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        JEIPluginTE.drawFluid(94, 23, this.outputFluids.get(0), 24, 16);
        this.fluid.draw(minecraft, 94, 23);
        this.progress.draw(minecraft, 94, 23);
        this.speed.draw(minecraft, 46, 23);
        this.energyMeter.draw(minecraft, 2, 8);
    }
}
