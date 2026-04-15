// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.sawmill;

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
import cofh.thermalexpansion.util.managers.device.TapperManager;
import cofh.thermalexpansion.util.managers.machine.SawmillManager;
import java.util.ArrayList;
import java.util.List;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import cofh.thermalexpansion.block.machine.BlockMachine;
import cofh.thermalexpansion.item.ItemAugment;
import java.util.Collection;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.gui.IDrawableStatic;

public class SawmillRecipeCategoryTapper extends SawmillRecipeCategory
{
    IDrawableStatic tank;
    IDrawableStatic tankOverlay;
    
    public static void initialize(final IModRegistry registry) {
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipes((Collection)getRecipes(guiHelper), "thermalexpansion.sawmill_tapper");
        registry.addRecipeCatalyst((Object)ItemAugment.machineSawmillTapper, new String[] { "thermalexpansion.sawmill_tapper" });
        registry.addRecipeCatalyst((Object)BlockMachine.machineSawmill, new String[] { "thermalexpansion.sawmill_tapper" });
    }
    
    public static List<SawmillRecipeWrapper> getRecipes(final IGuiHelper guiHelper) {
        final List<SawmillRecipeWrapper> recipes = new ArrayList<SawmillRecipeWrapper>();
        for (final SawmillManager.SawmillRecipe recipe : SawmillManager.getRecipeList()) {
            if (TapperManager.mappingExists(recipe.getInput())) {
                recipes.add(new SawmillRecipeWrapper(guiHelper, recipe, "thermalexpansion.sawmill_tapper"));
            }
        }
        return recipes;
    }
    
    public SawmillRecipeCategoryTapper(final IGuiHelper guiHelper) {
        super(guiHelper);
        this.tank = Drawables.getDrawables(guiHelper).getTank(0);
        this.tankOverlay = Drawables.getDrawables(guiHelper).getTankSmallOverlay(0);
        this.localizedName = StringHelper.localize("item.thermalexpansion.augment.machineSawmillTapper.name");
    }
    
    @Nonnull
    @Override
    public String getUid() {
        return "thermalexpansion.sawmill_tapper";
    }
    
    @Override
    public void drawExtras(@Nonnull final Minecraft minecraft) {
        super.drawExtras(minecraft);
        this.tank.draw(minecraft, 140, 0);
    }
    
    @Override
    public void setRecipe(final IRecipeLayout recipeLayout, final SawmillRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        super.setRecipe(recipeLayout, recipeWrapper, ingredients);
        final List<List<FluidStack>> outputFluids = ingredients.getOutputs((Class)FluidStack.class);
        final IGuiFluidStackGroup guiFluidStacks = recipeLayout.getFluidStacks();
        guiFluidStacks.init(0, true, 141, 1, 16, 60, 1000, false, (IDrawable)null);
        guiFluidStacks.set(0, (List)outputFluids.get(0));
        guiFluidStacks.addTooltipCallback((slotIndex, input, ingredient, tooltip) -> tooltip.add("§6" + StringHelper.localize("info.cofh.output")));
    }
}
