// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.dynamo.compression;

import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IDrawableStatic;
import mezz.jei.api.gui.IDrawableAnimated;
import cofh.thermalexpansion.block.dynamo.TileDynamoCompression;
import cofh.thermalexpansion.plugins.jei.Drawables;
import java.util.ArrayList;
import mezz.jei.api.IGuiHelper;
import net.minecraftforge.fluids.FluidStack;
import java.util.List;
import cofh.thermalexpansion.plugins.jei.dynamo.BaseFuelWrapper;

public class CompressionFuelWrapper extends BaseFuelWrapper
{
    protected List<FluidStack> inputs;
    
    public CompressionFuelWrapper(final IGuiHelper guiHelper, final FluidStack fuel, final int energy) {
        final List<FluidStack> recipeInputs = new ArrayList<FluidStack>();
        recipeInputs.add(fuel);
        this.inputs = recipeInputs;
        this.energy = energy;
        final IDrawableStatic progressDrawable = Drawables.getDrawables(guiHelper).getScaleFill(4);
        final IDrawableStatic energyDrawable = Drawables.getDrawables(guiHelper).getEnergyFill();
        this.durationFill = guiHelper.createAnimatedDrawable(progressDrawable, Math.max(1, energy / TileDynamoCompression.basePower), IDrawableAnimated.StartDirection.TOP, true);
        this.energyMeter = guiHelper.createAnimatedDrawable(energyDrawable, 1000, IDrawableAnimated.StartDirection.BOTTOM, false);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputs((Class)FluidStack.class, (List)this.inputs);
    }
}
