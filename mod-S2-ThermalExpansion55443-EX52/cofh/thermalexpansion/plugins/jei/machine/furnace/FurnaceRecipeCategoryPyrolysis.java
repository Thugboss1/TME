// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.furnace;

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
import cofh.thermalexpansion.util.managers.machine.FurnaceManager;
import java.util.ArrayList;
import java.util.List;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import cofh.thermalexpansion.block.machine.BlockMachine;
import cofh.thermalexpansion.item.ItemAugment;
import java.util.Collection;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.gui.IDrawableStatic;

public class FurnaceRecipeCategoryPyrolysis extends FurnaceRecipeCategory
{
    IDrawableStatic tank;
    IDrawableStatic tankOverlay;
    
    public static void initialize(final IModRegistry registry) {
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipes((Collection)getRecipes(guiHelper), "thermalexpansion.furnace_pyrolysis");
        registry.addRecipeCatalyst((Object)ItemAugment.machineFurnacePyrolysis, new String[] { "thermalexpansion.furnace_pyrolysis" });
        registry.addRecipeCatalyst((Object)BlockMachine.machineFurnace, new String[] { "thermalexpansion.furnace_pyrolysis" });
    }
    
    public static List<FurnaceRecipeWrapper> getRecipes(final IGuiHelper guiHelper) {
        final List<FurnaceRecipeWrapper> recipes = new ArrayList<FurnaceRecipeWrapper>();
        for (final FurnaceManager.FurnaceRecipe recipe : FurnaceManager.getRecipeList(true)) {
            recipes.add(new FurnaceRecipeWrapper(guiHelper, recipe, "thermalexpansion.furnace_pyrolysis"));
        }
        return recipes;
    }
    
    public FurnaceRecipeCategoryPyrolysis(final IGuiHelper guiHelper) {
        super(guiHelper);
        this.tank = Drawables.getDrawables(guiHelper).getTank(0);
        this.tankOverlay = Drawables.getDrawables(guiHelper).getTankSmallOverlay(0);
        this.localizedName = StringHelper.localize("item.thermalexpansion.augment.machineFurnacePyrolysis.name");
    }
    
    @Nonnull
    @Override
    public String getUid() {
        return "thermalexpansion.furnace_pyrolysis";
    }
    
    @Override
    public void drawExtras(@Nonnull final Minecraft minecraft) {
        super.drawExtras(minecraft);
        this.tank.draw(minecraft, 140, 0);
    }
    
    @Override
    public void setRecipe(final IRecipeLayout recipeLayout, final FurnaceRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        super.setRecipe(recipeLayout, recipeWrapper, ingredients);
        final List<List<FluidStack>> outputFluids = ingredients.getOutputs((Class)FluidStack.class);
        final IGuiFluidStackGroup guiFluidStacks = recipeLayout.getFluidStacks();
        guiFluidStacks.init(0, true, 141, 1, 16, 60, 4000, false, (IDrawable)this.tankOverlay);
        guiFluidStacks.set(0, (List)outputFluids.get(0));
    }
}
