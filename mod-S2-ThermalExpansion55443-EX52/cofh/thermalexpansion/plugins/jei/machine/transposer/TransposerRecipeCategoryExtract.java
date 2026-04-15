// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.transposer;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiIngredient;
import java.util.Map;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.gui.IDrawable;
import java.util.Collections;
import cofh.core.util.helpers.FluidHelper;
import mezz.jei.api.recipe.IFocus;
import net.minecraftforge.fluids.FluidStack;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import javax.annotation.Nonnull;
import cofh.thermalexpansion.gui.client.machine.GuiTransposer;
import cofh.core.util.helpers.StringHelper;
import java.util.Iterator;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.item.ItemStack;
import cofh.thermalfoundation.init.TFFluids;
import cofh.thermalexpansion.util.managers.machine.TransposerManager;
import java.util.ArrayList;
import java.util.List;
import mezz.jei.api.ingredients.IIngredientRegistry;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import cofh.thermalexpansion.block.machine.BlockMachine;
import java.util.Collection;
import mezz.jei.api.IModRegistry;

public class TransposerRecipeCategoryExtract extends TransposerRecipeCategory
{
    public static void initialize(final IModRegistry registry) {
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipes((Collection)getRecipes(guiHelper, registry.getIngredientRegistry()), "thermalexpansion.transposer_extract");
        registry.addRecipeCatalyst((Object)BlockMachine.machineTransposer, new String[] { "thermalexpansion.transposer_extract" });
    }
    
    public static List<TransposerRecipeWrapper> getRecipes(final IGuiHelper guiHelper, final IIngredientRegistry ingredientRegistry) {
        final List<TransposerRecipeWrapper> recipes = new ArrayList<TransposerRecipeWrapper>();
        final List<TransposerManager.TransposerRecipe> potionRecipes = new ArrayList<TransposerManager.TransposerRecipe>();
        final List<TransposerManager.TransposerRecipe> splashPotionRecipes = new ArrayList<TransposerManager.TransposerRecipe>();
        final List<TransposerManager.TransposerRecipe> lingeringPotionRecipes = new ArrayList<TransposerManager.TransposerRecipe>();
        for (final TransposerManager.TransposerRecipe recipe : TransposerManager.getExtractRecipeList()) {
            if (TFFluids.isPotion(recipe.getFluid())) {
                potionRecipes.add(recipe);
            }
            else if (TFFluids.isSplashPotion(recipe.getFluid())) {
                splashPotionRecipes.add(recipe);
            }
            else if (TFFluids.isLingeringPotion(recipe.getFluid())) {
                lingeringPotionRecipes.add(recipe);
            }
            else {
                recipes.add(new TransposerRecipeWrapper(guiHelper, recipe, "thermalexpansion.transposer_extract"));
            }
        }
        recipes.add(new TransposerRecipeWrapperMulti(guiHelper, potionRecipes, "thermalexpansion.transposer_extract"));
        recipes.add(new TransposerRecipeWrapperMulti(guiHelper, splashPotionRecipes, "thermalexpansion.transposer_extract"));
        recipes.add(new TransposerRecipeWrapperMulti(guiHelper, lingeringPotionRecipes, "thermalexpansion.transposer_extract"));
        final List<ItemStack> ingredients = ingredientRegistry.getIngredients((Class)ItemStack.class);
        for (final ItemStack ingredient : ingredients) {
            if (ingredient.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) {
                final TransposerRecipeWrapperContainer wrapper = new TransposerRecipeWrapperContainer(guiHelper, ingredient, "thermalexpansion.transposer_extract");
                if (wrapper.inputs.get(0).isEmpty()) {
                    continue;
                }
                if (wrapper.outputFluids.get(0).isEmpty()) {
                    continue;
                }
                recipes.add(wrapper);
            }
        }
        return recipes;
    }
    
    public TransposerRecipeCategoryExtract(final IGuiHelper guiHelper) {
        super(guiHelper);
        this.localizedName = this.localizedName + " - " + StringHelper.localize("gui.thermalexpansion.jei.transposer.modeEmpty");
        this.icon = guiHelper.createDrawable(GuiTransposer.TEXTURE, 192, 48, 16, 16);
    }
    
    @Nonnull
    public String getUid() {
        return "thermalexpansion.transposer_extract";
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final TransposerRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        List<List<ItemStack>> inputs = ingredients.getInputs((Class)ItemStack.class);
        final List<List<ItemStack>> outputs = ingredients.getOutputs((Class)ItemStack.class);
        List<List<FluidStack>> fluids = ingredients.getOutputs((Class)FluidStack.class);
        final IFocus<?> focus = (IFocus<?>)recipeLayout.getFocus();
        if (focus != null) {
            if (focus.getMode() == IFocus.Mode.INPUT && focus.getValue() instanceof ItemStack) {
                final List<FluidStack> focusFluids = new ArrayList<FluidStack>();
                final ItemStack input = (ItemStack)focus.getValue();
                final FluidStack contained = FluidHelper.getFluidStackFromHandler(input);
                if (contained != null) {
                    for (final FluidStack fluid : fluids.get(0)) {
                        if (FluidHelper.isFluidEqual(contained, fluid)) {
                            focusFluids.add(fluid);
                        }
                    }
                    if (focusFluids.size() != fluids.get(0).size()) {
                        fluids = Collections.singletonList(focusFluids);
                    }
                }
            }
            else if (focus.getMode() == IFocus.Mode.OUTPUT && focus.getValue() instanceof FluidStack) {
                final List<ItemStack> focusInputs = new ArrayList<ItemStack>();
                final FluidStack fluid2 = (FluidStack)focus.getValue();
                for (final ItemStack stack : inputs.get(0)) {
                    final FluidStack contained2 = FluidHelper.getFluidStackFromHandler(stack);
                    if (contained2 == null || FluidHelper.isFluidEqual(fluid2, contained2)) {
                        focusInputs.add(stack);
                    }
                }
                if (focusInputs.size() != inputs.get(0).size()) {
                    inputs = Collections.singletonList(focusInputs);
                }
            }
        }
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        final IGuiFluidStackGroup guiFluidStacks = recipeLayout.getFluidStacks();
        final Map<Integer, ? extends IGuiIngredient<FluidStack>> fluidIngredients = guiFluidStacks.getGuiIngredients();
        recipeWrapper.setGuiFluids(fluidIngredients);
        guiItemStacks.init(0, true, 30, 10);
        guiItemStacks.init(1, false, 30, 41);
        guiFluidStacks.init(0, false, 103, 1, 16, 60, 1000, false, (IDrawable)this.tankOverlay);
        guiItemStacks.set(0, (List)inputs.get(0));
        guiItemStacks.set(1, (List)(outputs.isEmpty() ? null : outputs.get(0)));
        guiFluidStacks.set(0, (List)fluids.get(0));
        guiItemStacks.addTooltipCallback((slotIndex, input, ingredient, tooltip) -> {
            if (slotIndex == 1 && recipeWrapper.chance < 100) {
                tooltip.add(StringHelper.localize("info.cofh.chance") + ": " + recipeWrapper.chance + "%");
            }
        });
        guiFluidStacks.addTooltipCallback((slotIndex, input, ingredient, tooltip) -> {
            if (FluidHelper.isPotionFluid(ingredient)) {
                FluidHelper.addPotionTooltip(ingredient, tooltip);
            }
        });
    }
}
