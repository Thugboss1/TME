// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.charger;

import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IDrawableStatic;
import cofh.thermalexpansion.block.machine.TileCharger;
import cofh.thermalexpansion.plugins.jei.Drawables;
import java.util.ArrayList;
import cofh.thermalexpansion.util.managers.machine.ChargerManager;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawableAnimated;
import net.minecraft.item.ItemStack;
import java.util.List;
import cofh.thermalexpansion.plugins.jei.machine.BaseRecipeWrapper;

public class ChargerRecipeWrapper extends BaseRecipeWrapper
{
    protected List<ItemStack> inputs;
    protected List<ItemStack> outputs;
    protected IDrawableAnimated progress;
    
    public ChargerRecipeWrapper(final IGuiHelper guiHelper, final ChargerManager.ChargerRecipe recipe) {
        final List<ItemStack> recipeInputs = new ArrayList<ItemStack>();
        recipeInputs.add(recipe.getInput());
        final List<ItemStack> recipeOutputs = new ArrayList<ItemStack>();
        recipeOutputs.add(recipe.getOutput());
        this.inputs = recipeInputs;
        this.outputs = recipeOutputs;
        this.energy = recipe.getEnergy();
        final IDrawableStatic progressDrawable = Drawables.getDrawables(guiHelper).getScaleFill(6);
        final IDrawableStatic energyDrawable = Drawables.getDrawables(guiHelper).getEnergyFill();
        this.progress = guiHelper.createAnimatedDrawable(progressDrawable, Math.max(1, this.energy / TileCharger.basePower), IDrawableAnimated.StartDirection.BOTTOM, false);
        this.energyMeter = guiHelper.createAnimatedDrawable(energyDrawable, 1000, IDrawableAnimated.StartDirection.TOP, true);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputs((Class)ItemStack.class, (List)this.inputs);
        ingredients.setOutputs((Class)ItemStack.class, (List)this.outputs);
    }
    
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        this.progress.draw(minecraft, 34, 43);
        this.energyMeter.draw(minecraft, 2, 8);
    }
}
