// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.enchanter;

import cofh.thermalexpansion.plugins.jei.JEIPluginTE;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IDrawableStatic;
import java.util.Iterator;
import cofh.thermalexpansion.block.machine.TileEnchanter;
import cofh.thermalexpansion.plugins.jei.Drawables;
import cofh.thermalfoundation.init.TFFluids;
import net.minecraftforge.oredict.OreDictionary;
import cofh.core.util.helpers.ItemHelper;
import java.util.ArrayList;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawableAnimated;
import cofh.thermalexpansion.util.managers.machine.EnchanterManager;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import java.util.List;
import cofh.thermalexpansion.plugins.jei.machine.BaseRecipeWrapper;

public class EnchanterRecipeWrapper extends BaseRecipeWrapper
{
    protected List<List<ItemStack>> inputs;
    protected List<FluidStack> inputFluids;
    protected List<ItemStack> outputs;
    protected String enchantName;
    protected EnchanterManager.Type type;
    protected IDrawableAnimated fluid;
    protected IDrawableAnimated progress;
    protected IDrawableAnimated speed;
    
    public EnchanterRecipeWrapper(final IGuiHelper guiHelper, final EnchanterManager.EnchanterRecipe recipe) {
        this(guiHelper, recipe, "thermalexpansion.enchanter");
    }
    
    public EnchanterRecipeWrapper(final IGuiHelper guiHelper, final EnchanterManager.EnchanterRecipe recipe, final String uIdIn) {
        this.uId = uIdIn;
        final List<List<ItemStack>> recipeInputs = new ArrayList<List<ItemStack>>();
        final List<FluidStack> recipeInputFluids = new ArrayList<FluidStack>();
        final List<ItemStack> recipeInputsPrimary = new ArrayList<ItemStack>();
        final List<ItemStack> recipeInputsSecondary = new ArrayList<ItemStack>();
        int oreID = EnchanterManager.convertInput(recipe.getPrimaryInput()).oreID;
        if (oreID != -1) {
            for (final ItemStack ore : OreDictionary.getOres(ItemHelper.oreProxy.getOreName(oreID), false)) {
                recipeInputsPrimary.add(ItemHelper.cloneStack(ore, recipe.getPrimaryInput().func_190916_E()));
            }
        }
        else {
            recipeInputsPrimary.add(recipe.getPrimaryInput());
        }
        oreID = EnchanterManager.convertInput(recipe.getSecondaryInput()).oreID;
        if (oreID != -1) {
            for (final ItemStack ore : OreDictionary.getOres(ItemHelper.oreProxy.getOreName(oreID), false)) {
                recipeInputsSecondary.add(ItemHelper.cloneStack(ore, recipe.getSecondaryInput().func_190916_E()));
            }
        }
        else {
            recipeInputsSecondary.add(recipe.getSecondaryInput());
        }
        recipeInputs.add(recipeInputsPrimary);
        recipeInputs.add(recipeInputsSecondary);
        recipeInputFluids.add(new FluidStack(TFFluids.fluidExperience, recipe.getExperience()));
        final List<ItemStack> recipeOutputs = new ArrayList<ItemStack>();
        recipeOutputs.add(recipe.getOutput());
        this.inputs = recipeInputs;
        this.inputFluids = recipeInputFluids;
        this.outputs = recipeOutputs;
        this.energy = recipe.getEnergy();
        this.enchantName = recipe.getEnchantName();
        this.type = recipe.getType();
        final IDrawableStatic fluidDrawable = Drawables.getDrawables(guiHelper).getProgress(1);
        final IDrawableStatic progressDrawable = Drawables.getDrawables(guiHelper).getProgressFill(1);
        final IDrawableStatic speedDrawable = Drawables.getDrawables(guiHelper).getScaleFill(11);
        final IDrawableStatic energyDrawable = Drawables.getDrawables(guiHelper).getEnergyFill();
        this.fluid = guiHelper.createAnimatedDrawable(fluidDrawable, this.energy / TileEnchanter.basePower, IDrawableAnimated.StartDirection.LEFT, true);
        this.progress = guiHelper.createAnimatedDrawable(progressDrawable, this.energy / TileEnchanter.basePower, IDrawableAnimated.StartDirection.LEFT, false);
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
    }
    
    public void refresh() {
        final EnchanterManager.EnchanterRecipe recipe = EnchanterManager.getRecipe(this.inputs.get(0).get(0), this.inputs.get(1).get(0));
        if (recipe == null) {
            return;
        }
        this.outputs.clear();
        this.outputs.add(recipe.getOutput());
    }
}
