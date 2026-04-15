// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.dynamo.magmatic;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import javax.annotation.Nonnull;
import cofh.core.util.helpers.StringHelper;
import cofh.thermalexpansion.plugins.jei.Drawables;
import java.util.Iterator;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import cofh.thermalexpansion.util.managers.dynamo.MagmaticManager;
import java.util.ArrayList;
import java.util.List;
import cofh.thermalexpansion.block.dynamo.BlockDynamo;
import cofh.thermalexpansion.gui.client.dynamo.GuiDynamoMagmatic;
import java.util.Collection;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.recipe.IRecipeCategory;
import cofh.thermalexpansion.ThermalExpansion;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import mezz.jei.api.gui.IDrawableStatic;
import cofh.thermalexpansion.plugins.jei.dynamo.BaseFuelCategory;

public class MagmaticFuelCategory extends BaseFuelCategory<MagmaticFuelWrapper>
{
    public static boolean enable;
    IDrawableStatic tank;
    
    public static void register(final IRecipeCategoryRegistration registry) {
        final String category = "Plugins.JEI";
        if (!(MagmaticFuelCategory.enable = ThermalExpansion.CONFIG_CLIENT.get(category, "Dynamo.Magmatic", MagmaticFuelCategory.enable))) {
            return;
        }
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new MagmaticFuelCategory(guiHelper) });
    }
    
    public static void initialize(final IModRegistry registry) {
        if (!MagmaticFuelCategory.enable) {
            return;
        }
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipes((Collection)getRecipes(registry, guiHelper), "thermalexpansion.magmatic");
        registry.addRecipeClickArea((Class)GuiDynamoMagmatic.class, 115, 35, 16, 16, new String[] { "thermalexpansion.magmatic" });
        registry.addRecipeCatalyst((Object)BlockDynamo.dynamoMagmatic, new String[] { "thermalexpansion.magmatic" });
    }
    
    public static List<MagmaticFuelWrapper> getRecipes(final IModRegistry registry, final IGuiHelper guiHelper) {
        final List<MagmaticFuelWrapper> recipes = new ArrayList<MagmaticFuelWrapper>();
        for (final String fluidName : MagmaticManager.getFuels()) {
            final FluidStack fuelStack = new FluidStack(FluidRegistry.getFluid(fluidName), 1000);
            recipes.add(new MagmaticFuelWrapper(guiHelper, fuelStack, MagmaticManager.getFuelEnergy(fuelStack)));
        }
        return recipes;
    }
    
    public MagmaticFuelCategory(final IGuiHelper guiHelper) {
        this.background = guiHelper.createDrawable(GuiDynamoMagmatic.TEXTURE, 26, 11, 70, 62, 0, 0, 16, 78);
        this.energyMeter = Drawables.getDrawables(guiHelper).getEnergyEmpty();
        this.durationEmpty = Drawables.getDrawables(guiHelper).getScale(4);
        this.localizedName = StringHelper.localize("tile.thermalexpansion.dynamo.magmatic.name");
        this.tank = Drawables.getDrawables(guiHelper).getTank(2);
    }
    
    @Nonnull
    public String getUid() {
        return "thermalexpansion.magmatic";
    }
    
    @Override
    public void drawExtras(@Nonnull final Minecraft minecraft) {
        super.drawExtras(minecraft);
        this.tank.draw(minecraft, 33, 7);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final MagmaticFuelWrapper recipeWrapper, final IIngredients ingredients) {
        final List<List<FluidStack>> inputs = ingredients.getInputs((Class)FluidStack.class);
        final IGuiFluidStackGroup guiFluidStacks = recipeLayout.getFluidStacks();
        guiFluidStacks.init(0, true, 34, 8, 16, 30, 1000, false, (IDrawable)null);
        guiFluidStacks.set(0, (List)inputs.get(0));
    }
    
    static {
        MagmaticFuelCategory.enable = true;
    }
}
