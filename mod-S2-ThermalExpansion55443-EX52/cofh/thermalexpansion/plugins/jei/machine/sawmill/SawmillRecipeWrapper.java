// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.sawmill;

import cofh.core.util.helpers.StringHelper;
import cofh.thermalexpansion.plugins.jei.JEIPluginTE;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IDrawableStatic;
import java.util.Iterator;
import cofh.thermalexpansion.block.machine.TileSawmill;
import cofh.thermalexpansion.plugins.jei.Drawables;
import java.util.Collections;
import cofh.thermalexpansion.util.managers.device.TapperManager;
import net.minecraftforge.oredict.OreDictionary;
import cofh.core.util.helpers.ItemHelper;
import java.util.ArrayList;
import cofh.thermalexpansion.util.managers.machine.SawmillManager;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawableAnimated;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import java.util.List;
import cofh.thermalexpansion.plugins.jei.machine.BaseRecipeWrapper;

public class SawmillRecipeWrapper extends BaseRecipeWrapper
{
    protected List<List<ItemStack>> inputs;
    protected List<ItemStack> outputs;
    protected List<FluidStack> outputFluids;
    protected int chance;
    protected IDrawableAnimated fluid;
    protected IDrawableAnimated progress;
    protected IDrawableAnimated speed;
    
    public SawmillRecipeWrapper(final IGuiHelper guiHelper, final SawmillManager.SawmillRecipe recipe) {
        this(guiHelper, recipe, "thermalexpansion.sawmill");
    }
    
    public SawmillRecipeWrapper(final IGuiHelper guiHelper, final SawmillManager.SawmillRecipe recipe, final String uIdIn) {
        this.uId = uIdIn;
        final List<ItemStack> recipeInputs = new ArrayList<ItemStack>();
        final List<ItemStack> recipeOutputs = new ArrayList<ItemStack>();
        final List<FluidStack> recipeOutputFluids = new ArrayList<FluidStack>();
        final int oreID = SawmillManager.convertInput(recipe.getInput()).oreID;
        if (oreID != -1) {
            for (final ItemStack ore : OreDictionary.getOres(ItemHelper.oreProxy.getOreName(oreID), false)) {
                recipeInputs.add(ItemHelper.cloneStack(ore, recipe.getInput().func_190916_E()));
            }
        }
        else {
            recipeInputs.add(recipe.getInput());
        }
        recipeOutputs.add(recipe.getPrimaryOutput());
        if (recipe.getSecondaryOutput() != null) {
            recipeOutputs.add(recipe.getSecondaryOutput());
        }
        if (this.uId.equals("thermalexpansion.sawmill_tapper")) {
            final FluidStack treeFluid = TapperManager.getFluid(recipe.getInput()).copy();
            recipeOutputFluids.add(treeFluid);
            this.outputFluids = recipeOutputFluids;
            this.energy = recipe.getEnergy() * 150 / 100;
        }
        else {
            this.outputFluids = Collections.emptyList();
            this.energy = recipe.getEnergy();
        }
        this.inputs = Collections.singletonList(recipeInputs);
        this.outputs = recipeOutputs;
        this.chance = recipe.getSecondaryOutputChance();
        final IDrawableStatic fluidDrawable = Drawables.getDrawables(guiHelper).getProgress(1);
        final IDrawableStatic progressDrawable = Drawables.getDrawables(guiHelper).getProgressFill(this.uId.equals("thermalexpansion.sawmill_tapper") ? 1 : 0);
        final IDrawableStatic speedDrawable = Drawables.getDrawables(guiHelper).getScaleFill(7);
        final IDrawableStatic energyDrawable = Drawables.getDrawables(guiHelper).getEnergyFill();
        this.fluid = guiHelper.createAnimatedDrawable(fluidDrawable, this.energy / TileSawmill.basePower, IDrawableAnimated.StartDirection.LEFT, true);
        this.progress = guiHelper.createAnimatedDrawable(progressDrawable, this.energy / TileSawmill.basePower, IDrawableAnimated.StartDirection.LEFT, false);
        this.speed = guiHelper.createAnimatedDrawable(speedDrawable, 1000, IDrawableAnimated.StartDirection.TOP, true);
        this.energyMeter = guiHelper.createAnimatedDrawable(energyDrawable, 1000, IDrawableAnimated.StartDirection.TOP, true);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputLists((Class)ItemStack.class, (List)this.inputs);
        ingredients.setOutputs((Class)ItemStack.class, (List)this.outputs);
        ingredients.setOutputs((Class)FluidStack.class, (List)this.outputFluids);
    }
    
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        if (this.uId.equals("thermalexpansion.sawmill_tapper")) {
            JEIPluginTE.drawFluid(69, 23, this.outputFluids.get(0), 24, 16);
            this.fluid.draw(minecraft, 69, 23);
        }
        this.progress.draw(minecraft, 69, 23);
        this.speed.draw(minecraft, 43, 33);
        this.energyMeter.draw(minecraft, 2, 8);
        if (this.chance > 0) {
            final String dispChance = StringHelper.formatNumber((long)this.chance) + "%";
            minecraft.field_71466_p.func_78276_b(dispChance, 102 - 6 * dispChance.length(), 48, 8421504);
        }
    }
}
