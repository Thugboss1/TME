// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.dynamo.reactant;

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
import cofh.thermalexpansion.util.managers.dynamo.ReactantManager;
import java.util.ArrayList;
import java.util.List;
import cofh.thermalexpansion.block.dynamo.BlockDynamo;
import cofh.thermalexpansion.gui.client.dynamo.GuiDynamoReactant;
import java.util.Collection;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.recipe.IRecipeCategory;
import cofh.thermalexpansion.ThermalExpansion;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import mezz.jei.api.gui.IDrawableStatic;
import cofh.thermalexpansion.plugins.jei.dynamo.BaseFuelCategory;

public class ReactantFuelCategory extends BaseFuelCategory<ReactantFuelWrapper>
{
    public static boolean enable;
    IDrawableStatic tank;
    IDrawableStatic tankOverlayInput;
    
    public static void register(final IRecipeCategoryRegistration registry) {
        final String category = "Plugins.JEI";
        if (!(ReactantFuelCategory.enable = ThermalExpansion.CONFIG_CLIENT.get(category, "Dynamo.Reactant", ReactantFuelCategory.enable))) {
            return;
        }
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new ReactantFuelCategory(guiHelper) });
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new ReactantFuelCategoryElemental(guiHelper) });
    }
    
    public static void initialize(final IModRegistry registry) {
        if (!ReactantFuelCategory.enable) {
            return;
        }
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipes((Collection)getRecipes(guiHelper), "thermalexpansion.reactant");
        registry.addRecipeClickArea((Class)GuiDynamoReactant.class, 115, 35, 16, 16, new String[] { "thermalexpansion.reactant", "thermalexpansion.reactant_elemental" });
        registry.addRecipeCatalyst((Object)BlockDynamo.dynamoReactant, new String[] { "thermalexpansion.reactant" });
        ReactantFuelCategoryElemental.initialize(registry);
    }
    
    public static List<ReactantFuelWrapper> getRecipes(final IGuiHelper guiHelper) {
        final List<ReactantFuelWrapper> recipes = new ArrayList<ReactantFuelWrapper>();
        for (final ReactantManager.Reaction reaction : ReactantManager.getReactionList()) {
            recipes.add(new ReactantFuelWrapper(guiHelper, reaction));
        }
        return recipes;
    }
    
    public ReactantFuelCategory(final IGuiHelper guiHelper) {
        this.background = guiHelper.createDrawable(GuiDynamoReactant.TEXTURE, 26, 11, 70, 62, 0, 0, 16, 78);
        this.energyMeter = Drawables.getDrawables(guiHelper).getEnergyEmpty();
        this.durationEmpty = Drawables.getDrawables(guiHelper).getScale(5);
        this.localizedName = StringHelper.localize("tile.thermalexpansion.dynamo.reactant.name");
        this.tank = Drawables.getDrawables(guiHelper).getTank(2);
        this.tankOverlayInput = Drawables.getDrawables(guiHelper).getTankSmallOverlay(2);
    }
    
    @Nonnull
    public String getUid() {
        return "thermalexpansion.reactant";
    }
    
    @Override
    public void drawExtras(@Nonnull final Minecraft minecraft) {
        this.energyMeter.draw(minecraft, 71, 7);
        this.durationEmpty.draw(minecraft, 22, 43);
        this.tank.draw(minecraft, 9, 9);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final ReactantFuelWrapper recipeWrapper, final IIngredients ingredients) {
        final List<List<ItemStack>> inputs = ingredients.getInputs((Class)ItemStack.class);
        final List<List<FluidStack>> inputFluids = ingredients.getInputs((Class)FluidStack.class);
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        final IGuiFluidStackGroup guiFluidStacks = recipeLayout.getFluidStacks();
        guiItemStacks.init(0, true, 33, 23);
        guiFluidStacks.init(0, true, 10, 10, 16, 30, 1000, false, (IDrawable)this.tankOverlayInput);
        guiItemStacks.set(0, (List)inputs.get(0));
        guiFluidStacks.set(0, (List)inputFluids.get(0));
    }
    
    static {
        ReactantFuelCategory.enable = true;
    }
}
