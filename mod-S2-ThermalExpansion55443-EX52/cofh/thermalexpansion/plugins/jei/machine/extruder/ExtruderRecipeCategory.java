// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.extruder;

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
import cofh.thermalexpansion.util.managers.machine.ExtruderManager;
import java.util.ArrayList;
import java.util.List;
import cofh.thermalexpansion.block.machine.BlockMachine;
import cofh.thermalexpansion.gui.client.machine.GuiExtruder;
import java.util.Collection;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.recipe.IRecipeCategory;
import cofh.thermalexpansion.ThermalExpansion;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import mezz.jei.api.gui.IDrawableStatic;
import cofh.thermalexpansion.plugins.jei.machine.BaseRecipeCategory;

public class ExtruderRecipeCategory extends BaseRecipeCategory<ExtruderRecipeWrapper>
{
    public static boolean enable;
    protected IDrawableStatic progress;
    protected IDrawableStatic speed;
    protected IDrawableStatic slot;
    protected IDrawableStatic tankHotOverlay;
    protected IDrawableStatic tankColdOverlay;
    
    public static void register(final IRecipeCategoryRegistration registry) {
        final String category = "Plugins.JEI";
        if (!(ExtruderRecipeCategory.enable = ThermalExpansion.CONFIG_CLIENT.get(category, "Machine.Extruder", ExtruderRecipeCategory.enable))) {
            return;
        }
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new ExtruderRecipeCategory(guiHelper) });
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new ExtruderRecipeCategorySedimentary(guiHelper) });
    }
    
    public static void initialize(final IModRegistry registry) {
        if (!ExtruderRecipeCategory.enable) {
            return;
        }
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipes((Collection)getRecipes(guiHelper), "thermalexpansion.extruder");
        registry.addRecipeClickArea((Class)GuiExtruder.class, 85, 26, 24, 16, new String[] { "thermalexpansion.extruder", "thermalexpansion.extruder_sedimentary" });
        registry.addRecipeCatalyst((Object)BlockMachine.machineExtruder, new String[] { "thermalexpansion.extruder" });
        ExtruderRecipeCategorySedimentary.initialize(registry);
    }
    
    public static List<ExtruderRecipeWrapper> getRecipes(final IGuiHelper guiHelper) {
        final List<ExtruderRecipeWrapper> recipes = new ArrayList<ExtruderRecipeWrapper>();
        for (final ExtruderManager.ExtruderRecipe recipe : ExtruderManager.getRecipeList(false)) {
            recipes.add(new ExtruderRecipeWrapper(guiHelper, recipe));
        }
        return recipes;
    }
    
    public ExtruderRecipeCategory(final IGuiHelper guiHelper) {
        this.background = guiHelper.createDrawable(GuiExtruder.TEXTURE, 26, 11, 52, 40, 0, 22, 16, 96);
        this.energyMeter = Drawables.getDrawables(guiHelper).getEnergyEmpty();
        this.localizedName = StringHelper.localize("tile.thermalexpansion.machine.extruder.name");
        this.progress = Drawables.getDrawables(guiHelper).getProgress(2);
        this.speed = Drawables.getDrawables(guiHelper).getScale(2);
        this.slot = Drawables.getDrawables(guiHelper).getSlot(1);
        this.tankHotOverlay = Drawables.getDrawables(guiHelper).getTankSmallOverlay(2);
        this.tankColdOverlay = Drawables.getDrawables(guiHelper).getTankSmallOverlay(2);
    }
    
    @Nonnull
    public String getUid() {
        return "thermalexpansion.extruder";
    }
    
    public void drawExtras(@Nonnull final Minecraft minecraft) {
        this.progress.draw(minecraft, 69, 23);
        this.speed.draw(minecraft, 34, 40);
        this.slot.draw(minecraft, 101, 19);
        this.energyMeter.draw(minecraft, 2, 8);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final ExtruderRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final List<List<FluidStack>> inputFluids = ingredients.getInputs((Class)FluidStack.class);
        final List<List<ItemStack>> outputItems = ingredients.getOutputs((Class)ItemStack.class);
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        final IGuiFluidStackGroup guiFluidStacks = recipeLayout.getFluidStacks();
        guiItemStacks.init(0, false, 105, 23);
        guiFluidStacks.init(0, true, 22, 8, 16, 30, 4000, false, (IDrawable)this.tankHotOverlay);
        guiFluidStacks.init(1, true, 46, 8, 16, 30, 4000, false, (IDrawable)this.tankColdOverlay);
        guiItemStacks.set(0, (List)outputItems.get(0));
        guiFluidStacks.set(0, (List)inputFluids.get(0));
        guiFluidStacks.set(1, (List)inputFluids.get(1));
    }
    
    static {
        ExtruderRecipeCategory.enable = true;
    }
}
