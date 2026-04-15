// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.refinery;

import cofh.core.util.helpers.StringHelper;
import cofh.thermalexpansion.plugins.jei.JEIPluginTE;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IDrawableStatic;
import cofh.thermalexpansion.block.machine.TileRefinery;
import cofh.thermalexpansion.plugins.jei.Drawables;
import java.util.ArrayList;
import cofh.thermalexpansion.util.managers.machine.RefineryManager;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawableAnimated;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import java.util.List;
import cofh.thermalexpansion.plugins.jei.machine.BaseRecipeWrapper;

public class RefineryRecipeWrapper extends BaseRecipeWrapper
{
    protected List<FluidStack> inputFluids;
    protected List<FluidStack> outputFluids;
    protected List<ItemStack> outputItems;
    protected int chance;
    protected IDrawableAnimated fluid;
    protected IDrawableAnimated progress;
    protected IDrawableAnimated speed;
    
    public RefineryRecipeWrapper(final IGuiHelper guiHelper, final RefineryManager.RefineryRecipe recipe) {
        this(guiHelper, recipe, "thermalexpansion.refinery");
    }
    
    public RefineryRecipeWrapper(final IGuiHelper guiHelper, final RefineryManager.RefineryRecipe recipe, final String uIdIn) {
        this.uId = uIdIn;
        final List<FluidStack> recipeInputFluids = new ArrayList<FluidStack>();
        final List<FluidStack> recipeOutputFluids = new ArrayList<FluidStack>();
        final List<ItemStack> recipeOutputItems = new ArrayList<ItemStack>();
        recipeInputFluids.add(recipe.getInput());
        if (this.uId.equals("thermalexpansion.refinery_fossil") || this.uId.equals("thermalexpansion.refinery_bio")) {
            recipeOutputFluids.add(new FluidStack(recipe.getOutputFluid(), recipe.getOutputFluid().amount + 50));
        }
        else {
            recipeOutputFluids.add(recipe.getOutputFluid());
        }
        recipeOutputItems.add(recipe.getOutputItem());
        this.inputFluids = recipeInputFluids;
        this.outputFluids = recipeOutputFluids;
        this.outputItems = recipeOutputItems;
        this.energy = recipe.getEnergy();
        this.chance = recipe.getChance();
        final IDrawableStatic fluidDrawable = Drawables.getDrawables(guiHelper).getProgress(2);
        final IDrawableStatic progressDrawable = Drawables.getDrawables(guiHelper).getProgressFill(2);
        final IDrawableStatic speedDrawable = Drawables.getDrawables(guiHelper).getScaleFill(4);
        final IDrawableStatic energyDrawable = Drawables.getDrawables(guiHelper).getEnergyFill();
        this.fluid = guiHelper.createAnimatedDrawable(fluidDrawable, this.energy / TileRefinery.basePower, IDrawableAnimated.StartDirection.LEFT, true);
        this.progress = guiHelper.createAnimatedDrawable(progressDrawable, this.energy / TileRefinery.basePower, IDrawableAnimated.StartDirection.LEFT, false);
        this.speed = guiHelper.createAnimatedDrawable(speedDrawable, 1000, IDrawableAnimated.StartDirection.TOP, true);
        this.energyMeter = guiHelper.createAnimatedDrawable(energyDrawable, 1000, IDrawableAnimated.StartDirection.TOP, true);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputs((Class)FluidStack.class, (List)this.inputFluids);
        ingredients.setOutputs((Class)ItemStack.class, (List)this.outputItems);
        ingredients.setOutputs((Class)FluidStack.class, (List)this.outputFluids);
    }
    
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        JEIPluginTE.drawFluid(69, 23, this.inputFluids.get(0), 24, 16);
        this.fluid.draw(minecraft, 69, 23);
        this.progress.draw(minecraft, 69, 23);
        this.speed.draw(minecraft, 34, 40);
        this.energyMeter.draw(minecraft, 2, 8);
        if (this.chance > 0) {
            final String dispChance = StringHelper.formatNumber((long)this.chance) + "%";
            minecraft.field_71466_p.func_78276_b(dispChance, 102 - 6 * dispChance.length(), 48, 8421504);
        }
    }
}
