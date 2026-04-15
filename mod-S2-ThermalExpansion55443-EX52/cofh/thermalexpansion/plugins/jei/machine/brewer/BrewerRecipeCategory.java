// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.brewer;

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
import cofh.thermalexpansion.util.managers.machine.BrewerManager;
import java.util.ArrayList;
import java.util.List;
import cofh.thermalexpansion.block.machine.BlockMachine;
import cofh.thermalexpansion.gui.client.machine.GuiBrewer;
import java.util.Collection;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.recipe.IRecipeCategory;
import cofh.thermalexpansion.ThermalExpansion;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import mezz.jei.api.gui.IDrawableStatic;
import cofh.thermalexpansion.plugins.jei.machine.BaseRecipeCategory;

public class BrewerRecipeCategory extends BaseRecipeCategory<BrewerRecipeWrapper>
{
    public static boolean enable;
    protected IDrawableStatic progress;
    protected IDrawableStatic speed;
    protected IDrawableStatic tank;
    protected IDrawableStatic tankOverlayInput;
    protected IDrawableStatic tankOverlayOutput;
    
    public static void register(final IRecipeCategoryRegistration registry) {
        final String category = "Plugins.JEI";
        if (!(BrewerRecipeCategory.enable = ThermalExpansion.CONFIG_CLIENT.get(category, "Machine.Brewer", BrewerRecipeCategory.enable))) {
            return;
        }
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new BrewerRecipeCategory(guiHelper) });
    }
    
    public static void initialize(final IModRegistry registry) {
        if (!BrewerRecipeCategory.enable) {
            return;
        }
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipes((Collection)getRecipes(guiHelper), "thermalexpansion.brewer");
        registry.addRecipeClickArea((Class)GuiBrewer.class, 112, 34, 24, 16, new String[] { "thermalexpansion.brewer" });
        registry.addRecipeCatalyst((Object)BlockMachine.machineBrewer, new String[] { "thermalexpansion.brewer" });
    }
    
    public static List<BrewerRecipeWrapper> getRecipes(final IGuiHelper guiHelper) {
        final List<BrewerRecipeWrapper> recipes = new ArrayList<BrewerRecipeWrapper>();
        for (final BrewerManager.BrewerRecipe recipe : BrewerManager.getRecipeList()) {
            recipes.add(new BrewerRecipeWrapper(guiHelper, recipe));
        }
        return recipes;
    }
    
    public BrewerRecipeCategory(final IGuiHelper guiHelper) {
        this.background = guiHelper.createDrawable(GuiBrewer.TEXTURE, 26, 11, 72, 62, 0, 0, 16, 76);
        this.energyMeter = Drawables.getDrawables(guiHelper).getEnergyEmpty();
        this.localizedName = StringHelper.localize("tile.thermalexpansion.machine.brewer.name");
        this.speed = Drawables.getDrawables(guiHelper).getScale(0);
        this.progress = Drawables.getDrawables(guiHelper).getProgress(2);
        this.tank = Drawables.getDrawables(guiHelper).getTank(0);
        this.tankOverlayInput = Drawables.getDrawables(guiHelper).getTankSmallOverlay(2);
        this.tankOverlayOutput = Drawables.getDrawables(guiHelper).getTankSmallOverlay(0);
    }
    
    @Nonnull
    public String getUid() {
        return "thermalexpansion.brewer";
    }
    
    public void drawExtras(@Nonnull final Minecraft minecraft) {
        this.progress.draw(minecraft, 94, 23);
        this.speed.draw(minecraft, 46, 23);
        this.tank.draw(minecraft, 125, 0);
        this.energyMeter.draw(minecraft, 2, 8);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final BrewerRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final List<List<ItemStack>> inputItems = ingredients.getInputs((Class)ItemStack.class);
        final List<List<FluidStack>> inputFluids = ingredients.getInputs((Class)FluidStack.class);
        final List<List<FluidStack>> outputFluids = ingredients.getOutputs((Class)FluidStack.class);
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        final IGuiFluidStackGroup guiFluidStacks = recipeLayout.getFluidStacks();
        guiItemStacks.init(0, true, 69, 22);
        guiFluidStacks.init(0, true, 22, 16, 16, 30, 1000, false, (IDrawable)null);
        guiFluidStacks.init(1, false, 126, 1, 16, 60, 1000, false, (IDrawable)null);
        guiItemStacks.set(0, (List)inputItems.get(0));
        guiFluidStacks.set(0, (List)inputFluids.get(0));
        guiFluidStacks.set(1, (List)outputFluids.get(0));
        guiFluidStacks.addTooltipCallback((slotIndex, input, ingredient, tooltip) -> {
            if (FluidHelper.isPotionFluid(ingredient)) {
                FluidHelper.addPotionTooltip(ingredient, tooltip);
            }
        });
    }
    
    static {
        BrewerRecipeCategory.enable = true;
    }
}
