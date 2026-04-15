// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.refinery;

import cofh.core.util.helpers.FluidHelper;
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
import cofh.thermalexpansion.util.managers.machine.RefineryManager;
import java.util.ArrayList;
import java.util.List;
import cofh.thermalexpansion.block.machine.BlockMachine;
import cofh.thermalexpansion.gui.client.machine.GuiRefinery;
import java.util.Collection;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.recipe.IRecipeCategory;
import cofh.thermalexpansion.ThermalExpansion;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import mezz.jei.api.gui.IDrawableStatic;
import cofh.thermalexpansion.plugins.jei.machine.BaseRecipeCategory;

public class RefineryRecipeCategory extends BaseRecipeCategory<RefineryRecipeWrapper>
{
    public static boolean enable;
    protected IDrawableStatic progress;
    protected IDrawableStatic speed;
    protected IDrawableStatic slot;
    protected IDrawableStatic tank;
    protected IDrawableStatic tankOverlayInput;
    protected IDrawableStatic tankOverlayOutput;
    
    public static void register(final IRecipeCategoryRegistration registry) {
        final String category = "Plugins.JEI";
        if (!(RefineryRecipeCategory.enable = ThermalExpansion.CONFIG_CLIENT.get(category, "Machine.Refinery", RefineryRecipeCategory.enable))) {
            return;
        }
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new RefineryRecipeCategory(guiHelper) });
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new RefineryRecipeCategoryFossil(guiHelper) });
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new RefineryRecipeCategoryPotion(guiHelper) });
    }
    
    public static void initialize(final IModRegistry registry) {
        if (!RefineryRecipeCategory.enable) {
            return;
        }
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipes((Collection)getRecipes(guiHelper), "thermalexpansion.refinery");
        registry.addRecipeClickArea((Class)GuiRefinery.class, 76, 34, 24, 16, new String[] { "thermalexpansion.refinery", "thermalexpansion.refinery_fossil", "thermalexpansion.refinery_bio", "thermalexpansion.refinery_potion" });
        registry.addRecipeCatalyst((Object)BlockMachine.machineRefinery, new String[] { "thermalexpansion.refinery" });
        RefineryRecipeCategoryFossil.initialize(registry);
        RefineryRecipeCategoryPotion.initialize(registry);
    }
    
    public static List<RefineryRecipeWrapper> getRecipes(final IGuiHelper guiHelper) {
        final List<RefineryRecipeWrapper> recipes = new ArrayList<RefineryRecipeWrapper>();
        for (final RefineryManager.RefineryRecipe recipe : RefineryManager.getRecipeList()) {
            recipes.add(new RefineryRecipeWrapper(guiHelper, recipe));
        }
        return recipes;
    }
    
    public RefineryRecipeCategory(final IGuiHelper guiHelper) {
        this.background = guiHelper.createDrawable(GuiRefinery.TEXTURE, 26, 11, 48, 62, 0, 0, 16, 100);
        this.energyMeter = Drawables.getDrawables(guiHelper).getEnergyEmpty();
        this.localizedName = StringHelper.localize("tile.thermalexpansion.machine.refinery.name");
        this.progress = Drawables.getDrawables(guiHelper).getProgress(2);
        this.speed = Drawables.getDrawables(guiHelper).getScale(4);
        this.slot = Drawables.getDrawables(guiHelper).getSlot(1);
        this.tank = Drawables.getDrawables(guiHelper).getTank(0);
        this.tankOverlayInput = Drawables.getDrawables(guiHelper).getTankSmallOverlay(2);
        this.tankOverlayOutput = Drawables.getDrawables(guiHelper).getTankSmallOverlay(0);
    }
    
    @Nonnull
    public String getUid() {
        return "thermalexpansion.refinery";
    }
    
    public void drawExtras(@Nonnull final Minecraft minecraft) {
        this.progress.draw(minecraft, 69, 23);
        this.speed.draw(minecraft, 34, 40);
        this.slot.draw(minecraft, 101, 19);
        this.tank.draw(minecraft, 140, 0);
        this.energyMeter.draw(minecraft, 2, 8);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final RefineryRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final List<List<FluidStack>> inputFluids = ingredients.getInputs((Class)FluidStack.class);
        final List<List<FluidStack>> outputFluids = ingredients.getOutputs((Class)FluidStack.class);
        final List<List<ItemStack>> outputItems = ingredients.getOutputs((Class)ItemStack.class);
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        final IGuiFluidStackGroup guiFluidStacks = recipeLayout.getFluidStacks();
        guiItemStacks.init(0, false, 105, 23);
        guiFluidStacks.init(0, true, 34, 8, 16, 30, 500, false, (IDrawable)this.tankOverlayInput);
        guiFluidStacks.init(1, false, 141, 1, 16, 60, 500, false, (IDrawable)this.tankOverlayOutput);
        guiItemStacks.set(0, (List)outputItems.get(0));
        guiFluidStacks.set(0, (List)inputFluids.get(0));
        guiFluidStacks.set(1, (List)outputFluids.get(0));
        guiItemStacks.addTooltipCallback((slotIndex, input, ingredient, tooltip) -> {
            if (slotIndex == 0 && recipeWrapper.chance < 100) {
                tooltip.add(StringHelper.localize("info.cofh.chance") + ": " + recipeWrapper.chance + "%");
            }
        });
        guiFluidStacks.addTooltipCallback((slotIndex, input, ingredient, tooltip) -> {
            if (FluidHelper.isPotionFluid(ingredient)) {
                FluidHelper.addPotionTooltip(ingredient, tooltip);
            }
        });
    }
    
    static {
        RefineryRecipeCategory.enable = true;
    }
}
