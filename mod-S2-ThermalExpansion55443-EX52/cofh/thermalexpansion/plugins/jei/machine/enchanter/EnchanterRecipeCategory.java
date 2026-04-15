// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.enchanter;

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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import mezz.jei.api.IRecipeRegistry;
import cofh.thermalexpansion.util.managers.machine.EnchanterManager;
import mezz.jei.api.recipe.IRecipeWrapper;
import cofh.thermalexpansion.plugins.jei.JEIPluginTE;
import cofh.thermalexpansion.block.machine.BlockMachine;
import cofh.thermalexpansion.gui.client.machine.GuiEnchanter;
import java.util.Collection;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.recipe.IRecipeCategory;
import cofh.thermalexpansion.ThermalExpansion;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import mezz.jei.api.gui.IDrawableStatic;
import cofh.thermalexpansion.plugins.jei.machine.BaseRecipeCategory;

public class EnchanterRecipeCategory extends BaseRecipeCategory<EnchanterRecipeWrapper>
{
    public static boolean enable;
    public static EnchanterRecipeCategory categoryStandard;
    public static EnchanterRecipeCategoryEmpowered categoryEmpowered;
    protected IDrawableStatic progress;
    protected IDrawableStatic speed;
    protected IDrawableStatic tank;
    protected IDrawableStatic tankOverlay;
    
    public static void register(final IRecipeCategoryRegistration registry) {
        final String category = "Plugins.JEI";
        if (!(EnchanterRecipeCategory.enable = ThermalExpansion.CONFIG_CLIENT.get(category, "Machine.Enchanter", EnchanterRecipeCategory.enable))) {
            return;
        }
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        EnchanterRecipeCategory.categoryStandard = new EnchanterRecipeCategory(guiHelper);
        EnchanterRecipeCategory.categoryEmpowered = new EnchanterRecipeCategoryEmpowered(guiHelper);
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)EnchanterRecipeCategory.categoryStandard });
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)EnchanterRecipeCategory.categoryEmpowered });
    }
    
    public static void initialize(final IModRegistry registry) {
        if (!EnchanterRecipeCategory.enable) {
            return;
        }
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipes((Collection)getRecipes(guiHelper), "thermalexpansion.enchanter");
        registry.addRecipeClickArea((Class)GuiEnchanter.class, 79, 34, 24, 16, new String[] { "thermalexpansion.enchanter", "thermalexpansion.enchanter_empowered" });
        registry.addRecipeCatalyst((Object)BlockMachine.machineEnchanter, new String[] { "thermalexpansion.enchanter" });
    }
    
    public static void refresh() {
        if (!EnchanterRecipeCategory.enable) {
            return;
        }
        final IRecipeRegistry recipeRegistry = JEIPluginTE.jeiRuntime.getRecipeRegistry();
        final List<EnchanterRecipeWrapper> enchanterRecipeWrappers = recipeRegistry.getRecipeWrappers((IRecipeCategory)EnchanterRecipeCategory.categoryStandard);
        for (final EnchanterRecipeWrapper wrapper : enchanterRecipeWrappers) {
            recipeRegistry.removeRecipe((IRecipeWrapper)wrapper, "thermalexpansion.enchanter");
        }
        enchanterRecipeWrappers.clear();
        for (final EnchanterManager.EnchanterRecipe recipe : EnchanterManager.getRecipeList()) {
            if (recipe.getType() == EnchanterManager.Type.STANDARD) {
                enchanterRecipeWrappers.add(new EnchanterRecipeWrapper(JEIPluginTE.guiHelper, recipe));
            }
        }
        for (final EnchanterRecipeWrapper wrapper : enchanterRecipeWrappers) {
            recipeRegistry.addRecipe((IRecipeWrapper)wrapper, "thermalexpansion.enchanter");
        }
    }
    
    public static List<EnchanterRecipeWrapper> getRecipes(final IGuiHelper guiHelper) {
        final List<EnchanterRecipeWrapper> recipes = new ArrayList<EnchanterRecipeWrapper>();
        for (final EnchanterManager.EnchanterRecipe recipe : EnchanterManager.getRecipeList()) {
            if (recipe.getType() == EnchanterManager.Type.STANDARD) {
                recipes.add(new EnchanterRecipeWrapper(guiHelper, recipe));
            }
        }
        return recipes;
    }
    
    public EnchanterRecipeCategory(final IGuiHelper guiHelper) {
        this.background = guiHelper.createDrawable(GuiEnchanter.TEXTURE, 26, 11, 124, 62, 0, 0, 16, 24);
        this.energyMeter = Drawables.getDrawables(guiHelper).getEnergyEmpty();
        this.localizedName = StringHelper.localize("tile.thermalexpansion.machine.enchanter.name");
        this.progress = Drawables.getDrawables(guiHelper).getProgress(0);
        this.speed = Drawables.getDrawables(guiHelper).getScale(11);
        this.tank = Drawables.getDrawables(guiHelper).getTank(0);
        this.tankOverlay = Drawables.getDrawables(guiHelper).getTankLargeOverlay(0);
    }
    
    @Nonnull
    public String getUid() {
        return "thermalexpansion.enchanter";
    }
    
    public void drawExtras(@Nonnull final Minecraft minecraft) {
        this.progress.draw(minecraft, 69, 23);
        this.speed.draw(minecraft, 34, 33);
        this.tank.draw(minecraft, 140, 0);
        this.energyMeter.draw(minecraft, 2, 8);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final EnchanterRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final List<List<ItemStack>> inputs = ingredients.getInputs((Class)ItemStack.class);
        final List<List<FluidStack>> inputFluids = ingredients.getInputs((Class)FluidStack.class);
        final List<List<ItemStack>> outputs = ingredients.getOutputs((Class)ItemStack.class);
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        final IGuiFluidStackGroup guiFluidStacks = recipeLayout.getFluidStacks();
        guiItemStacks.init(0, true, 21, 14);
        guiItemStacks.init(1, true, 45, 14);
        guiItemStacks.init(2, false, 105, 23);
        guiFluidStacks.init(0, true, 141, 1, 16, 60, 10000, false, (IDrawable)this.tankOverlay);
        guiItemStacks.set(0, (List)inputs.get(0));
        guiItemStacks.set(1, (List)inputs.get(1));
        guiItemStacks.set(2, (List)outputs.get(0));
        guiFluidStacks.set(0, (List)inputFluids.get(0));
        guiFluidStacks.addTooltipCallback((slotIndex, input, ingredient, tooltip) -> tooltip.add("§9" + StringHelper.localize("info.cofh.input")));
    }
    
    static {
        EnchanterRecipeCategory.enable = true;
    }
}
