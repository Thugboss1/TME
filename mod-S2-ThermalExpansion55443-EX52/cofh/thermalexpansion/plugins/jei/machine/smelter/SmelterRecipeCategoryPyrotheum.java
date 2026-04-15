// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.smelter;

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
import cofh.thermalexpansion.util.managers.machine.SmelterManager;
import java.util.ArrayList;
import java.util.List;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import cofh.thermalexpansion.block.machine.BlockMachine;
import cofh.thermalexpansion.item.ItemAugment;
import java.util.Collection;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.gui.IDrawableStatic;

public class SmelterRecipeCategoryPyrotheum extends SmelterRecipeCategory
{
    IDrawableStatic tank;
    IDrawableStatic tankOverlay;
    
    public static void initialize(final IModRegistry registry) {
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipes((Collection)getRecipes(guiHelper), "thermalexpansion.smelter_pyrotheum");
        registry.addRecipeCatalyst((Object)ItemAugment.machineSmelterPyrotheum, new String[] { "thermalexpansion.smelter_pyrotheum" });
        registry.addRecipeCatalyst((Object)BlockMachine.machineSmelter, new String[] { "thermalexpansion.smelter_pyrotheum" });
    }
    
    public static List<SmelterRecipeWrapper> getRecipes(final IGuiHelper guiHelper) {
        final List<SmelterRecipeWrapper> recipes = new ArrayList<SmelterRecipeWrapper>();
        for (final SmelterManager.SmelterRecipe recipe : SmelterManager.getRecipeList()) {
            if (SmelterManager.isOre(recipe.getPrimaryInput())) {
                recipes.add(new SmelterRecipeWrapper(guiHelper, recipe, "thermalexpansion.smelter_pyrotheum"));
            }
        }
        return recipes;
    }
    
    public SmelterRecipeCategoryPyrotheum(final IGuiHelper guiHelper) {
        super(guiHelper);
        this.tank = Drawables.getDrawables(guiHelper).getTank(0);
        this.tankOverlay = Drawables.getDrawables(guiHelper).getTankSmallOverlay(0);
        this.localizedName = StringHelper.localize("item.thermalexpansion.augment.machineSmelterPyrotheum.name");
    }
    
    @Nonnull
    @Override
    public String getUid() {
        return "thermalexpansion.smelter_pyrotheum";
    }
    
    @Override
    public void drawExtras(@Nonnull final Minecraft minecraft) {
        super.drawExtras(minecraft);
        this.tank.draw(minecraft, 140, 0);
    }
    
    @Override
    public void setRecipe(final IRecipeLayout recipeLayout, final SmelterRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        super.setRecipe(recipeLayout, recipeWrapper, ingredients);
        final List<List<FluidStack>> inputFluids = ingredients.getInputs((Class)FluidStack.class);
        final IGuiFluidStackGroup guiFluidStacks = recipeLayout.getFluidStacks();
        guiFluidStacks.init(0, true, 141, 1, 16, 60, 1000, false, (IDrawable)null);
        guiFluidStacks.set(0, (List)inputFluids.get(0));
        guiFluidStacks.addTooltipCallback((slotIndex, input, ingredient, tooltip) -> tooltip.add("§9" + StringHelper.localize("info.cofh.input")));
    }
}
