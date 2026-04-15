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
import cofh.thermalexpansion.item.ItemFlorb;
import net.minecraft.init.Items;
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

public class TransposerRecipeCategoryFill extends TransposerRecipeCategory
{
    public static void initialize(final IModRegistry registry) {
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipes((Collection)getRecipes(guiHelper, registry.getIngredientRegistry()), "thermalexpansion.transposer_fill");
        registry.addRecipeCatalyst((Object)BlockMachine.machineTransposer, new String[] { "thermalexpansion.transposer_fill" });
    }
    
    public static List<TransposerRecipeWrapper> getRecipes(final IGuiHelper guiHelper, final IIngredientRegistry ingredientRegistry) {
        final List<TransposerRecipeWrapper> recipes = new ArrayList<TransposerRecipeWrapper>();
        final List<TransposerManager.TransposerRecipe> potionRecipes = new ArrayList<TransposerManager.TransposerRecipe>();
        final List<TransposerManager.TransposerRecipe> splashPotionRecipes = new ArrayList<TransposerManager.TransposerRecipe>();
        final List<TransposerManager.TransposerRecipe> lingeringPotionRecipes = new ArrayList<TransposerManager.TransposerRecipe>();
        final List<TransposerManager.TransposerRecipe> arrowRecipes = new ArrayList<TransposerManager.TransposerRecipe>();
        final List<TransposerManager.TransposerRecipe> florbRecipes = new ArrayList<TransposerManager.TransposerRecipe>();
        for (final TransposerManager.TransposerRecipe recipe : TransposerManager.getFillRecipeList()) {
            if (TFFluids.isPotion(recipe.getFluid())) {
                potionRecipes.add(recipe);
            }
            else if (TFFluids.isSplashPotion(recipe.getFluid())) {
                splashPotionRecipes.add(recipe);
            }
            else if (TFFluids.isLingeringPotion(recipe.getFluid())) {
                if (recipe.getInput().func_77973_b().equals(Items.field_151032_g)) {
                    arrowRecipes.add(recipe);
                }
                else {
                    lingeringPotionRecipes.add(recipe);
                }
            }
            else if (ItemFlorb.florbStandard.equals(recipe.getInput()) || ItemFlorb.florbMagmatic.equals(recipe.getInput())) {
                florbRecipes.add(recipe);
            }
            else {
                recipes.add(new TransposerRecipeWrapper(guiHelper, recipe, "thermalexpansion.transposer_fill"));
            }
        }
        recipes.add(new TransposerRecipeWrapperMulti(guiHelper, potionRecipes, "thermalexpansion.transposer_fill"));
        recipes.add(new TransposerRecipeWrapperMulti(guiHelper, splashPotionRecipes, "thermalexpansion.transposer_fill"));
        recipes.add(new TransposerRecipeWrapperMulti(guiHelper, lingeringPotionRecipes, "thermalexpansion.transposer_fill"));
        recipes.add(new TransposerRecipeWrapperMulti(guiHelper, arrowRecipes, "thermalexpansion.transposer_fill"));
        recipes.add(new TransposerRecipeWrapperMulti(guiHelper, florbRecipes, "thermalexpansion.transposer_fill"));
        final List<ItemStack> ingredients = ingredientRegistry.getIngredients((Class)ItemStack.class);
        for (final ItemStack ingredient : ingredients) {
            if (ingredient.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) {
                final TransposerRecipeWrapperContainer wrapper = new TransposerRecipeWrapperContainer(guiHelper, ingredient, "thermalexpansion.transposer_fill");
                if (wrapper.inputs.get(0).isEmpty() || wrapper.outputs.get(0).isEmpty()) {
                    continue;
                }
                if (wrapper.inputFluids.get(0).isEmpty()) {
                    continue;
                }
                recipes.add(wrapper);
            }
        }
        return recipes;
    }
    
    public TransposerRecipeCategoryFill(final IGuiHelper guiHelper) {
        super(guiHelper);
        this.localizedName = this.localizedName + " - " + StringHelper.localize("gui.thermalexpansion.jei.transposer.modeFill");
        this.icon = guiHelper.createDrawable(GuiTransposer.TEXTURE, 176, 48, 16, 16);
    }
    
    @Nonnull
    public String getUid() {
        return "thermalexpansion.transposer_fill";
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final TransposerRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final List<List<ItemStack>> inputs = ingredients.getInputs((Class)ItemStack.class);
        List<List<ItemStack>> outputs = ingredients.getOutputs((Class)ItemStack.class);
        List<List<FluidStack>> fluids = ingredients.getInputs((Class)FluidStack.class);
        final IFocus<?> focus = (IFocus<?>)recipeLayout.getFocus();
        if (focus != null) {
            if (focus.getMode() == IFocus.Mode.OUTPUT && focus.getValue() instanceof ItemStack) {
                final List<FluidStack> focusFluids = new ArrayList<FluidStack>();
                final ItemStack output = (ItemStack)focus.getValue();
                final FluidStack contained = FluidHelper.getFluidStackFromHandler(output);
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
            else if (focus.getMode() == IFocus.Mode.INPUT && focus.getValue() instanceof FluidStack) {
                final List<ItemStack> focusOutputs = new ArrayList<ItemStack>();
                final FluidStack fluid2 = (FluidStack)focus.getValue();
                for (final ItemStack stack : outputs.get(0)) {
                    final FluidStack contained2 = FluidHelper.getFluidStackFromHandler(stack);
                    if (contained2 == null || FluidHelper.isFluidEqual(fluid2, contained2)) {
                        focusOutputs.add(stack);
                    }
                }
                if (focusOutputs.size() != inputs.get(0).size()) {
                    outputs = Collections.singletonList(focusOutputs);
                }
            }
        }
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        final IGuiFluidStackGroup guiFluidStacks = recipeLayout.getFluidStacks();
        final Map<Integer, ? extends IGuiIngredient<FluidStack>> fluidIngredients = guiFluidStacks.getGuiIngredients();
        recipeWrapper.setGuiFluids(fluidIngredients);
        guiItemStacks.init(0, true, 30, 10);
        guiItemStacks.init(1, false, 30, 41);
        guiFluidStacks.init(0, true, 103, 1, 16, 60, 1000, false, (IDrawable)this.tankOverlay);
        guiItemStacks.set(0, (List)inputs.get(0));
        guiItemStacks.set(1, (List)outputs.get(0));
        guiFluidStacks.set(0, (List)fluids.get(0));
        guiFluidStacks.addTooltipCallback((slotIndex, input, ingredient, tooltip) -> {
            if (FluidHelper.isPotionFluid(ingredient)) {
                FluidHelper.addPotionTooltip(ingredient, tooltip);
            }
        });
    }
}
