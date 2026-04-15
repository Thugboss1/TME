// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.centrifuge;

import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IDrawableStatic;
import java.util.Iterator;
import cofh.thermalexpansion.block.machine.TileCentrifuge;
import cofh.thermalexpansion.plugins.jei.Drawables;
import java.util.Collections;
import java.util.Collection;
import net.minecraftforge.oredict.OreDictionary;
import cofh.core.util.helpers.ItemHelper;
import java.util.ArrayList;
import cofh.thermalexpansion.util.managers.machine.CentrifugeManager;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawableAnimated;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import java.util.List;
import cofh.thermalexpansion.plugins.jei.machine.BaseRecipeWrapper;

public class CentrifugeRecipeWrapper extends BaseRecipeWrapper
{
    protected List<List<ItemStack>> inputs;
    protected List<ItemStack> outputs;
    protected List<FluidStack> outputFluids;
    protected List<Integer> chance;
    protected IDrawableAnimated progress;
    protected IDrawableAnimated speed;
    
    public CentrifugeRecipeWrapper(final IGuiHelper guiHelper, final CentrifugeManager.CentrifugeRecipe recipe) {
        this(guiHelper, recipe, "thermalexpansion.centrifuge");
    }
    
    public CentrifugeRecipeWrapper(final IGuiHelper guiHelper, final CentrifugeManager.CentrifugeRecipe recipe, final String uIdIn) {
        final List<ItemStack> recipeInputs = new ArrayList<ItemStack>();
        final int oreID = CentrifugeManager.convertInput(recipe.getInput()).oreID;
        if (oreID != -1) {
            for (final ItemStack ore : OreDictionary.getOres(ItemHelper.oreProxy.getOreName(oreID), false)) {
                recipeInputs.add(ItemHelper.cloneStack(ore, recipe.getInput().func_190916_E()));
            }
        }
        else {
            recipeInputs.add(recipe.getInput());
        }
        final List<ItemStack> recipeOutputs = new ArrayList<ItemStack>();
        recipeOutputs.addAll(recipe.getOutput());
        final List<FluidStack> recipeFluids = new ArrayList<FluidStack>();
        recipeFluids.add(recipe.getFluid());
        this.inputs = Collections.singletonList(recipeInputs);
        this.outputs = recipeOutputs;
        this.outputFluids = recipeFluids;
        this.chance = recipe.getChance();
        this.energy = recipe.getEnergy();
        final IDrawableStatic progressDrawable = Drawables.getDrawables(guiHelper).getProgressFill(0);
        final IDrawableStatic speedDrawable = Drawables.getDrawables(guiHelper).getScaleFill(8);
        final IDrawableStatic energyDrawable = Drawables.getDrawables(guiHelper).getEnergyFill();
        this.progress = guiHelper.createAnimatedDrawable(progressDrawable, this.energy / TileCentrifuge.basePower, IDrawableAnimated.StartDirection.LEFT, false);
        this.speed = guiHelper.createAnimatedDrawable(speedDrawable, 1000, IDrawableAnimated.StartDirection.TOP, true);
        this.energyMeter = guiHelper.createAnimatedDrawable(energyDrawable, 1000, IDrawableAnimated.StartDirection.TOP, true);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputLists((Class)ItemStack.class, (List)this.inputs);
        ingredients.setOutputs((Class)ItemStack.class, (List)this.outputs);
        ingredients.setOutputs((Class)FluidStack.class, (List)this.outputFluids);
    }
    
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        this.progress.draw(minecraft, 62, 23);
        this.speed.draw(minecraft, 34, 32);
        this.energyMeter.draw(minecraft, 2, 8);
    }
}
