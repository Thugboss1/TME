// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.transposer;

import mezz.jei.api.gui.IDrawableStatic;
import java.util.Iterator;
import mezz.jei.api.gui.IDrawableAnimated;
import cofh.thermalexpansion.block.machine.TileTransposer;
import cofh.thermalexpansion.plugins.jei.Drawables;
import java.util.Collections;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import cofh.thermalexpansion.util.managers.machine.TransposerManager;
import java.util.List;
import mezz.jei.api.IGuiHelper;

public class TransposerRecipeWrapperMulti extends TransposerRecipeWrapper
{
    public TransposerRecipeWrapperMulti(final IGuiHelper guiHelper, final List<TransposerManager.TransposerRecipe> recipes, final String uIdIn) {
        this.uId = uIdIn;
        final List<ItemStack> recipeInputs = new ArrayList<ItemStack>();
        final List<ItemStack> recipeOutputs = new ArrayList<ItemStack>();
        final List<FluidStack> recipeFluids = new ArrayList<FluidStack>();
        for (final TransposerManager.TransposerRecipe recipe : recipes) {
            recipeInputs.add(recipe.getInput());
            recipeOutputs.add(recipe.getOutput());
            recipeFluids.add(recipe.getFluid());
        }
        this.inputs = Collections.singletonList(recipeInputs);
        this.outputs = Collections.singletonList(recipeOutputs);
        if (this.uId.equals("thermalexpansion.transposer_fill")) {
            this.inputFluids = Collections.singletonList(recipeFluids);
            this.outputFluids = Collections.emptyList();
        }
        else {
            this.inputFluids = Collections.emptyList();
            this.outputFluids = Collections.singletonList(recipeFluids);
        }
        this.energy = 400;
        if (this.uId.equals("thermalexpansion.transposer_fill")) {
            this.progressBack = Drawables.getDrawables(guiHelper).getProgressLeft(2);
            final IDrawableStatic fluidDrawable = Drawables.getDrawables(guiHelper).getProgressLeft(2);
            final IDrawableStatic progressDrawable = Drawables.getDrawables(guiHelper).getProgressLeftFill(2);
            this.fluid = guiHelper.createAnimatedDrawable(fluidDrawable, this.energy / TileTransposer.basePower, IDrawableAnimated.StartDirection.RIGHT, true);
            this.progress = guiHelper.createAnimatedDrawable(progressDrawable, this.energy / TileTransposer.basePower, IDrawableAnimated.StartDirection.RIGHT, false);
        }
        else {
            this.progressBack = Drawables.getDrawables(guiHelper).getProgress(2);
            final IDrawableStatic fluidDrawable = Drawables.getDrawables(guiHelper).getProgress(2);
            final IDrawableStatic progressDrawable = Drawables.getDrawables(guiHelper).getProgressFill(2);
            this.fluid = guiHelper.createAnimatedDrawable(fluidDrawable, this.energy / TileTransposer.basePower, IDrawableAnimated.StartDirection.LEFT, true);
            this.progress = guiHelper.createAnimatedDrawable(progressDrawable, this.energy / TileTransposer.basePower, IDrawableAnimated.StartDirection.LEFT, false);
        }
        final IDrawableStatic speedDrawable = Drawables.getDrawables(guiHelper).getScaleFill(1);
        final IDrawableStatic energyDrawable = Drawables.getDrawables(guiHelper).getEnergyFill();
        this.speed = guiHelper.createAnimatedDrawable(speedDrawable, 1000, IDrawableAnimated.StartDirection.TOP, true);
        this.energyMeter = guiHelper.createAnimatedDrawable(energyDrawable, 1000, IDrawableAnimated.StartDirection.TOP, true);
    }
}
