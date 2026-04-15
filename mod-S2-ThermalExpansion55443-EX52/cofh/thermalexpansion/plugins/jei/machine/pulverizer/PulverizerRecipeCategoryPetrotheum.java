// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.pulverizer;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import mezz.jei.api.gui.IDrawable;
import net.minecraftforge.fluids.FluidStack;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import javax.annotation.Nonnull;
import cofh.core.util.helpers.StringHelper;
import cofh.thermalexpansion.plugins.jei.Drawables;
import cofh.thermalexpansion.util.managers.machine.PulverizerManager;
import java.util.ArrayList;
import java.util.List;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import cofh.thermalexpansion.block.machine.BlockMachine;
import cofh.thermalexpansion.item.ItemAugment;
import java.util.Collection;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.gui.IDrawableStatic;

public class PulverizerRecipeCategoryPetrotheum extends PulverizerRecipeCategory
{
    IDrawableStatic tank;
    IDrawableStatic tankOverlay;
    
    public static void initialize(final IModRegistry registry) {
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipes((Collection)getRecipes(guiHelper), "thermalexpansion.pulverizer_petrotheum");
        registry.addRecipeCatalyst((Object)ItemAugment.machinePulverizerPetrotheum, new String[] { "thermalexpansion.pulverizer_petrotheum" });
        registry.addRecipeCatalyst((Object)BlockMachine.machinePulverizer, new String[] { "thermalexpansion.pulverizer_petrotheum" });
    }
    
    public static List<PulverizerRecipeWrapper> getRecipes(final IGuiHelper guiHelper) {
        final List<PulverizerRecipeWrapper> recipes = new ArrayList<PulverizerRecipeWrapper>();
        for (final PulverizerManager.PulverizerRecipe recipe : PulverizerManager.getRecipeList()) {
            if (PulverizerManager.isOre(recipe.getInput())) {
                recipes.add(new PulverizerRecipeWrapper(guiHelper, recipe, "thermalexpansion.pulverizer_petrotheum"));
            }
        }
        return recipes;
    }
    
    public PulverizerRecipeCategoryPetrotheum(final IGuiHelper guiHelper) {
        super(guiHelper);
        this.tank = Drawables.getDrawables(guiHelper).getTank(0);
        this.tankOverlay = Drawables.getDrawables(guiHelper).getTankSmallOverlay(0);
        this.localizedName = StringHelper.localize("item.thermalexpansion.augment.machinePulverizerPetrotheum.name");
    }
    
    @Nonnull
    @Override
    public String getUid() {
        return "thermalexpansion.pulverizer_petrotheum";
    }
    
    @Override
    public void drawExtras(@Nonnull final Minecraft minecraft) {
        super.drawExtras(minecraft);
        this.tank.draw(minecraft, 140, 0);
    }
    
    @Override
    public void setRecipe(final IRecipeLayout recipeLayout, final PulverizerRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        super.setRecipe(recipeLayout, recipeWrapper, ingredients);
        final List<List<FluidStack>> inputFluids = ingredients.getInputs((Class)FluidStack.class);
        final IGuiFluidStackGroup guiFluidStacks = recipeLayout.getFluidStacks();
        guiFluidStacks.init(0, true, 141, 1, 16, 60, 1000, false, (IDrawable)null);
        guiFluidStacks.set(0, (List)inputFluids.get(0));
        guiFluidStacks.addTooltipCallback((slotIndex, input, ingredient, tooltip) -> tooltip.add("§9" + StringHelper.localize("info.cofh.input")));
    }
}
