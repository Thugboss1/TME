// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.crucible;

import cofh.core.util.helpers.FluidHelper;
import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.gui.IDrawable;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import javax.annotation.Nonnull;
import cofh.core.util.helpers.StringHelper;
import cofh.thermalexpansion.plugins.jei.Drawables;
import cofh.thermalexpansion.util.managers.machine.CrucibleManager;
import java.util.ArrayList;
import java.util.List;
import cofh.thermalexpansion.block.machine.BlockMachine;
import cofh.thermalexpansion.gui.client.machine.GuiCrucible;
import java.util.Collection;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.recipe.IRecipeCategory;
import cofh.thermalexpansion.ThermalExpansion;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import mezz.jei.api.gui.IDrawableStatic;
import cofh.thermalexpansion.plugins.jei.machine.BaseRecipeCategory;

public class CrucibleRecipeCategory extends BaseRecipeCategory<CrucibleRecipeWrapper>
{
    public static boolean enable;
    protected IDrawableStatic progress;
    protected IDrawableStatic speed;
    protected IDrawableStatic tank;
    protected IDrawableStatic tankOverlay;
    
    public static void register(final IRecipeCategoryRegistration registry) {
        final String category = "Plugins.JEI";
        if (!(CrucibleRecipeCategory.enable = ThermalExpansion.CONFIG_CLIENT.get(category, "Machine.Crucible", CrucibleRecipeCategory.enable))) {
            return;
        }
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new CrucibleRecipeCategory(guiHelper) });
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new CrucibleRecipeCategoryLava(guiHelper) });
    }
    
    public static void initialize(final IModRegistry registry) {
        if (!CrucibleRecipeCategory.enable) {
            return;
        }
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipes((Collection)getRecipes(guiHelper), "thermalexpansion.crucible");
        registry.addRecipeClickArea((Class)GuiCrucible.class, 103, 34, 24, 16, new String[] { "thermalexpansion.crucible", "thermalexpansion.crucible_lava" });
        registry.addRecipeCatalyst((Object)BlockMachine.machineCrucible, new String[] { "thermalexpansion.crucible" });
        CrucibleRecipeCategoryLava.initialize(registry);
    }
    
    public static List<CrucibleRecipeWrapper> getRecipes(final IGuiHelper guiHelper) {
        final List<CrucibleRecipeWrapper> recipes = new ArrayList<CrucibleRecipeWrapper>();
        for (final CrucibleManager.CrucibleRecipe recipe : CrucibleManager.getRecipeList()) {
            recipes.add(new CrucibleRecipeWrapper(guiHelper, recipe));
        }
        return recipes;
    }
    
    public CrucibleRecipeCategory(final IGuiHelper guiHelper) {
        this.background = guiHelper.createDrawable(GuiCrucible.TEXTURE, 26, 11, 72, 62, 0, 0, 16, 76);
        this.energyMeter = Drawables.getDrawables(guiHelper).getEnergyEmpty();
        this.localizedName = StringHelper.localize("tile.thermalexpansion.machine.crucible.name");
        this.progress = Drawables.getDrawables(guiHelper).getProgress(2);
        this.speed = Drawables.getDrawables(guiHelper).getScale(4);
        this.tank = Drawables.getDrawables(guiHelper).getTank(0);
        this.tankOverlay = Drawables.getDrawables(guiHelper).getTankLargeOverlay(0);
    }
    
    @Nonnull
    public String getUid() {
        return "thermalexpansion.crucible";
    }
    
    public void drawExtras(@Nonnull final Minecraft minecraft) {
        this.progress.draw(minecraft, 69, 23);
        this.speed.draw(minecraft, 43, 33);
        this.tank.draw(minecraft, 105, 0);
        this.energyMeter.draw(minecraft, 2, 8);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final CrucibleRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final List<List<ItemStack>> inputs = ingredients.getInputs((Class)ItemStack.class);
        final List<List<FluidStack>> outputs = ingredients.getOutputs((Class)FluidStack.class);
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        final IGuiFluidStackGroup guiFluidStacks = recipeLayout.getFluidStacks();
        guiItemStacks.init(0, true, 42, 14);
        guiFluidStacks.init(0, false, 106, 1, 16, 60, 10000, false, (IDrawable)this.tankOverlay);
        guiItemStacks.set(0, (List)inputs.get(0));
        guiFluidStacks.set(0, (List)outputs.get(0));
        guiFluidStacks.addTooltipCallback((slotIndex, input, ingredient, tooltip) -> {
            if (FluidHelper.isPotionFluid(ingredient)) {
                FluidHelper.addPotionTooltip(ingredient, tooltip);
            }
        });
    }
    
    static {
        CrucibleRecipeCategory.enable = true;
    }
}
