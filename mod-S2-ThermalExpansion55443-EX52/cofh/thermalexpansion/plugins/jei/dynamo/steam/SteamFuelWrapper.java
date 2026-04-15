// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.dynamo.steam;

import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IDrawableStatic;
import mezz.jei.api.gui.IDrawableAnimated;
import cofh.thermalexpansion.block.dynamo.TileDynamoSteam;
import cofh.thermalexpansion.plugins.jei.Drawables;
import java.util.ArrayList;
import mezz.jei.api.IGuiHelper;
import net.minecraft.item.ItemStack;
import java.util.List;
import cofh.thermalexpansion.plugins.jei.dynamo.BaseFuelWrapper;

public class SteamFuelWrapper extends BaseFuelWrapper
{
    protected List<ItemStack> inputs;
    
    public SteamFuelWrapper(final IGuiHelper guiHelper, final ItemStack fuel, final int energy) {
        final List<ItemStack> recipeInputs = new ArrayList<ItemStack>();
        recipeInputs.add(fuel);
        this.inputs = recipeInputs;
        this.energy = energy;
        final IDrawableStatic progressDrawable = Drawables.getDrawables(guiHelper).getScaleFill(4);
        final IDrawableStatic energyDrawable = Drawables.getDrawables(guiHelper).getEnergyFill();
        this.durationFill = guiHelper.createAnimatedDrawable(progressDrawable, Math.max(1, energy / TileDynamoSteam.basePower), IDrawableAnimated.StartDirection.TOP, true);
        this.energyMeter = guiHelper.createAnimatedDrawable(energyDrawable, 1000, IDrawableAnimated.StartDirection.BOTTOM, false);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputs((Class)ItemStack.class, (List)this.inputs);
    }
}
