// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.device.coolant;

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
import cofh.thermalexpansion.util.managers.device.CoolantManager;
import java.util.ArrayList;
import java.util.List;
import cofh.thermalexpansion.item.ItemAugment;
import cofh.thermalexpansion.block.dynamo.BlockDynamo;
import cofh.thermalexpansion.block.device.BlockDevice;
import cofh.thermalexpansion.gui.client.device.GuiHeatSink;
import java.util.Collection;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.recipe.IRecipeCategory;
import cofh.thermalexpansion.ThermalExpansion;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import mezz.jei.api.gui.IDrawableStatic;
import cofh.thermalexpansion.plugins.jei.dynamo.BaseFuelCategory;

public class CoolantCategory extends BaseFuelCategory<CoolantWrapper>
{
    public static boolean enable;
    IDrawableStatic tank;
    
    public static void register(final IRecipeCategoryRegistration registry) {
        final String category = "Plugins.JEI";
        if (!(CoolantCategory.enable = ThermalExpansion.CONFIG_CLIENT.get("Coolant", category, CoolantCategory.enable))) {
            return;
        }
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new CoolantCategory(guiHelper) });
    }
    
    public static void initialize(final IModRegistry registry) {
        if (!CoolantCategory.enable) {
            return;
        }
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipes((Collection)getRecipes(registry, guiHelper), "thermalexpansion.coolant");
        registry.addRecipeClickArea((Class)GuiHeatSink.class, 44, 35, 16, 16, new String[] { "thermalexpansion.coolant" });
        registry.addRecipeCatalyst((Object)BlockDevice.deviceHeatSink, new String[] { "thermalexpansion.coolant" });
        registry.addRecipeCatalyst((Object)BlockDynamo.dynamoCompression, new String[] { "thermalexpansion.coolant" });
        registry.addRecipeCatalyst((Object)ItemAugment.dynamoMagmaticCoolant, new String[] { "thermalexpansion.coolant" });
    }
    
    public static List<CoolantWrapper> getRecipes(final IModRegistry registry, final IGuiHelper guiHelper) {
        final List<CoolantWrapper> recipes = new ArrayList<CoolantWrapper>();
        for (final String fluidName : CoolantManager.getCoolantFluids()) {
            final FluidStack coolantStack = new FluidStack(FluidRegistry.getFluid(fluidName), 1000);
            recipes.add(new CoolantWrapper(guiHelper, coolantStack, CoolantManager.getCoolantRF(coolantStack), CoolantManager.getCoolantFactor(coolantStack)));
        }
        return recipes;
    }
    
    public CoolantCategory(final IGuiHelper guiHelper) {
        this.background = guiHelper.createBlankDrawable(164, 62);
        this.energyMeter = Drawables.getDrawables(guiHelper).getCoolantEmpty();
        this.durationEmpty = Drawables.getDrawables(guiHelper).getScale(10);
        this.localizedName = StringHelper.localize("info.thermalexpansion.coolant");
        this.tank = Drawables.getDrawables(guiHelper).getTank(2);
    }
    
    @Nonnull
    public String getUid() {
        return "thermalexpansion.coolant";
    }
    
    @Override
    public void drawExtras(@Nonnull final Minecraft minecraft) {
        super.drawExtras(minecraft);
        this.tank.draw(minecraft, 33, 7);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final CoolantWrapper recipeWrapper, final IIngredients ingredients) {
        final List<List<FluidStack>> inputs = ingredients.getInputs((Class)FluidStack.class);
        final IGuiFluidStackGroup guiFluidStacks = recipeLayout.getFluidStacks();
        guiFluidStacks.init(0, true, 34, 8, 16, 30, 1000, false, (IDrawable)null);
        guiFluidStacks.set(0, (List)inputs.get(0));
    }
    
    static {
        CoolantCategory.enable = true;
    }
}
