// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.insolator;

import cofh.core.util.helpers.StringHelper;
import cofh.thermalexpansion.plugins.jei.JEIPluginTE;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IDrawableStatic;
import java.util.Iterator;
import cofh.thermalexpansion.block.machine.TileInsolator;
import cofh.thermalexpansion.plugins.jei.Drawables;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.oredict.OreDictionary;
import cofh.core.util.helpers.ItemHelper;
import java.util.ArrayList;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawableAnimated;
import cofh.thermalexpansion.util.managers.machine.InsolatorManager;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import java.util.List;
import cofh.thermalexpansion.plugins.jei.machine.BaseRecipeWrapper;

public class InsolatorRecipeWrapper extends BaseRecipeWrapper
{
    protected List<List<ItemStack>> inputs;
    protected List<FluidStack> inputFluids;
    protected List<ItemStack> outputs;
    protected int chance;
    protected InsolatorManager.Type type;
    protected IDrawableAnimated fluid;
    protected IDrawableAnimated progress;
    protected IDrawableAnimated speed;
    
    public InsolatorRecipeWrapper(final IGuiHelper guiHelper, final InsolatorManager.InsolatorRecipe recipe) {
        this(guiHelper, recipe, "thermalexpansion.insolator");
    }
    
    public InsolatorRecipeWrapper(final IGuiHelper guiHelper, final InsolatorManager.InsolatorRecipe recipe, final String uIdIn) {
        this.uId = uIdIn;
        final List<List<ItemStack>> recipeInputs = new ArrayList<List<ItemStack>>();
        final List<FluidStack> recipeInputFluids = new ArrayList<FluidStack>();
        final List<ItemStack> recipeInputsPrimary = new ArrayList<ItemStack>();
        final List<ItemStack> recipeInputsSecondary = new ArrayList<ItemStack>();
        int oreID = InsolatorManager.convertInput(recipe.getPrimaryInput()).oreID;
        if (oreID != -1) {
            for (final ItemStack ore : OreDictionary.getOres(ItemHelper.oreProxy.getOreName(oreID), false)) {
                recipeInputsPrimary.add(ItemHelper.cloneStack(ore, recipe.getPrimaryInput().func_190916_E()));
            }
        }
        else {
            recipeInputsPrimary.add(recipe.getPrimaryInput());
        }
        oreID = InsolatorManager.convertInput(recipe.getSecondaryInput()).oreID;
        if (oreID != -1) {
            for (final ItemStack ore : OreDictionary.getOres(ItemHelper.oreProxy.getOreName(oreID), false)) {
                recipeInputsSecondary.add(ItemHelper.cloneStack(ore, recipe.getSecondaryInput().func_190916_E()));
            }
        }
        else {
            recipeInputsSecondary.add(recipe.getSecondaryInput());
        }
        recipeInputs.add(recipeInputsSecondary);
        recipeInputs.add(recipeInputsPrimary);
        recipeInputFluids.add(new FluidStack(FluidRegistry.WATER, recipe.getWater()));
        final List<ItemStack> recipeOutputs = new ArrayList<ItemStack>();
        recipeOutputs.add(recipe.getPrimaryOutput());
        if (recipe.getSecondaryOutput() != null) {
            recipeOutputs.add(recipe.getSecondaryOutput());
        }
        this.inputs = recipeInputs;
        this.inputFluids = recipeInputFluids;
        this.outputs = recipeOutputs;
        this.energy = recipe.getEnergy();
        this.chance = recipe.getSecondaryOutputChance();
        this.type = recipe.getType();
        final IDrawableStatic fluidDrawable = Drawables.getDrawables(guiHelper).getProgress(1);
        final IDrawableStatic progressDrawable = Drawables.getDrawables(guiHelper).getProgressFill(1);
        final IDrawableStatic speedDrawable = Drawables.getDrawables(guiHelper).getScaleFill(9);
        final IDrawableStatic energyDrawable = Drawables.getDrawables(guiHelper).getEnergyFill();
        this.fluid = guiHelper.createAnimatedDrawable(fluidDrawable, this.energy / TileInsolator.basePower, IDrawableAnimated.StartDirection.LEFT, true);
        this.progress = guiHelper.createAnimatedDrawable(progressDrawable, this.energy / TileInsolator.basePower, IDrawableAnimated.StartDirection.LEFT, false);
        this.speed = guiHelper.createAnimatedDrawable(speedDrawable, 1000, IDrawableAnimated.StartDirection.TOP, true);
        this.energyMeter = guiHelper.createAnimatedDrawable(energyDrawable, 1000, IDrawableAnimated.StartDirection.TOP, true);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputLists((Class)ItemStack.class, (List)this.inputs);
        ingredients.setInputs((Class)FluidStack.class, (List)this.inputFluids);
        ingredients.setOutputs((Class)ItemStack.class, (List)this.outputs);
    }
    
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        JEIPluginTE.drawFluid(69, 23, this.inputFluids.get(0), 24, 16);
        this.fluid.draw(minecraft, 69, 23);
        this.progress.draw(minecraft, 69, 23);
        this.speed.draw(minecraft, 34, 33);
        this.energyMeter.draw(minecraft, 2, 8);
        if (this.chance > 0) {
            final String dispChance = StringHelper.formatNumber((long)this.chance) + "%";
            minecraft.field_71466_p.func_78276_b(dispChance, 102 - 6 * dispChance.length(), 48, 8421504);
        }
    }
}
