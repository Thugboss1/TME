// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.furnace;

import cofh.thermalexpansion.plugins.jei.JEIPluginTE;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IDrawableStatic;
import java.util.Iterator;
import cofh.thermalexpansion.block.machine.TileFurnace;
import cofh.thermalexpansion.plugins.jei.Drawables;
import cofh.thermalfoundation.init.TFFluids;
import java.util.Collections;
import net.minecraftforge.oredict.OreDictionary;
import cofh.core.util.helpers.ItemHelper;
import java.util.ArrayList;
import cofh.thermalexpansion.util.managers.machine.FurnaceManager;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawableAnimated;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import java.util.List;
import cofh.thermalexpansion.plugins.jei.machine.BaseRecipeWrapper;

public class FurnaceRecipeWrapper extends BaseRecipeWrapper
{
    protected List<List<ItemStack>> inputs;
    protected List<ItemStack> outputs;
    protected List<FluidStack> outputFluids;
    protected IDrawableAnimated fluid;
    protected IDrawableAnimated progress;
    protected IDrawableAnimated speed;
    
    public FurnaceRecipeWrapper(final IGuiHelper guiHelper, final FurnaceManager.FurnaceRecipe recipe) {
        this(guiHelper, recipe, "thermalexpansion.furnace");
    }
    
    public FurnaceRecipeWrapper(final IGuiHelper guiHelper, final FurnaceManager.FurnaceRecipe recipe, final String uIdIn) {
        this.uId = uIdIn;
        final List<ItemStack> recipeInputs = new ArrayList<ItemStack>();
        final List<ItemStack> recipeOutputs = new ArrayList<ItemStack>();
        final List<FluidStack> recipeOutputFluids = new ArrayList<FluidStack>();
        final int oreID = FurnaceManager.convertInput(recipe.getInput()).oreID;
        if (oreID != -1) {
            for (final ItemStack ore : OreDictionary.getOres(ItemHelper.oreProxy.getOreName(oreID), false)) {
                recipeInputs.add(ItemHelper.cloneStack(ore, recipe.getInput().func_190916_E()));
            }
        }
        else {
            recipeInputs.add(recipe.getInput());
        }
        final String uId = this.uId;
        switch (uId) {
            case "thermalexpansion.furnace_food":
            case "thermalexpansion.furnace_ore": {
                recipeOutputs.add(ItemHelper.cloneStack(recipe.getOutput(), recipe.getOutput().func_190916_E() + Math.max(1, recipe.getOutput().func_190916_E() / 2)));
                this.outputFluids = Collections.emptyList();
                this.energy = recipe.getEnergy() * 3 / 2;
                break;
            }
            case "thermalexpansion.furnace_pyrolysis": {
                recipeOutputs.add(recipe.getOutput());
                recipeOutputFluids.add(new FluidStack(TFFluids.fluidCreosote, recipe.getCreosote()));
                this.outputFluids = recipeOutputFluids;
                this.energy = recipe.getEnergy() * 3 / 2;
                break;
            }
            default: {
                recipeOutputs.add(recipe.getOutput());
                this.outputFluids = Collections.emptyList();
                this.energy = recipe.getEnergy();
                break;
            }
        }
        this.inputs = Collections.singletonList(recipeInputs);
        this.outputs = recipeOutputs;
        final IDrawableStatic fluidDrawable = Drawables.getDrawables(guiHelper).getProgress(1);
        final IDrawableStatic progressDrawable = Drawables.getDrawables(guiHelper).getProgressFill(this.uId.equals("thermalexpansion.furnace_pyrolysis") ? 1 : 0);
        final IDrawableStatic speedDrawable = Drawables.getDrawables(guiHelper).getScaleFill(4);
        final IDrawableStatic energyDrawable = Drawables.getDrawables(guiHelper).getEnergyFill();
        this.fluid = guiHelper.createAnimatedDrawable(fluidDrawable, this.energy / TileFurnace.basePower, IDrawableAnimated.StartDirection.LEFT, true);
        this.progress = guiHelper.createAnimatedDrawable(progressDrawable, this.energy / TileFurnace.basePower, IDrawableAnimated.StartDirection.LEFT, false);
        this.speed = guiHelper.createAnimatedDrawable(speedDrawable, 1000, IDrawableAnimated.StartDirection.TOP, true);
        this.energyMeter = guiHelper.createAnimatedDrawable(energyDrawable, 1000, IDrawableAnimated.StartDirection.TOP, true);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputLists((Class)ItemStack.class, (List)this.inputs);
        ingredients.setOutputs((Class)ItemStack.class, (List)this.outputs);
        ingredients.setOutputs((Class)FluidStack.class, (List)this.outputFluids);
    }
    
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        if (this.uId.equals("thermalexpansion.furnace_pyrolysis")) {
            JEIPluginTE.drawFluid(69, 23, this.outputFluids.get(0), 24, 16);
            this.fluid.draw(minecraft, 69, 23);
        }
        this.progress.draw(minecraft, 69, 23);
        this.speed.draw(minecraft, 43, 33);
        this.energyMeter.draw(minecraft, 2, 8);
    }
}
