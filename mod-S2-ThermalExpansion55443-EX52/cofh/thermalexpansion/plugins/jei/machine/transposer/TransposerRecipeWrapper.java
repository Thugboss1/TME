// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.transposer;

import cofh.thermalexpansion.plugins.jei.JEIPluginTE;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.IIngredients;
import java.util.Iterator;
import cofh.thermalexpansion.block.machine.TileTransposer;
import cofh.thermalexpansion.plugins.jei.Drawables;
import java.util.Collections;
import net.minecraftforge.oredict.OreDictionary;
import cofh.core.util.helpers.ItemHelper;
import java.util.ArrayList;
import cofh.thermalexpansion.util.managers.machine.TransposerManager;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IGuiIngredient;
import java.util.Map;
import mezz.jei.api.gui.IDrawableAnimated;
import mezz.jei.api.gui.IDrawableStatic;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import java.util.List;
import cofh.thermalexpansion.plugins.jei.machine.BaseRecipeWrapper;

public class TransposerRecipeWrapper extends BaseRecipeWrapper
{
    protected List<List<ItemStack>> inputs;
    protected List<List<FluidStack>> inputFluids;
    protected List<List<ItemStack>> outputs;
    protected List<List<FluidStack>> outputFluids;
    protected int chance;
    protected IDrawableStatic progressBack;
    protected IDrawableAnimated fluid;
    protected IDrawableAnimated progress;
    protected IDrawableAnimated speed;
    protected Map<Integer, ? extends IGuiIngredient<FluidStack>> guiFluids;
    
    public TransposerRecipeWrapper() {
    }
    
    public TransposerRecipeWrapper(final IGuiHelper guiHelper, final TransposerManager.TransposerRecipe recipe, final String uIdIn) {
        this.uId = uIdIn;
        final List<ItemStack> recipeInputs = new ArrayList<ItemStack>();
        final int oreID = TransposerManager.convertInput(recipe.getInput()).oreID;
        if (oreID != -1) {
            for (final ItemStack ore : OreDictionary.getOres(ItemHelper.oreProxy.getOreName(oreID), false)) {
                recipeInputs.add(ItemHelper.cloneStack(ore, recipe.getInput().func_190916_E()));
            }
        }
        else {
            recipeInputs.add(recipe.getInput());
        }
        final List<ItemStack> recipeOutputs = new ArrayList<ItemStack>();
        recipeOutputs.add(recipe.getOutput());
        final List<FluidStack> recipeFluids = new ArrayList<FluidStack>();
        recipeFluids.add(recipe.getFluid());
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
        this.energy = recipe.getEnergy();
        this.chance = recipe.getChance();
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
    
    public void setGuiFluids(final Map<Integer, ? extends IGuiIngredient<FluidStack>> fluids) {
        this.guiFluids = fluids;
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputLists((Class)ItemStack.class, (List)this.inputs);
        ingredients.setOutputLists((Class)ItemStack.class, (List)this.outputs);
        if (this.uId.equals("thermalexpansion.transposer_fill")) {
            ingredients.setInputLists((Class)FluidStack.class, (List)this.inputFluids);
        }
        else {
            ingredients.setOutputLists((Class)FluidStack.class, (List)this.outputFluids);
        }
    }
    
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        if (this.guiFluids == null) {
            return;
        }
        this.progressBack.draw(minecraft, 63, 11);
        JEIPluginTE.drawFluid(63, 11, (FluidStack)((IGuiIngredient)this.guiFluids.get(0)).getDisplayedIngredient(), 24, 16);
        this.fluid.draw(minecraft, 63, 11);
        this.progress.draw(minecraft, 63, 11);
        this.speed.draw(minecraft, 68, 41);
        this.energyMeter.draw(minecraft, 2, 8);
    }
}
