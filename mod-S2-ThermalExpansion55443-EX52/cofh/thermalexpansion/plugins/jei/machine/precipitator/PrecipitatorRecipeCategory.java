// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.precipitator;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.gui.IDrawable;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import javax.annotation.Nonnull;
import cofh.core.util.helpers.StringHelper;
import cofh.thermalexpansion.plugins.jei.Drawables;
import cofh.thermalexpansion.util.managers.machine.PrecipitatorManager;
import java.util.ArrayList;
import java.util.List;
import cofh.thermalexpansion.block.machine.BlockMachine;
import cofh.thermalexpansion.gui.client.machine.GuiPrecipitator;
import java.util.Collection;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.recipe.IRecipeCategory;
import cofh.thermalexpansion.ThermalExpansion;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import mezz.jei.api.gui.IDrawableStatic;
import cofh.thermalexpansion.plugins.jei.machine.BaseRecipeCategory;

public class PrecipitatorRecipeCategory extends BaseRecipeCategory<PrecipitatorRecipeWrapper>
{
    public static boolean enable;
    protected IDrawableStatic progress;
    protected IDrawableStatic speed;
    protected IDrawableStatic slot;
    protected IDrawableStatic tankOverlay;
    
    public static void register(final IRecipeCategoryRegistration registry) {
        final String category = "Plugins.JEI";
        if (!(PrecipitatorRecipeCategory.enable = ThermalExpansion.CONFIG_CLIENT.get(category, "Machine.Precipitator", PrecipitatorRecipeCategory.enable))) {
            return;
        }
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new PrecipitatorRecipeCategory(guiHelper) });
    }
    
    public static void initialize(final IModRegistry registry) {
        if (!PrecipitatorRecipeCategory.enable) {
            return;
        }
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipes((Collection)getRecipes(guiHelper), "thermalexpansion.precipitator");
        registry.addRecipeClickArea((Class)GuiPrecipitator.class, 85, 26, 24, 16, new String[] { "thermalexpansion.precipitator" });
        registry.addRecipeCatalyst((Object)BlockMachine.machinePrecipitator, new String[] { "thermalexpansion.precipitator" });
    }
    
    public static List<PrecipitatorRecipeWrapper> getRecipes(final IGuiHelper guiHelper) {
        final List<PrecipitatorRecipeWrapper> recipes = new ArrayList<PrecipitatorRecipeWrapper>();
        for (final PrecipitatorManager.PrecipitatorRecipe recipe : PrecipitatorManager.getRecipeList()) {
            recipes.add(new PrecipitatorRecipeWrapper(guiHelper, recipe));
        }
        return recipes;
    }
    
    public PrecipitatorRecipeCategory(final IGuiHelper guiHelper) {
        this.background = guiHelper.createDrawable(GuiPrecipitator.TEXTURE, 26, 11, 52, 40, 0, 22, 16, 96);
        this.energyMeter = Drawables.getDrawables(guiHelper).getEnergyEmpty();
        this.localizedName = StringHelper.localize("tile.thermalexpansion.machine.precipitator.name");
        this.progress = Drawables.getDrawables(guiHelper).getProgress(2);
        this.speed = Drawables.getDrawables(guiHelper).getScale(10);
        this.slot = Drawables.getDrawables(guiHelper).getSlot(1);
        this.tankOverlay = Drawables.getDrawables(guiHelper).getTankSmallOverlay(2);
    }
    
    @Nonnull
    public String getUid() {
        return "thermalexpansion.precipitator";
    }
    
    public void drawExtras(@Nonnull final Minecraft minecraft) {
        this.progress.draw(minecraft, 69, 23);
        this.speed.draw(minecraft, 34, 40);
        this.slot.draw(minecraft, 101, 19);
        this.energyMeter.draw(minecraft, 2, 8);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final PrecipitatorRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final List<List<FluidStack>> inputFluids = ingredients.getInputs((Class)FluidStack.class);
        final List<List<ItemStack>> outputItems = ingredients.getOutputs((Class)ItemStack.class);
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        final IGuiFluidStackGroup guiFluidStacks = recipeLayout.getFluidStacks();
        guiItemStacks.init(0, false, 105, 23);
        guiFluidStacks.init(0, true, 34, 8, 16, 30, 8000, false, (IDrawable)this.tankOverlay);
        guiItemStacks.set(0, (List)outputItems.get(0));
        guiFluidStacks.set(0, (List)inputFluids.get(0));
    }
    
    static {
        PrecipitatorRecipeCategory.enable = true;
    }
}
